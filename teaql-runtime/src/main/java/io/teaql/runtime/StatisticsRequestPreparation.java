package io.teaql.runtime;

import io.teaql.core.*;
import io.teaql.runtime.memory.MemoryDataService;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;

/** Authorize typed builders before freezing one invocation's statistical tree. */
final class StatisticsRequestPreparation {
    private final TeaQLRuntime runtime;
    private final IdentityHashMap<SearchRequest<?>, Boolean> active = new IdentityHashMap<>();
    private int layers;

    StatisticsRequestPreparation(TeaQLRuntime runtime) { this.runtime = runtime; }

    private boolean executesAggregatesThroughContext(SearchRequest<?> request) {
        // MemoryQueries calls context.internalAggregation after adding the parent
        // partition. That execution owns the route, policy and statistical tree.
        var route = runtime.getMetadata().resolveEntityDescriptor(request.getTypeName()).getDataService();
        var executor = runtime.getRegistry().resolveQueryExecutor(route == null || route.isEmpty() ? "default" : route);
        return executor != null && executor.getClass() == MemoryDataService.class;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    <T extends Entity> SearchRequest<T> prepare(UserContext context, SearchRequest<T> request,
            QueryRequestScope scope) {
        if (++layers > 64 || active.put(request, Boolean.TRUE) != null) {
            throw new TeaQLRuntimeException("Cyclic statistics or statistical plan exceeds 64 layers");
        }
        try {
            // Preserve application policies that use generated typed methods.
            // The immutable intent header is captured before this mutable hook.
            var policy = runtime.getQueryPolicy();
            if (policy != null) policy.enforceSelect(context, request);
            var children = new LinkedHashMap<String, SearchRequest>();
            for (var entry : request.getPropagateDimensions().entrySet()) {
                String relation = entry.getKey();
                SearchRequest<?> child = entry.getValue();
                var descriptor = request.rollUpOperation(relation);
                var operation = scope.deriveOperation(child.getTypeName(), descriptor != null ? descriptor
                        : QueryOperation.framework(QueryOperation.Kind.AGGREGATE, null, relation));
                var childScope = operation.deriveChild(child.getTypeName(), child.comment());
                children.put(relation, prepare(context, child, childScope));
            }
            var snapshot = new QueryRequestSnapshot<T>(request, scope);
            snapshot.replaceSearchCriteria(populationCriteria(context, snapshot.getSearchCriteria(),
                    request.getSearchCriteria(), snapshot, scope, 0));
            snapshot.setPropagateDimensions(children);
            // statsFrom is executed by the provider under the list request. Its
            // own roll-ups and independent membership predicates need the same
            // preparation as a top-level aggregate, once per alias and invocation.
            var aggregates = request.getDynamicAggregateAttributes();
            if (aggregates.isEmpty() || executesAggregatesThroughContext(request)) return snapshot;
            for (int i = 0; i < aggregates.size(); i++) {
                var aggregate = aggregates.get(i);
                SearchRequest<?> child = aggregate.getAggregateRequest();
                var childScope = scope.deriveAggregation(aggregate, null);
                // A policy may append criteria. Never enrich the reusable template.
                if (policy != null) child = BaseRequest.internalAggregateCopy(child, childScope);
                snapshot.getDynamicAggregateAttributes().get(i)
                        .setAggregateRequest(prepare(context, child, childScope));
            }
            return snapshot;
        } finally { active.remove(request); }
    }

    /**
     * Generated rollUpTo binds both an identity-membership predicate and a
     * dimension edge to the same parent builder. The statistical join already
     * enforces that parent's eligibility and cell bounds. Materializing the
     * grouped parent as entity IDs would instead lose its source population.
     * A reference to that exact parent is true within this join's population,
     * including inside OR/NOT. Independent business subqueries are not edges.
     * Preserve other branches for normal metadata/policy validation, even when
     * a linked membership makes an OR logically true. Never rewrite a builder.
     */
    private SearchCriteria populationCriteria(UserContext context, SearchCriteria criteria,
            SearchCriteria original, SearchRequest<?> owner, QueryRequestScope scope, int depth) {
        if (depth > 64) throw new TeaQLRuntimeException("Statistical membership expression exceeds 64 levels");
        if (criteria instanceof SubQuerySearchCriteria membership
                && BaseEntity.ID_PROPERTY.equals(membership.getDependsOnPropertyName())
                && owner.getPropagateDimensions().get(membership.getPropertyName()) == membership.getDependsOn()) return null;
        if (criteria instanceof SubQuerySearchCriteria membership) {
            // Freeze ordinary operands, but authorize the original native
            // request so generated-type policy hooks remain available.
            if (!(original instanceof SubQuerySearchCriteria source))
                throw new TeaQLRuntimeException("Statistical predicate snapshot changed structure");
            var child = source.getDependsOn();
            // An ordinary membership can itself contain statistical descendants.
            // Authorize and freeze that real request too, without pretending it
            // is an aggregate operation or flattening away its local comment.
            var parentScope = child.hasSimpleAgg() || !child.getPropagateDimensions().isEmpty()
                    ? scope.deriveOperation(child.getTypeName(), QueryOperation.framework(
                            QueryOperation.Kind.AGGREGATE, null, membership.getPropertyName())) : scope;
            var childScope = parentScope.deriveChild(child.getTypeName(), child.comment());
            return new SubQuerySearchCriteria(membership.getPropertyName(), prepare(context, child, childScope),
                    membership.getDependsOnPropertyName());
        }
        if (criteria != null && (criteria.getClass() == io.teaql.core.criteria.AND.class
                || criteria.getClass() == io.teaql.core.criteria.OR.class)) {
            boolean conjunction = criteria.getClass() == io.teaql.core.criteria.AND.class;
            var remaining = new java.util.ArrayList<SearchCriteria>();
            int index = 0;
            for (var operand : ((FunctionApply) criteria).getExpressions()) {
                if (!(operand instanceof SearchCriteria condition))
                    throw new TeaQLRuntimeException("Statistical source Boolean expression requires conditions");
                var source = ((FunctionApply) original).getExpressions().get(index++);
                if (!(source instanceof SearchCriteria sourceCondition))
                    throw new TeaQLRuntimeException("Statistical predicate snapshot changed structure");
                var normalized = populationCriteria(context, condition, sourceCondition, owner, scope, depth + 1);
                if (normalized == null && !conjunction) normalized = identityPresent();
                if (normalized != null) remaining.add(normalized);
            }
            if (remaining.isEmpty()) return null;
            if (remaining.size() == 1) return remaining.get(0);
            return conjunction ? SearchCriteria.and(remaining.toArray(SearchCriteria[]::new))
                    : SearchCriteria.or(remaining.toArray(SearchCriteria[]::new));
        }
        if (criteria != null && criteria.getClass() == io.teaql.core.criteria.NOT.class) {
            var function = (FunctionApply) criteria;
            if (function.getExpressions().size() != 1 || !(function.first() instanceof SearchCriteria condition))
                throw new TeaQLRuntimeException("Statistical source NOT requires one condition");
            if (!(((FunctionApply) original).first() instanceof SearchCriteria sourceCondition))
                throw new TeaQLRuntimeException("Statistical predicate snapshot changed structure");
            var normalized = populationCriteria(context, condition, sourceCondition, owner, scope, depth + 1);
            // A persistent observation has a non-null identity. This expresses
            // false using the existing typed AST, not raw SQL or bind payloads.
            return normalized == null ? new io.teaql.core.criteria.IsNull(new PropertyReference(BaseEntity.ID_PROPERTY))
                    : SearchCriteria.not(normalized);
        }
        return criteria;
    }

    private static SearchCriteria identityPresent() {
        return new io.teaql.core.criteria.IsNotNull(new PropertyReference(BaseEntity.ID_PROPERTY));
    }
}

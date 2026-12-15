package io.teaql.runtime;

import io.teaql.core.*;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.PropertyDescriptor;
import io.teaql.core.meta.Relation;
import io.teaql.core.checker.CheckException;
import io.teaql.core.checker.CheckResult;
import io.teaql.core.checker.Checker;
import io.teaql.core.businessid.BusinessIdAllocator;
import io.teaql.core.businessid.BusinessIdKeyProvider;
import io.teaql.core.businessid.BusinessIdSchemaContributor;
import io.teaql.core.businessid.BusinessIdService;
import io.teaql.core.businessid.BusinessClock;
import io.teaql.runtime.businessid.DefaultBusinessIdService;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceCodecFactory;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.core.reference.RoundTripReferenceCodec;
import io.teaql.core.reference.RoundTripReferenceProvider;
import io.teaql.runtime.businessid.SystemBusinessClock;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class TeaQLRuntime implements AutoCloseable {
    private final ThreadLocal<ContextTransaction> activeContextTransaction = new ThreadLocal<>();
    private final EntityMetaFactory metadata;
    private final DataServiceRegistry registry;
    private final QueryPolicy queryPolicy;
    private final MutationPolicyRegistry mutationPolicyRegistry;
    private final MutationPolicyApprovalProvider mutationPolicyApprovalProvider;
    private final InternalIdGenerationService idGenerationService;
    private final RuntimeLogSink logSink;
    private final RuntimeLogger logger;
    private final RuntimeTelemetry operationTelemetry;
    private final boolean queryExecutionLoggingEnabled;
    private final boolean mutationExecutionLoggingEnabled;
    private final RuntimeTelemetry telemetry;
    private final boolean ownsTelemetry;
    private boolean telemetryClosed;
    private final SchemaExecutor schemaExecutor;
    private final BusinessIdService businessIdService;
    private final BusinessIdSchemaContributor businessIdSchemaContributor;
    private final BusinessIdKeyProvider businessIdKeyProvider;
    private final ObjectReferenceCodec objectReferenceCodec;
    private final RoundTripReferenceCodec roundTripReferenceCodec;
    private final BusinessClock businessClock;
    private final CommittedMutationRecorder committedMutationRecorder;
    private final Map<String, Checker<?>> checkers = new java.util.concurrent.ConcurrentHashMap<>();
    private volatile io.teaql.core.checker.CheckerPresentation.Model checkerPresentation =
            io.teaql.core.checker.CheckerPresentation.Model.empty();
    private final List<GeneratedSchemaBootstrap> generatedBootstraps =
            new java.util.concurrent.CopyOnWriteArrayList<>();
    private final Set<String> emittedMutationGovernanceWarnings =
            java.util.concurrent.ConcurrentHashMap.newKeySet();

    private TeaQLRuntime(Builder builder) {
        this.objectReferenceCodec = builder.resolveObjectReferenceCodec();
        this.metadata = builder.metadata;
        this.registry = builder.registry != null ? builder.registry : new DefaultDataServiceRegistry();
        this.queryPolicy = builder.queryPolicy;
        this.mutationPolicyRegistry = builder.mutationPolicyRegistry;
        this.mutationPolicyApprovalProvider = builder.mutationPolicyApprovalProvider;
        this.idGenerationService = builder.idGenerationService;
        this.logger = builder.logger != null ? builder.logger : new RuntimeLogger(builder.loggingOptions);
        this.logSink = builder.customLogSink ? builder.logSink : new RuntimeDiagnosticLogSink(logger);
        this.queryExecutionLoggingEnabled = builder.queryExecutionLoggingEnabled;
        this.mutationExecutionLoggingEnabled = builder.mutationExecutionLoggingEnabled;
        this.ownsTelemetry = builder.telemetry == null;
        this.telemetry = builder.telemetry != null ? builder.telemetry
                : TelemetryStartup.initialize(System.getenv(), TeaQLRuntime.class.getClassLoader());
        this.operationTelemetry = new RuntimeLoggingTelemetry(telemetry, logger);
        this.schemaExecutor = builder.schemaExecutor;
        this.businessIdService = builder.businessIdService;
        this.businessIdSchemaContributor = builder.businessIdSchemaContributor;
        this.businessIdKeyProvider = builder.businessIdKeyProvider;
        this.roundTripReferenceCodec = builder.roundTripReferenceProvider == null
                ? null
                : new RoundTripReferenceCodec(builder.roundTripReferenceProvider);
        this.businessClock = builder.businessClock;
        this.committedMutationRecorder = builder.committedMutationRecorder;
    }

    public static Builder builder() {
        return new Builder();
    }

    public EntityMetaFactory getMetadata() {
        return metadata;
    }

    public DataServiceRegistry getRegistry() {
        return registry;
    }

    public QueryPolicy getQueryPolicy() {
        return queryPolicy;
    }

    public MutationPolicyRegistry getMutationPolicyRegistry() {
        return mutationPolicyRegistry;
    }

    public MutationPolicyApprovalProvider getMutationPolicyApprovalProvider() {
        return mutationPolicyApprovalProvider;
    }

    public InternalIdGenerationService getIdGenerationService() {
        return idGenerationService;
    }

    public RuntimeLogSink getLogSink() {
        return logSink;
    }

    public boolean isExecutionLoggingEnabled() {
        return queryExecutionLoggingEnabled || mutationExecutionLoggingEnabled;
    }

    public boolean isQueryExecutionLoggingEnabled() { return queryExecutionLoggingEnabled; }

    public boolean isMutationExecutionLoggingEnabled() { return mutationExecutionLoggingEnabled; }

    public boolean requiresSensitiveSqlLogData() {
        return logSink != null && logSink.requiresSensitiveSqlData() && LogPrivacy.plaintextEnabled();
    }

    public RuntimeTelemetry getTelemetry() {
        return telemetry;
    }

    public RuntimeLogger getLogger() { return logger; }

    public RuntimeTelemetry getOperationTelemetry() { return operationTelemetry; }

    @Override
    public synchronized void close() {
        if (!ownsTelemetry || telemetryClosed) return;
        telemetryClosed = true;
        try { telemetry.shutdown(); }
        catch (Throwable ignored) { TelemetryStartup.notice("TeaQL telemetry: owned shutdown failed; business outcome unchanged."); }
    }

    SchemaExecutor getSchemaExecutor() {
        return schemaExecutor;
    }

    BusinessIdService getBusinessIdService() {
        return businessIdService;
    }

    BusinessClock getBusinessClock() {
        return businessClock;
    }

    BusinessIdSchemaContributor getBusinessIdSchemaContributor() {
        return businessIdSchemaContributor;
    }

    CommittedEventSchemaContributor getCommittedEventSchemaContributor() {
        return committedMutationRecorder instanceof CommittedEventSchemaContributor contributor
                ? contributor : null;
    }

    BusinessIdKeyProvider getBusinessIdKeyProvider() {
        return businessIdKeyProvider;
    }

    ObjectReferenceCodec getObjectReferenceCodec() {
        return objectReferenceCodec;
    }

    RoundTripReferenceCodec getRoundTripReferenceCodec() {
        return roundTripReferenceCodec;
    }

    /** Installs a passive generated manifest. Database schemas remain unchanged. */
    public synchronized TeaQLRuntime install(RuntimeModule module) {
        var combinedPresentation = checkerPresentation.merge(module.checkerPresentation());
        module.install(metadata);
        module.checkers().forEach(checker -> checkers.put(checker.type(), checker));
        generatedBootstraps.addAll(module.bootstraps());
        checkerPresentation = combinedPresentation;
        return this;
    }

    io.teaql.core.checker.CheckerPresentation.Model getCheckerPresentationModel() { return checkerPresentation; }

    GeneratedSchemaBootstrap getGeneratedSchemaBootstrap() {
        if (generatedBootstraps.isEmpty()) return null;
        return context -> generatedBootstraps.forEach(bootstrap -> bootstrap.ensure(context));
    }

    public void recordExecutionMetadata(UserContext context, ExecutionMetadata metadata) {
        if (metadata.getSqlExecutionCorrelation() != null) {
            try {
                telemetry.recordDiagnostic(SqlDiagnosticEvent.project(metadata));
            } catch (Throwable ignored) {
                // No unsafe fallback: exporting diagnostics never changes business behavior.
            }
        }
        boolean logging = metadata.getOperation() == DataServiceOperation.QUERY
                ? isQueryExecutionLoggingEnabled() : isMutationExecutionLoggingEnabled();
        if (logging && logSink != null) {
            try {
                logSink.writeExecutionLog(context,
                        LogPrivacy.sql(metadata, requiresSensitiveSqlLogData()));
            } catch (RuntimeException ignored) {
                // Diagnostics are fail-open. Never print the exception: a custom
                // sink failure may itself contain the unmasked SQL or values.
            }
        }
    }

    io.teaql.core.SqlStatementObservation startSqlStatement(String backend, DataServiceOperation operation) {
        try { if (!telemetry.recordsSqlDiagnostics()) return io.teaql.core.SqlStatementObservation.NOOP; }
        catch (Throwable ignored) { return io.teaql.core.SqlStatementObservation.NOOP; }
        String family = operation == null ? "unknown" : operation.name().toLowerCase(java.util.Locale.ROOT);
        var scope = RuntimeTelemetry.startSafely(operationTelemetry, new RuntimeTelemetry.Operation("provider", backend + ".statement",
                Map.of("teaql.provider.kind", backend, "teaql.provider.operation", family,
                        "teaql.provider.execution", "statement")));
        return new io.teaql.core.SqlStatementObservation() {
            @Override public boolean enabled() { return true; }
            @Override public io.teaql.core.SqlExecutionCorrelation correlation() { return scope.correlation(); }
            @Override public void success() { scope.success(); }
            @Override public void failure(Throwable failure) { scope.failure(failure); }
            @Override public void detach() { scope.detach(); }
            @Override public Activation activate() { var activation = scope.activate(); return activation::close; }
        };
    }

    public <T extends Entity> SmartList<T> executeForList(UserContext context, SearchRequest<T> request) {
        return onContext(context, () -> executeForListOnContext(context, request));
    }

    @SuppressWarnings("unchecked")
    private <T extends Entity> SmartList<T> executeForListOnContext(UserContext context, SearchRequest<T> request) {
        RuntimeTelemetry.Scope telemetryScope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("query", request.getTypeName() + ".list",
                        Map.of("teaql.entity.type", request.getTypeName())));
        try {
        QueryIntent intent = QueryIntent.of(request.comment(), request.purpose());
        var requestScope = QueryRequestScope.capture(request);
        enforceMaterializedLimit(request, request.hardLimit());
        // Existing customer policies may use generated typed request methods.
        // Freeze their result only after that hook, while the intent header was
        // captured beforehand and cannot be overwritten by the policy. Statistical
        // membership predicates need the same child policy/scope preparation even
        // when the outer result is an ordinary entity list rather than aggregation.
        request = new StatisticsRequestPreparation(queryPolicy).prepare(context, request, requestScope);
        if (request.getAggregations() != null && !request.getAggregations().getDimensions().isEmpty()) {
            throw new TeaQLRuntimeException("Grouped projections require the aggregation result boundary");
        }
        QueryOperation countOperation = requestedListCount(request);
        SearchRequest<?> countRequest = null;
        String countAlias = null;
        if (countOperation != null) {
            countAlias = countOperation.alias() == null ? TeaQLConstants.ROOT_LIST_PARAMETER_NAME : countOperation.alias();
            BaseRequest<?> snapshot = (BaseRequest<?>) request;
            countRequest = new QueryRequestSnapshot(snapshot.internalCountRequest(countAlias),
                    requestScope.deriveOperation(request.getTypeName(), countOperation), request);
            String alias = countAlias;
            snapshot.getAggregations().getAggregates().removeIf(aggregate -> alias.equals(aggregate.name()));
        }
        SmartList<T> result = executeForListResolved(context, request, intent);
        if (countRequest != null && !(result.aggregationNumberProperties().get(countAlias) instanceof Number)) {
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(request.getTypeName());
            String route = descriptor.getDataService();
            if (route == null || route.isEmpty()) route = "default";
            requireTransactionExecutor(context, route);
            QueryResult count = registry.resolveQueryExecutor(route).query(context, new DefaultQueryRequest(countRequest, intent));
            if (!(count instanceof DefaultQueryResult counted) || counted.getAggregationResult() == null) {
                throw new TeaQLRuntimeException("Requested list count is not supported for route: " + route);
            }
            if (result.isSharedEmpty()) result = new SmartList<>();
            result.addAggregationResult(context, counted.getAggregationResult());
        }
        if (countRequest != null) result.__internalSetPageCountAlias(countAlias);
        telemetryScope.success(Map.of("teaql.result.cardinality", result.size()));
        return result;
        } catch (RuntimeException | Error error) {
            telemetryScope.failure(error);
            throw error;
        }
    }

    /** A declared count accompanies entity rows or independent scalar aliases. */
    private static QueryOperation requestedListCount(SearchRequest<?> request) {
        QueryOperation operation = request.pageCountOperation();
        if (operation == null || !(request instanceof BaseRequest<?>)) return null;
        var aggregations = request.getAggregations();
        if (aggregations == null || !aggregations.getDimensions().isEmpty()) return null;
        String alias = operation.alias() == null ? TeaQLConstants.ROOT_LIST_PARAMETER_NAME : operation.alias();
        return aggregations.getAggregates().stream().anyMatch(aggregate -> alias.equals(aggregate.name())
                && aggregate.getExpression() instanceof AggrExpression expression
                && expression.getOperator() == AggrFunction.COUNT) ? operation : null;
    }

    /** Executes a business-facing streaming query after the same policy gate as list queries. */
    public <T extends Entity> Stream<T> executeForStream(
            UserContext context, SearchRequest<T> request) {
        return onContext(context, () -> executeForStreamOnContext(context, request));
    }

    private <T extends Entity> Stream<T> executeForStreamOnContext(UserContext context, SearchRequest<T> request) {
        RuntimeTelemetry.Scope scope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("query", request.getTypeName() + ".stream",
                        Map.of("teaql.entity.type", request.getTypeName())));
        try {
        QueryIntent intent = QueryIntent.of(request.comment(), request.purpose());
        var requestScope = QueryRequestScope.capture(request);
        request = new StatisticsRequestPreparation(queryPolicy).prepare(context, request, requestScope);
        return RuntimeQueryStream.wrap(executeForStreamResolved(context, request, intent), scope);
        } catch (RuntimeException | Error failure) {
            scope.failure(failure); throw failure;
        }
    }

    /**
     * Executes a framework-owned nested stream under an already-authorized root query. The
     * nested request still passes through QueryPolicy before reaching the provider.
     */
    public <T extends Entity> Stream<T> internalExecuteForStream(
            UserContext context, SearchRequest<T> request) {
        return onContext(context, () -> internalExecuteForStreamOnContext(context, request));
    }

    private <T extends Entity> Stream<T> internalExecuteForStreamOnContext(UserContext context, SearchRequest<T> request) {
        QueryIntent intent = requireInheritedQueryIntent(request);
        var requestScope = QueryRequestScope.capture(request);
        request = new StatisticsRequestPreparation(queryPolicy).prepare(context, request, requestScope);
        return executeForStreamResolved(context, request, intent);
    }

    @SuppressWarnings("unchecked")
    private <T extends Entity> Stream<T> executeForStreamResolved(
            UserContext context, SearchRequest<T> request, QueryIntent intent) {
        var aggregations = request.getAggregations();
        if (request.hasSimpleAgg() || (aggregations != null && !aggregations.getDimensions().isEmpty())) {
            throw new TeaQLRuntimeException(
                    "Entity streams require entity rows; use an aggregation or projection result for aggregate/grouped queries");
        }
        request = entityProjectionRequest(request);
        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(request.getTypeName());
        String route = descriptor != null ? descriptor.getDataService() : null;
        if (route == null || route.isEmpty()) {
            route = "default";
        }
        DataServiceExecutor executor = registry.resolve(route);
        requireTransactionExecutor(context, route);
        if (executor instanceof StreamingQueryExecutor streamingQueryExecutor) {
            return streamingQueryExecutor.queryForStream(context, new DefaultQueryRequest(request, intent));
        }
        throw new TeaQLRuntimeException("Streaming query is not supported for route: " + route);
    }

    /**
     * Executes a framework-owned nested query with the explicit provenance of its
     * already-authorized root request, never a Context trace stack. Nested relation
     * requests do not require a second caller-supplied business purpose.
     */
    public <T extends Entity> SmartList<T> internalExecuteForList(
            UserContext context, SearchRequest<T> request) {
        return onContext(context, () -> internalExecuteForListOnContext(context, request));
    }

    private <T extends Entity> SmartList<T> internalExecuteForListOnContext(UserContext context, SearchRequest<T> request) {
        Map<String, Object> relationAttributes = new java.util.LinkedHashMap<>();
        relationAttributes.put("teaql.entity.type", request.getTypeName());
        copyRelationPlanAttribute(request, relationAttributes,
                "teaql.internal.top_n.parent_count", "teaql.relation.parent_count");
        copyRelationPlanAttribute(request, relationAttributes,
                "teaql.internal.top_n.per_parent_limit", "teaql.relation.per_parent_limit");
        copyRelationPlanAttribute(request, relationAttributes,
                "teaql.internal.top_n.probe_threshold", "teaql.relation.configured_probe_threshold");
        copyRelationPlanAttribute(request, relationAttributes,
                "teaql.internal.top_n.selected_plan", "teaql.relation.selected_plan");
        copyRelationPlanAttribute(request, relationAttributes,
                "teaql.internal.top_n.probe_count", "teaql.relation.probe_count");
        RuntimeTelemetry.Scope relationScope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("relation_load", request.getTypeName() + ".relation",
                        relationAttributes));
        try {
        QueryIntent intent = requireInheritedQueryIntent(request);
        // This is a framework-owned contributing population, not an outer page.
        // Never inject the materialized-list ceiling into statistics or relations.
        Slice nestedSlice = request.getSlice();
        if (nestedSlice != null && (nestedSlice.getOffset() < 0 || nestedSlice.getSize() < 0))
            throw new IllegalArgumentException("nested query offset and limit must not be negative");
        request = new StatisticsRequestPreparation(queryPolicy)
                .prepare(context, request, QueryRequestScope.capture(request));
        if (request instanceof BaseRequest<?> snapshot && snapshot.getSlice() != null
                && !snapshot.getSlice().hasExplicitPage()) snapshot.setSlice(null);
        SmartList<T> result = executeForListResolved(context, request, intent);
        relationScope.success(Map.of("teaql.result.cardinality", result.size()));
        return result;
        } catch (RuntimeException | Error error) {
            relationScope.failure(error);
            throw error;
        }
    }

    private static void copyRelationPlanAttribute(
            SearchRequest<?> request, Map<String, Object> attributes, String extension, String attribute) {
        Object value = request.getExtension(extension);
        if (value != null) attributes.put(attribute, value);
    }

    private static QueryIntent requireInheritedQueryIntent(SearchRequest<?> request) {
        QueryIntent intent = request.inheritedQueryIntent();
        if (intent == null) {
            throw new TeaQLRuntimeException(
                    "[INTERNAL QUERY CONTEXT REQUIRED] Nested query requires an explicit validated root request intent.");
        }
        return intent;
    }

    private static void enforceMaterializedLimit(SearchRequest<?> request, int hardLimit) {
        Slice slice = request.getSlice();
        if (slice == null) {
            throw new TeaQLRuntimeException("[QUERY HARD LIMIT] An unlimited materialized query is not allowed");
        }
        if (slice.getOffset() < 0) {
            throw new IllegalArgumentException("offset must not be negative");
        }
        int requested = slice.getSize();
        if (requested <= 0) {
            slice.setSize(hardLimit);
            return;
        }
        if (requested > hardLimit) {
        throw new TeaQLRuntimeException("[QUERY HARD LIMIT] Requested limit " + requested
             + " exceeds hard limit " + hardLimit);
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends Entity> SmartList<T> executeForListResolved(
            UserContext context, SearchRequest<T> request, QueryIntent intent) {
        request = entityProjectionRequest(request);
        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(request.getTypeName());
        String route = descriptor.getDataService();
        if (route == null || route.isEmpty()) {
            route = "default";
        }
        requireTransactionExecutor(context, route);
        QueryExecutor queryExecutor = registry.resolveQueryExecutor(route);
        if (queryExecutor == null) {
            throw new TeaQLRuntimeException("No QueryExecutor registered for route: " + route);
        }
        QueryRequest queryRequest = new DefaultQueryRequest(request, intent);
        RuntimeTelemetry.Scope providerScope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("provider", route + ".query", Map.of(
                        "teaql.provider.kind", route,
                        "teaql.provider.operation", "query")));
        QueryResult queryResult;
        try {
            queryResult = queryExecutor.query(context, queryRequest);
            providerScope.success();
        } catch (RuntimeException | Error error) {
            providerScope.failure(error);
            throw error;
        }
        if (queryResult instanceof DefaultQueryResult result) {
            SmartList<T> rows = (SmartList<T>) result.getResult();
            if (result.getAggregationResult() != null) {
                if (rows.isSharedEmpty()) rows = new SmartList<>();
                rows.addAggregationResult(context, result.getAggregationResult());
            }
            return rows;
        }
        throw new TeaQLRuntimeException(
                "Unsupported QueryResult type: " + queryResult.getClass().getName());
    }

    /** Entity rows always carry identity and optimistic version, even after a policy
     * or a low-level caller removes their projections. Aggregate rows are not entities.
     * Copy only the exceptional incomplete projection; never widen business fields or
     * mutate a reusable caller request. */
    private static <T extends Entity> SearchRequest<T> entityProjectionRequest(SearchRequest<T> request) {
        // An empty projection means provider-default full entity loading, not zero fields.
        if (request.getProjections().isEmpty()) return request;
        var aggregations = request.getAggregations();
        if (aggregations != null && (!aggregations.getAggregates().isEmpty()
                || !aggregations.getSimpleDimensions().isEmpty()
                || !aggregations.getComplexDimensions().isEmpty())) return request;
        boolean id = false;
        boolean version = false;
        for (var projection : request.getProjections()) {
            id |= BaseEntity.ID_PROPERTY.equals(projection.name());
            version |= BaseEntity.VERSION_PROPERTY.equals(projection.name());
        }
        if (id && version) return request;
        var normalized = new QueryRequestSnapshot<T>(request, request.requestScope(), request.diagnosticSource());
        if (!id) normalized.selectProperty(BaseEntity.ID_PROPERTY);
        if (!version) normalized.selectProperty(BaseEntity.VERSION_PROPERTY);
        return normalized;
    }

    public <T extends Entity> AggregationResult aggregation(UserContext context, SearchRequest<T> request) {
        return onContext(context, () -> aggregationOnContext(context, request));
    }

    private <T extends Entity> AggregationResult aggregationOnContext(UserContext context, SearchRequest<T> request) {
        QueryIntent intent = QueryIntent.of(request.comment(), request.purpose());
        request = new StatisticsRequestPreparation(queryPolicy)
                .prepare(context, request, QueryRequestScope.capture(request));
        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(request.getTypeName());
        String route = descriptor.getDataService();
        if (route == null || route.isEmpty()) {
            route = "default";
        }
        requireTransactionExecutor(context, route);
        QueryExecutor queryExecutor = registry.resolveQueryExecutor(route);
        if (queryExecutor == null) {
            throw new TeaQLRuntimeException("No QueryExecutor registered for route: " + route);
        }
        QueryRequest queryRequest = new DefaultQueryRequest(request, intent);
        QueryResult queryResult = queryExecutor.query(context, queryRequest);
        if (queryResult instanceof DefaultQueryResult) {
            return ((DefaultQueryResult) queryResult).getAggregationResult();
        }
        throw new TeaQLRuntimeException("Unsupported QueryResult type: " + queryResult.getClass().getName());
    }

    <T> T transaction(DefaultUserContext context, Function<UserContext, T> work) {
        return onContext(context, () -> transactionOnContext(context, work));
    }

    private <T> T transactionOnContext(DefaultUserContext context, Function<UserContext, T> work) {
        ContextTransaction existing = context.contextTransaction();
        if (existing != null) {
            existing.requireWritable();
            try {
                return work.apply(context);
            } catch (RuntimeException | Error failure) {
                existing.fail(failure);
                throw failure;
            }
        }

        TransactionExecutor executor = contextTransactionExecutor();
        if (executor.hasActiveTransaction())
            throw new IllegalStateException("The data service already has an externally owned transaction");

        var scope = new ContextTransaction(executor);
        var view = context.transactionView(scope);
        try {
            return executor.executeInTransaction(view, () -> {
                if (!executor.registerTransactionSynchronization(view, scope::confirmCommit, () -> {}, scope::fenceReplay))
                    throw new IllegalStateException("The data service cannot confirm transaction completion");
                activeContextTransaction.set(scope);
                try {
                    T result = work.apply(view);
                    scope.throwIfFailed();
                    return result;
                } catch (RuntimeException | Error failure) {
                    scope.fail(failure);
                    scope.throwIfFailed();
                    throw failure;
                } finally {
                    activeContextTransaction.remove();
                    scope.close();
                }
            });
        } catch (RuntimeException | Error failure) {
            if (scope.committed()) throw new TransactionCommittedException(failure);
            throw failure;
        } finally {
            scope.release();
        }
    }

    private <T> T onContext(UserContext context, Supplier<T> work) {
        ContextTransaction bound = context instanceof DefaultUserContext user ? user.contextTransaction() : null;
        if (bound != null) {
            bound.requireAccess();
            if (bound != activeContextTransaction.get())
                throw new IllegalStateException("Transaction UserContext is outside its callback");
            return work.get();
        }
        ContextTransaction active = activeContextTransaction.get();
        if (active == null) return work.get();
        return active.executor().withoutActiveTransaction(() -> {
            activeContextTransaction.remove();
            try { return work.get(); }
            finally { activeContextTransaction.set(active); }
        });
    }

    private TransactionExecutor contextTransactionExecutor() {
        var defaultExecutor = registry.resolveTransactionExecutor(DataServiceRoute.DEFAULT.name());
        if (defaultExecutor.isPresent()) return defaultExecutor.get();
        Set<DataServiceExecutor> providers = Collections.newSetFromMap(new IdentityHashMap<>());
        for (EntityDescriptor descriptor : metadata.allEntityDescriptors()) {
            String route = descriptor.getDataService();
            if (route == null || route.isEmpty()) route = DataServiceRoute.DEFAULT.name();
            providers.add(registry.resolve(route));
        }
        if (providers.size() == 1 && providers.iterator().next() instanceof TransactionExecutor transaction)
            return transaction;
        throw new IllegalStateException("UserContext requires a single configured transactional data service");
    }

    private void requireTransactionExecutor(UserContext context, String route) {
        if (context instanceof DefaultUserContext user && user.contextTransaction() != null)
            user.contextTransaction().requireExecutor(registry.resolve(route));
    }

    public void saveGraph(UserContext context, Object items) {
        if (items instanceof Entity) {
            saveGraph(context, (Entity) items);
            return;
        }
        if (items instanceof Collection) {
        for (Object item : (Collection<?>) items) {
         saveGraph(context, item);
        }
        }
    }

    public void saveGraph(UserContext context, Entity entity) {
        onContext(context, () -> {
            saveGraphOnContext(context, entity);
            return null;
        });
    }

    private void saveGraphOnContext(UserContext context, Entity entity) {
        ContextTransaction scope = context instanceof DefaultUserContext user ? user.contextTransaction() : null;
        RuntimeTelemetry.Scope telemetryScope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("mutation", entity.typeName() + ".save", Map.of(
                        "teaql.entity.type", entity.typeName(),
                        "teaql.mutation.kind", "save")));
        try {
            if (scope != null) {
                scope.requireAccess();
                if (entity instanceof BaseEntity root) scope.track(root);
                scope.requireWritable();
                EntityDescriptor routed = metadata.resolveEntityDescriptor(entity.typeName());
                String name = routed.getDataService();
                requireTransactionExecutor(context, name == null || name.isEmpty() ? "default" : name);
            }
            requireGraphReplayAllowed(entity, scope, Collections.newSetFromMap(new IdentityHashMap<>()));
            MutationIntent intent = MutationIntent.of(entity.getComment());
            if (entity instanceof BaseEntity root && root.isNew() && root.isMarkedAsDelete()) {
                throw new TeaQLRuntimeException("CANCELLED_NEW_ROOT: A cancelled new root has no persisted entity to return");
            }
            CanonicalMutationFields.validateGraph(context, metadata, entity);
            io.teaql.runtime.mutation.MutationVersionAdmission.validateGraph(metadata, entity);
            // Get entity's own EntityMutationLedger
            EntityMutationLedger entityMutationLedger = ((BaseEntity) entity).getEntityMutationLedger();
            checkAndFix(context, entity);

            // Allocate identifiers before roots are merged. New children commonly
            // receive their field updates while their id is still null, so those
            // updates cannot yet have been recorded in an EntityMutationLedger ledger.
            assignMissingGraphIds(
                    context, entity, Collections.newSetFromMap(new IdentityHashMap<>()));

            // Merge related entities' EntityMutationLedgers into this one
            mergeRelatedEntityMutationLedgers(
                    entity,
                    entityMutationLedger,
                    Collections.newSetFromMap(new IdentityHashMap<>()));
            recordGraphChanges(
                    entity,
                    entityMutationLedger,
                    Collections.newSetFromMap(new IdentityHashMap<>()));

            Map<EntityKey, MutationTraceScope> traceScopes = new HashMap<>();
            MutationTraceScope graphScope = MutationTraceScope.append(
                    null, entity.typeName(), entity.getId(), intent.comment());
            traceScopes.put(new EntityKey(entity.typeName(), entity.getId()), graphScope);
            Set<Entity> traceVisited = Collections.newSetFromMap(new IdentityHashMap<>());
            traceVisited.add(entity);
            visitRelatedEntities(entity, child -> collectMutationTraceScopes(child, graphScope, traceScopes, traceVisited));

            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(entity.typeName());
            String route = descriptor.getDataService();
            if (route == null || route.isEmpty()) {
                route = "default";
            }

            MutationExecutor mutationExecutor = registry.resolveMutationExecutor(route);
            if (mutationExecutor == null) {
                throw new TeaQLRuntimeException("No MutationExecutor registered for route: " + route);
            }

            Map<io.teaql.core.EntityKey, io.teaql.core.BaseEntity> realEntities = new java.util.HashMap<>();
            collectRealEntities(
                    entity,
                    realEntities,
                    Collections.newSetFromMap(new IdentityHashMap<>()));
            Map<BaseEntity, PersistenceState> persistenceStates = new IdentityHashMap<>();
            realEntities.values().forEach(value -> persistenceStates.put(
                    value,
                    new PersistenceState(
                            value.getVersion(), value.get$status(),
                            value.isPropertyLoaded(BaseEntity.VERSION_PROPERTY))));
            MutationPlan mutationPlan = buildMutationPlan(entity, entityMutationLedger, realEntities, intent,
                    UUID.randomUUID().toString());
            requireSingleMutationRoute(mutationPlan, route);
            // Inspect the complete post-Fix graph plan, not only the root's
            // status: an untouched root can still own a dirty descendant.
            // An actually empty plan needs no policy review or transaction.
            if (mutationPlan.operations().isEmpty()) {
                telemetryScope.success();
                return;
            }
            ReviewedMutationSnapshot reviewed = ReviewedMutationSnapshot.capture(mutationPlan, entityMutationLedger, metadata);
            MutationGovernanceSnapshot governance = reviewMutationPlan(context, mutationPlan);
            Runnable requireReviewedPlan = () -> reviewed.requireUnchanged(
                    buildMutationPlan(entity, entityMutationLedger, realEntities, intent, mutationPlan.executionId()),
                    entityMutationLedger);
            requireReviewedPlan.run();
            var dynamicChanges = preparedChanges(reviewed.preparedPlan()).dynamicChanges();
            if (committedMutationRecorder != null && !dynamicChanges.isEmpty()) {
                throw new TeaQLRuntimeException(
                        "Committed mutation capture cannot yet encode dynamic field changes");
            }
            var dynamicRequests = new ArrayList<io.teaql.data.dynamic.DynamicGraphMutation>();
            dynamicChanges.forEach((key, mutations) -> {
                if (!entityMutationLedger.deletedKeys().contains(key)) mutations.values().forEach(mutation -> dynamicRequests.add(
                        new io.teaql.data.dynamic.DynamicGraphMutation(io.teaql.data.dynamic.DynamicOwnerRef.of(key.entity(), key.id()), mutation,
                                realEntities.get(key).dynamicFields().metadata())));
            });
            Map<EntityKey, io.teaql.data.dynamic.DynamicFieldValues> dynamicReadbacks = dynamicRequests.isEmpty() ? Collections.emptyMap() : new HashMap<>();
            var completion = new GraphCompletion(() -> {
                entityMutationLedger.markCommittedStateRequiresReload();
                realEntities.values().forEach(target ->
                        target.getEntityMutationLedger().markCommittedStateRequiresReload());
            });
            Runnable rollback = captureGraphRollback(realEntities.values());
            Runnable fenceUnknown = () -> {
                entityMutationLedger.markTransactionOutcomeUnknownRequiresReload();
                realEntities.values().forEach(BaseEntity::__internalFenceTransactionReplay);
            };
            List<PendingMutation> completed;
            try {
                java.util.function.Supplier<List<PendingMutation>> executePlan = () -> {
                    if (mutationExecutor instanceof TransactionExecutor transactionExecutor) {
                        boolean ownsPhysicalTransaction = transactionExecutor.ownsNextPhysicalTransaction(context);
                        return transactionExecutor.executeInTransaction(context, () -> {
                            completion.synchronizedTransaction = transactionExecutor.registerTransactionSynchronization(
                                    context, completion::deliver, rollback, fenceUnknown);
                            if (scope != null && !completion.synchronizedTransaction)
                                throw new IllegalStateException("The data service cannot register transaction completion");
                            Map<EntityKey, Map<String, Object>> committedPreimages =
                                    committedMutationRecorder == null ? Map.of()
                                            : captureCommittedPreimages(context, mutationExecutor, mutationPlan);
                            io.teaql.data.dynamic.DynamicFieldsFacade dynamic = null;
                            if (!dynamicRequests.isEmpty()) {
                                dynamic = context.dynamicFields().comment(intent.comment()).purpose("runtime: persist audited graph extensions");
                                dynamic.prepareGraphMutations(transactionExecutor.transactionResource(), dynamicRequests);
                            }
                            // Transaction registration and dynamic preparation are extension
                            // points too; none may substitute an unreviewed pending plan.
                            requireReviewedPlan.run();
                            List<PendingMutation> results = executeLedgerPlan(context, reviewed, mutationExecutor,
                                    realEntities, governance, intent, traceScopes, graphScope);
                            if (dynamic != null) {
                                dynamic.applyGraphMutations(transactionExecutor.transactionResource(), dynamicRequests);
                                for (var entry : dynamicChanges.entrySet()) {
                                    if (entityMutationLedger.deletedKeys().contains(entry.getKey())) continue;
                                    BaseEntity target = realEntities.get(entry.getKey());
                                    if (target == null) throw new TeaQLRuntimeException("Dynamic mutation has no materialized target");
                                    var selection = new io.teaql.data.dynamic.DynamicFieldSelection();
                                    Set<String> codes = new TreeSet<>(target.dynamicFields().selectedCodes());
                                    codes.addAll(entry.getValue().keySet());
                                    for (String code : codes) selection.select(code, target.dynamicFields().metadata().requireType(code));
                                    var value = dynamic.owner(entry.getKey().entity(), entry.getKey().id()).readAll(selection);
                                    if (value == null) throw new TeaQLRuntimeException("Dynamic mutation readback omitted owner");
                                    dynamicReadbacks.put(entry.getKey(), value);
                                }
                            }
                            if (committedMutationRecorder != null && !results.isEmpty()) {
                                committedMutationRecorder.record(context, transactionExecutor.transactionResource(),
                                        intent, freezeCommittedFacts(results, committedPreimages));
                            }
                            // Verify before graph completion changes versions/clears intent.
                            // A late provider edit must roll back this transaction instead.
                            reviewed.requireUnchanged(
                                    buildMutationPlan(entity, entityMutationLedger, realEntities, intent, mutationPlan.executionId()),
                                    entityMutationLedger, true);
                            if (completion.synchronizedTransaction) {
                                prepareCommittedAudits(context, results, completion);
                                // A joined save must present authoritative versions to later saves in
                                // the same transaction. An owned save may reconcile after durable commit.
                                Runnable reconcile = () -> completeGraphPlan(results, dynamicReadbacks,
                                        realEntities, entityMutationLedger);
                                reconcileGraph(ownsPhysicalTransaction, completion, reconcile);
                            }
                            return results;
                        });
                    }
                    if (committedMutationRecorder != null) {
                        throw new TeaQLRuntimeException("Committed mutation capture requires one provider transaction");
                    }
                    if (!dynamicRequests.isEmpty()) throw new TeaQLRuntimeException("DYNAMIC_FIELD_TRANSACTION_BINDING_REQUIRED: native graph executor has no transaction");
                    requireReviewedPlan.run();
                    List<PendingMutation> results = executeLedgerPlan(
                            context, reviewed, mutationExecutor, realEntities, governance, intent, traceScopes, graphScope);
                    reviewed.requireUnchanged(
                            buildMutationPlan(entity, entityMutationLedger, realEntities, intent, mutationPlan.executionId()),
                            entityMutationLedger, true);
                    return results;
                };
                completed = executePlan.get();
            } catch (TransactionOutcomeUnknownException failure) {
                // The JDBC commit acknowledgement can fail after durable commit.
                // Restoring the old version would make this graph appear retryable.
                fenceUnknown.run();
                if (failure.originalError() != null) throw failure.originalError();
                throw failure;
            } catch (RuntimeException | Error failure) {
                if (!completion.synchronizedTransaction) restoreGraphPersistenceState(
                        entity,
                        entityMutationLedger,
                        persistenceStates,
                        Collections.newSetFromMap(new IdentityHashMap<>()));
                throw failure;
            }
            if (!completion.synchronizedTransaction) {
                prepareCommittedAudits(context, completed, completion);
                completion.reconcile = () -> completeGraphPlan(completed, dynamicReadbacks,
                        realEntities, entityMutationLedger);
                completion.deliver();
            }
            telemetryScope.success();
        } catch (RuntimeException | Error error) {
            if (scope != null) scope.fail(error);
            telemetryScope.failure(error);
            throw error;
        }
    }

    private void reconcileGraph(boolean ownsPhysicalTransaction, GraphCompletion completion, Runnable reconcile) {
        if (ownsPhysicalTransaction) {
            completion.reconcile = reconcile;
            return;
        }
        reconcile.run();
    }

    private void requireGraphReplayAllowed(Entity entity, ContextTransaction scope, Set<Entity> visited) {
        if (!visited.add(entity)) return;
        if (entity instanceof BaseEntity root) {
            if (scope != null) scope.track(root);
            if (root.__internalHasMutationLedger()) root.getEntityMutationLedger().requireSaveable();
            root.__internalRequireTransactionReplayAllowed();
        }
        visitRelatedEntities(entity, related -> requireGraphReplayAllowed(related, scope, visited));
    }

    /** One atomic plan cannot borrow a root provider for a different entity route. */
    private void requireSingleMutationRoute(MutationPlan plan, String rootRoute) {
        for (MutationOperation operation : plan.operations()) {
            String type = operation.entity().entity();
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(type);
            String route = descriptor.getDataService();
            if (route == null || route.isEmpty()) route = "default";
            if (!rootRoute.equals(route)) {
                throw new TeaQLRuntimeException(
                        "[CROSS-PROVIDER MUTATION] Atomic mutation plan contains entity '"
                                + type + "' on route '" + route
                                + "' outside its root route '" + rootRoute
                                + "'. Use independently audited saves or explicit orchestration.");
            }
        }
    }

    private void collectMutationTraceScopes(Entity entity, MutationTraceScope parent,
            Map<EntityKey, MutationTraceScope> scopes, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity baseEntity) || !visited.add(entity)) return;
        MutationTraceScope active = MutationTraceScope.append(
                parent, entity.typeName(), entity.getId(), entity.getComment());
        EntityKey key = new EntityKey(entity.typeName(), entity.getId());
        // A reference cannot replace the lineage of its materialized counterpart.
        if (baseEntity.get$status() != io.teaql.core.EntityStatus.REFER) scopes.put(key, active);
        visitRelatedEntities(entity, child -> collectMutationTraceScopes(child, active, scopes, visited));
    }

    private List<TraceNode> mutationTrace(ReviewedMutationSnapshot reviewed, EntityKey key,
            Map<EntityKey, MutationTraceScope> scopes, MutationTraceScope graphScope) {
        List<TraceNode> specific = reviewed.traceChain(key);
        if (specific != null && !specific.isEmpty()) return specific;
        MutationTraceScope scope = scopes.getOrDefault(key, graphScope);
        return scope.recover();
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private void checkAndFix(UserContext context, Entity entity) {
        if (checkers.isEmpty()) {
            var violations = io.teaql.core.checker.internal.FiniteScalarAdmission.collect(metadata, entity, true);
            if (!violations.isEmpty()) {
                var presentationModel = context.checkerPresentationModel();
                for (var violation : violations) violation.setPresentation(io.teaql.core.checker.CheckerPresentation.capture(
                        presentationModel, entity.typeName(), violation.getLocation()));
                context.translateCheckResults(violations);
                throw new CheckException(violations);
            }
            return;
        }
        try (var invocation = io.teaql.core.checker.internal.CheckerInvocation.openMutation(context, entity.typeName())) {
            context.beginFixEvidence();
            var contextUndo = new ArrayList<ContextFixCheckpoint>();
            try {
                captureContextFixRollback(entity, contextUndo,
                        Collections.newSetFromMap(new IdentityHashMap<>()));
                checkGraphMutations(context, entity, null,
                        Collections.newSetFromMap(new IdentityHashMap<>()));
                List<CheckResult> violations = (List<CheckResult>) invocation.attribute(Checker.TEAQL_DATA_CHECK_RESULT);
                var numeric = io.teaql.core.checker.internal.FiniteScalarAdmission.collect(metadata, entity, true);
                if (!numeric.isEmpty()) {
                    if (violations == null) violations = new ArrayList<>();
                    violations.addAll(numeric);
                }
                if (violations != null && !violations.isEmpty()) {
                    context.translateCheckResults(violations);
                    throw new CheckException(new ArrayList<>(violations));
                }
                // A customer Fix can normalize the last business edit back to
                // its persisted value. Automatic Context fields must not then
                // become the only reason to write. Keep the repaired business
                // values; undo only this entity's staged Context assignments.
                for (var checkpoint : contextUndo) {
                    if (!io.teaql.core.checker.internal.ContextFixFields.eligible(context, checkpoint.entity())) {
                        checkpoint.restore().run();
                    }
                }
                // Post-Fix admission belongs to the same staging boundary.
                CanonicalMutationFields.validateGraph(context, metadata, entity);
                io.teaql.runtime.mutation.MutationVersionAdmission.validateGraph(metadata, entity);
            } catch (RuntimeException | Error failure) {
                for (int index = contextUndo.size() - 1; index >= 0; index--) {
                    try { contextUndo.get(index).restore().run(); }
                    catch (RuntimeException | Error rollbackFailure) { failure.addSuppressed(rollbackFailure); }
                }
                throw failure;
            } finally {
                context.finishFixEvidence();
            }
        }
    }

    private record ContextFixCheckpoint(BaseEntity entity, Runnable restore) {}

    private void captureContextFixRollback(Entity entity, List<ContextFixCheckpoint> undo, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity base) || !visited.add(entity)) return;
        if (base.needPersist() && !base.isMarkedAsDelete()) {
            var fields = io.teaql.core.checker.internal.ContextFixFields.declared(
                    metadata.resolveEntityDescriptor(entity.typeName()));
            if (!fields.isEmpty()) undo.add(new ContextFixCheckpoint(base, base.__internalCaptureContextFix(fields)));
        }
        visitRelatedEntities(entity, child -> captureContextFixRollback(child, undo, visited));
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private void checkGraphMutations(UserContext context, Entity entity,
            io.teaql.core.checker.ObjectLocation location, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity base) || !visited.add(entity)) return;
        if (base.isNew() && base.isMarkedAsDelete()) return;
        // A subtype discriminator describes persisted family membership, not
        // the Java class materialized by this typed query. A School view cannot
        // be passed to AcademyChecker merely because its row came from Academy.
        Checker checker = checkers.get(entity.typeName());
        if (checker != null && checker.needCheck(context, base)) {
            checker.checkAndFix(context, base, location);
        }
        // An untouched partial parent must not hide a dirty descendant. Generated
        // Checkers may stop at that parent, so persistence walks the graph itself.
        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(entity.typeName());
        for (EntityDescriptor current = descriptor; current != null; current = current.getParent()) {
            for (PropertyDescriptor property : current.getProperties()) {
                if (!(property instanceof io.teaql.core.meta.Relation)) continue;
                String member = io.teaql.core.utils.NamingCase.toUnderlineCase(property.getName());
                var childLocation = location == null
                        ? io.teaql.core.checker.ObjectLocation.hashRoot(member) : location.member(member);
                Object value = entity.getProperty(property.getName());
                if (value instanceof Entity child) {
                    checkGraphMutations(context, child, childLocation, visited);
                    continue;
                }
                if (value instanceof Iterable<?> children) {
                int index = 0;
                for (Object child : children) {
                 if (child instanceof Entity related) {
                     checkGraphMutations(context, related, childLocation.element(index), visited);
                 }
                 index++;
                }
                }
            }
        }
    }

    /**
     * Merge related entities' EntityMutationLedgers into the main entity's EntityMutationLedger.
     * This ensures that when saving an Order, its OrderItems' changes are also saved.
     */
    private void assignMissingGraphIds(
            UserContext context, Entity entity, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity baseEntity) || !visited.add(entity)) {
            return;
        }
        if (baseEntity.isNew() && baseEntity.isMarkedAsDelete()) return;

        if (entity.getId() == null && idGenerationService != null) {
            Long newId = idGenerationService.generateId(context, entity);
            baseEntity.__internalSet("id", newId);
            baseEntity.getEntityMutationLedger().markAsNew(new EntityKey(entity.typeName(), newId));
        }

        visitRelatedEntities(
                entity, related -> assignMissingGraphIds(context, related, visited));
    }

    private void mergeRelatedEntityMutationLedgers(
            Entity entity, EntityMutationLedger targetRoot, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity) || !visited.add(entity)) {
            return;
        }

        visitRelatedEntities(entity, related -> {
            if (visited.contains(related)) return;
            BaseEntity relatedBase = (BaseEntity) related;
            EntityMutationLedger relatedRoot = relatedBase.getEntityMutationLedger();
            EntityKey relatedKey = new EntityKey(related.typeName(), related.getId());
            if (relatedBase.get$status() != EntityStatus.REFER
                    && targetRoot.mergeEntityFrom(relatedRoot, relatedKey)) {
                relatedBase.setEntityMutationLedger(targetRoot);
            }
            mergeRelatedEntityMutationLedgers(related, targetRoot, visited);
        });
    }

    private void recordGraphChanges(
            Entity entity, EntityMutationLedger targetRoot, Set<Entity> visited) {
        if (!(entity instanceof BaseEntity baseEntity) || !visited.add(entity)) {
            return;
        }
        if (baseEntity.isNew() && baseEntity.isMarkedAsDelete()) return;
        // A relation reference may share the materialized entity's ledger after
        // graph composition. It has no authoritative field snapshot of its own;
        // replaying shared dirty names through the reference would overwrite
        // real values with its local null placeholders.
        if (baseEntity.getId() != null
                && baseEntity.get$status() != io.teaql.core.EntityStatus.REFER) {
            EntityKey key = new EntityKey(baseEntity.typeName(), baseEntity.getId());
            if (baseEntity.recoverItem()) targetRoot.markAsRecover(key);
            for (String property : baseEntity.getUpdatedProperties()) {
                targetRoot.set(key, property, baseEntity.__internalGet(property));
            }
            if (!targetRoot.isMarkedAsDelete(key)) baseEntity.__internalDynamicMutations().values().forEach(mutation -> targetRoot.setDynamic(key, mutation));
        }
        visitRelatedEntities(
                entity, related -> recordGraphChanges(related, targetRoot, visited));
    }

    private void visitRelatedEntities(
            Entity entity, java.util.function.Consumer<Entity> visitor) {

        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(entity.typeName());
        if (descriptor == null) return;

        for (EntityDescriptor current = descriptor; current != null; current = current.getParent()) {
            for (PropertyDescriptor prop : current.getProperties()) {
                if (!(prop instanceof io.teaql.core.meta.Relation)) continue;
                Object value = entity.getProperty(prop.getName());
                if (value instanceof Entity relEntity) {
                    visitor.accept(relEntity);
                    continue;
                }
                if (value instanceof Collection<?> collection) {
                    for (Object item : collection) {
                        if (item instanceof Entity relEntity) {
                            visitor.accept(relEntity);
                        }
                    }
                    continue;
                }
                if (value instanceof Iterable<?> iterable) {
                for (Object item : iterable) {
                 if (item instanceof Entity relEntity) {
                     visitor.accept(relEntity);
                 }
                }
                }
            }
        }
    }




    private void collectRealEntities(
            Entity entity,
            Map<EntityKey, BaseEntity> realEntities,
            Set<Entity> visited) {
        if (!(entity instanceof BaseEntity baseEntity) || !visited.add(entity)) return;
        if (baseEntity.getId() != null) {
            realEntities.merge(
                    new EntityKey(baseEntity.typeName(), baseEntity.getId()),
                    baseEntity,
                    TeaQLRuntime::preferMaterializedEntity);
        }
        visitRelatedEntities(
                entity,
                related -> collectRealEntities(related, realEntities, visited));
    }

    /**
     * A hydrated graph can contain both a materialized entity and lightweight
     * relation references with the same logical key. Persistence must keep the
     * materialized instance: a later reference must not erase its loaded
     * version, fields, or mutation state merely because graph traversal reaches
     * the reference last.
     */
    private static BaseEntity preferMaterializedEntity(
            BaseEntity existing, BaseEntity candidate) {
        if (existing.get$status() == io.teaql.core.EntityStatus.REFER
                && candidate.get$status() != io.teaql.core.EntityStatus.REFER) {
            return candidate;
        }
        if (candidate.get$status() == io.teaql.core.EntityStatus.REFER
                && existing.get$status() != io.teaql.core.EntityStatus.REFER) {
            return existing;
        }
        if (existing.getVersion() == null && candidate.getVersion() != null) {
            return candidate;
        }
        return existing;
    }

    private MutationPlan buildMutationPlan(
            Entity rootEntity,
            EntityMutationLedger ledger,
            Map<EntityKey, BaseEntity> realEntities, MutationIntent intent, String executionId) {
        EntityChangeSet changeSet = ledger.currentChangeSet();
        Set<EntityKey> deleted = ledger.deletedKeys();
        Set<EntityKey> created = ledger.newKeys();
        Set<EntityKey> keys = new TreeSet<>();
        keys.addAll(changeSet.changes().keySet());
        keys.addAll(changeSet.dynamicChanges().keySet());
        keys.addAll(deleted);
        keys.addAll(ledger.recoveredKeys());

        List<MutationOperation> operations = new ArrayList<>();
        for (EntityKey key : keys) {
            // A never-inserted cancelled child is neither CREATE nor persisted DELETE.
            if (created.contains(key) && deleted.contains(key)) continue;
            BaseEntity target = realEntities.get(key);
            MutationOperationKind kind;
            Map<String, Object> changes;
            kind = mutationKind(key, deleted, created, ledger);
            changes = kind == MutationOperationKind.DELETE ? Map.of() : changesWithDynamic(changeSet, key);
            Long originalVersion = ledger.getOriginalVersion(key);
            if (originalVersion == null && target != null) originalVersion = target.getVersion();
            operations.add(new MutationOperation(kind, key, originalVersion, changes));
        }
        return new MutationPlan(
                executionId,
                rootEntity.typeName() + ".saveGraph",
                rootEntity.typeName(),
                intent.auditReason(),
                operations);
    }

    private static MutationOperationKind mutationKind(EntityKey key, Set<EntityKey> deleted,
                                                       Set<EntityKey> created, EntityMutationLedger ledger) {
        if (deleted.contains(key)) return MutationOperationKind.DELETE;
        if (created.contains(key) || key.id() == null) return MutationOperationKind.CREATE;
        if (ledger.recoveredKeys().contains(key)) return MutationOperationKind.RECOVER;
        return MutationOperationKind.UPDATE;
    }

    private MutationGovernanceSnapshot reviewMutationPlan(
            UserContext context, MutationPlan plan) {
        CanonicalMutationFields.validatePlan(context, metadata, plan);
        io.teaql.runtime.mutation.MutationVersionAdmission.validatePlan(plan);
        List<CheckResult> numericViolations = null;
        for (var operation : plan.operations()) {
            var violations = io.teaql.core.checker.internal.FiniteScalarAdmission.collect(
                    operation.entity().entity(), operation.changedValues());
            if (!violations.isEmpty()) {
                if (numericViolations == null) numericViolations = new ArrayList<>();
                numericViolations.addAll(violations);
            }
        }
        if (numericViolations != null) {
            context.translateCheckResults(numericViolations);
            throw new CheckException(numericViolations);
        }
        Optional<MutationPolicy> resolved = mutationPolicyRegistry.resolve(plan.requestKey());
        MutationPolicySource source;
        MutationPolicyIdentity identity = null;
        MutationPolicyApprovalStatus approvalStatus;
        List<String> warnings = new ArrayList<>();

        var policyReview = reviewPolicy(resolved, context, plan, warnings);
        source = policyReview.source();
        identity = policyReview.identity();
        approvalStatus = policyReview.approvalStatus();

        List<MutationOperationSummary> operationSummaries = plan.operations().stream()
                .map(operation -> new MutationOperationSummary(
                        operation.kind(),
                        operation.entity(),
                        new ArrayList<>(operation.changedValues().keySet())))
                .toList();
        MutationGovernanceSnapshot snapshot = new MutationGovernanceSnapshot(
                plan.executionId(), plan.requestKey(), source, identity, approvalStatus,
                warnings, operationSummaries);
        for (String warning : warnings) {
            emitMutationGovernanceWarning(context, snapshot, warning);
        }
        return snapshot;
    }

    private record PolicyReview(MutationPolicySource source, MutationPolicyIdentity identity,
                                MutationPolicyApprovalStatus approvalStatus) {}

    private PolicyReview reviewPolicy(Optional<MutationPolicy> resolved, UserContext context,
                                      MutationPlan plan, List<String> warnings) {
        MutationPolicySource source;
        MutationPolicyIdentity identity = null;
        MutationPolicyApprovalStatus approvalStatus;
        if (resolved.isEmpty()) {
            source = MutationPolicySource.GENERATED_DEFAULT;
            approvalStatus = MutationPolicyApprovalStatus.NOT_APPLICABLE;
            warnings.add("MUTATION-POLICY-001");
            return new PolicyReview(source, identity, approvalStatus);
        }
        source = MutationPolicySource.CUSTOMER;
        MutationPolicy policy = resolved.get();
        identity = Objects.requireNonNull(policy.identity(), "MutationPolicy.identity()");
        MutationDecision decision = Objects.requireNonNull(
                policy.review(context, plan), "MutationPolicy.review()");
        if (!decision.allowed()) {
            throw RuntimeLoggingTelemetry.policyRejection(
                    "[MUTATION POLICY DENIED] " + decision.code() + ": "
                            + (decision.message() == null ? "mutation rejected" : decision.message()));
        }
        boolean approved = mutationPolicyApprovalProvider.findApproval(identity)
                .map(MutationPolicyApproval::policy)
                .filter(identity::equals)
                .isPresent();
        approvalStatus = approved
                ? MutationPolicyApprovalStatus.APPROVED
                : MutationPolicyApprovalStatus.MISSING;
        if (!approved) warnings.add("MUTATION-POLICY-002");
        return new PolicyReview(source, identity, approvalStatus);
    }

    private void emitMutationGovernanceWarning(
            UserContext context,
            MutationGovernanceSnapshot snapshot,
            String warningCode) {
        if (logSink == null) return;
        String identity = snapshot.policy() == null
                ? "none"
                : snapshot.policy().id() + ":" + snapshot.policy().version()
                        + ":" + snapshot.policy().fingerprint();
        boolean first = emittedMutationGovernanceWarnings.add(
                snapshot.requestKey() + "|" + identity + "|" + warningCode);
        try {
            logSink.writeMutationGovernanceEvent(
                    context, new MutationGovernanceEvent(snapshot, warningCode, first));
        } catch (RuntimeException | Error ignored) {
            // Governance-warning delivery is fail-open. The retained audit
            // event still contains the complete snapshot.
        }
    }

    private List<PendingMutation> executeLedgerPlan(
            UserContext context,
            ReviewedMutationSnapshot reviewed,
            MutationExecutor mutationExecutor,
            Map<EntityKey, BaseEntity> realEntities,
            MutationGovernanceSnapshot governance,
            MutationIntent intent, Map<EntityKey, MutationTraceScope> traceScopes, MutationTraceScope graphScope) {
        List<PendingMutation> completed = new ArrayList<>();
        MutationPlan prepared = reviewed.preparedPlan();
        EntityChangeSet changeSet = preparedChanges(prepared);
        Set<EntityKey> deletedKeys = new HashSet<>(), newKeys = new HashSet<>(), recoveredKeys = new HashSet<>();
        Map<EntityKey, Long> versions = new HashMap<>();
        for (MutationOperation operation : prepared.operations()) {
            versions.put(operation.entity(), operation.originalVersion());
            switch (operation.kind()) {
                case DELETE -> deletedKeys.add(operation.entity());
                case CREATE -> newKeys.add(operation.entity());
                case RECOVER -> recoveredKeys.add(operation.entity());
                default -> { }
            }
        }
        var graphRedactions = new SqlIntentRedactions();
        realEntities.values().forEach(value -> graphRedactions.captureEntity(
                value, metadata.resolveEntityDescriptor(value.typeName())));
        realEntities.values().forEach(entity -> {
            var descriptor = metadata.resolveEntityDescriptor(entity.typeName());
            if (entity.getDynamicFieldValues() != null) entity.getDynamicFieldValues().toMap().forEach((field, value) ->
                    graphRedactions.capture(List.of(SqlFieldLogPolicy.resolve(descriptor, "#" + field)), new Object[]{value.value()}));
            entity.__internalDynamicOriginalValues().forEach((field, value) -> graphRedactions.capture(
                    List.of(SqlFieldLogPolicy.resolve(descriptor, "#" + field)), new Object[]{value.value()}));
        });
        changeSet.changes().forEach((key, values) -> {
            var descriptor = metadata.resolveEntityDescriptor(key.entity());
            values.forEach((field, value) -> graphRedactions.capture(
                    List.of(SqlFieldLogPolicy.resolve(descriptor, field)), new Object[]{value}));
        });
        // Extension intents are not reflected in the predefined-field descriptor.
        // Capture their actual operands, not the mutation's deliberately safe toString.
        changeSet.dynamicChanges().forEach((key, values) -> {
            var descriptor = metadata.resolveEntityDescriptor(key.entity());
            values.forEach((field, mutation) -> graphRedactions.capture(
                    List.of(SqlFieldLogPolicy.resolve(descriptor, "#" + field)), new Object[]{mutation.value()}));
        });

        // 1. Execute Deletes
        List<EntityKey> sortedDeletedKeys = new ArrayList<>(deletedKeys);
        Collections.sort(sortedDeletedKeys);
        Map<String, List<EntityKey>> deleteBatches = new TreeMap<>();
        for (EntityKey key : sortedDeletedKeys) {
            deleteBatches.computeIfAbsent(key.entity(), ignored -> new ArrayList<>()).add(key);
        }
        for (var batch : deleteBatches.entrySet()) {
            List<EntityPersistenceMutation> requests = new ArrayList<>();
            List<BaseEntity> targets = new ArrayList<>();
            List<Long> predecessorVersions = new ArrayList<>();
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(batch.getKey());
            if (descriptor == null) throw new TeaQLRuntimeException("No entity descriptor for: " + batch.getKey());
            for (EntityKey key : batch.getValue()) {
                BaseEntity target = realEntities.get(key);
                BaseEntity deleteEntity = mutationEntity(descriptor, target);
                deleteEntity.__internalSet("id", key.id());
                Long originalVersion = versions.get(key);
                if (originalVersion != null) deleteEntity.__internalSet("version", originalVersion);
                deleteEntity.set$status(io.teaql.core.EntityStatus.PERSISTED);
                deleteEntity.markForDeletion();
                deleteEntity.setComment(intent.comment());

                EntityPersistenceMutation mutationRequest = new EntityPersistenceMutation(
                    deleteEntity, EntityPersistenceMutation.Action.DELETE, intent, mutationTrace(reviewed, key, traceScopes, graphScope), target, graphRedactions);
                requests.add(mutationRequest);
                targets.add(target == null ? deleteEntity : target);
                predecessorVersions.add(originalVersion);
            }
            List<MutationResult> results = mutateBatchWithTelemetry(
                    context, mutationExecutor, intent, requests, batch.getKey(), "delete");
            for (int index = 0; index < requests.size(); index++) {
                completed.add(new PendingMutation(descriptor, targets.get(index), results.get(index),
                        predecessorVersions.get(index),
                        MutationAuditKind.DELETED, Collections.emptyMap(), governance, intent, requests.get(index).getTraceChain(), graphRedactions));
            }
        }

        // 2. Group changes
        Map<String, List<EntityKey>> insertBatches = new TreeMap<>();
        Map<String, List<EntityKey>> updateBatches = new TreeMap<>();

        Set<EntityKey> changedKeys = new TreeSet<>(changeSet.changes().keySet());
        changedKeys.addAll(changeSet.dynamicChanges().keySet());
        changedKeys.addAll(recoveredKeys);
        for (EntityKey key : changedKeys) {
            if (deletedKeys.contains(key)) continue;

            boolean isNew = newKeys.contains(key) || key.id() == null;
            if (isNew) {
                insertBatches.computeIfAbsent(key.entity(), k -> new ArrayList<>()).add(key);
                continue;
            }
            updateBatches.computeIfAbsent(key.entity(), k -> new ArrayList<>()).add(key);
        }

        // 3. Execute Inserts
        for (Map.Entry<String, List<EntityKey>> entry : insertBatches.entrySet()) {
            String entityName = entry.getKey();
            List<EntityKey> keys = entry.getValue();
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(entityName);
            if (descriptor == null) {
                throw new TeaQLRuntimeException("No entity descriptor for: " + entityName);
            }
            List<EntityPersistenceMutation> requests = new ArrayList<>();
            List<BaseEntity> targets = new ArrayList<>();
            List<Map<String, Object>> snapshots = new ArrayList<>();
            Collections.sort(keys);
            for (EntityKey key : keys) {
                Map<String, Object> changes = changeSet.changes().getOrDefault(key, Map.of());
                BaseEntity target = realEntities.get(key);
                BaseEntity entity = mutationEntity(descriptor, target);
                entity.__internalSet("id", key.id());
                Long version = versions.get(key);
                if (version != null) {
                    entity.__internalSet("version", version);
                }
                for (Map.Entry<String, Object> change : changes.entrySet()) {
                    entity.__internalApplyRecordedMutation(change.getKey(), change.getValue());
                }
                entity.setComment(intent.comment());

                EntityPersistenceMutation mutationRequest = new EntityPersistenceMutation(
                    entity, EntityPersistenceMutation.Action.SAVE, intent, mutationTrace(reviewed, key, traceScopes, graphScope), target, graphRedactions);
                requests.add(mutationRequest);
                targets.add(target == null ? entity : target);
                snapshots.add(snapshotChanges(changesWithDynamic(changeSet, key)));
            }
            List<MutationResult> results = mutateBatchWithTelemetry(
                    context, mutationExecutor, intent, requests, entityName, "save");
            for (int index = 0; index < requests.size(); index++) {
                completed.add(new PendingMutation(
                        descriptor, targets.get(index), results.get(index), null,
                        MutationAuditKind.CREATED, snapshots.get(index), governance, intent, requests.get(index).getTraceChain(), graphRedactions));
            }
        }

        // 4. Execute Updates and Recoveries
        for (Map.Entry<String, List<EntityKey>> entry : updateBatches.entrySet()) {
            String entityName = entry.getKey();
            List<EntityKey> keys = entry.getValue();
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(entityName);
            if (descriptor == null) {
                throw new TeaQLRuntimeException("No entity descriptor for: " + entityName);
            }
            // Separate recover from update: they use different version transitions.
            Collections.sort(keys);
            for (boolean recovering : List.of(false, true)) {
                List<EntityPersistenceMutation> requests = new ArrayList<>();
                List<BaseEntity> targets = new ArrayList<>();
                List<Long> predecessorVersions = new ArrayList<>();
                List<Map<String, Object>> snapshots = new ArrayList<>();
                for (EntityKey key : keys) {
                    if (recoveredKeys.contains(key) != recovering) continue;
                    BaseEntity target = realEntities.get(key);
                    Map<String, Object> changes = changeSet.changes().getOrDefault(key, Map.of());
                    BaseEntity entity = mutationEntity(descriptor, target);
                    entity.__internalSet("id", key.id());
                    Long version = versions.get(key);
                    if (version != null) {
                        entity.__internalSet("version", version);
                    }
                    for (Map.Entry<String, Object> change : changes.entrySet()) {
                        entity.__internalApplyRecordedMutation(change.getKey(), change.getValue());
                    }
                    if (changeSet.dynamicChanges().containsKey(key)) entity.__internalRequireVersionUpdate();
                    entity.set$status(recovering ? io.teaql.core.EntityStatus.UPDATED_RECOVER : io.teaql.core.EntityStatus.UPDATED);
                    entity.setComment(intent.comment());

                    EntityPersistenceMutation mutationRequest = new EntityPersistenceMutation(
                        entity, EntityPersistenceMutation.Action.SAVE, intent, mutationTrace(reviewed, key, traceScopes, graphScope), target, graphRedactions);
                    requests.add(mutationRequest);
                    targets.add(target == null ? entity : target);
                    predecessorVersions.add(version);
                    snapshots.add(snapshotChanges(changesWithDynamic(changeSet, key)));
                }
                MutationAuditKind auditKind = recovering ? MutationAuditKind.RECOVERED : MutationAuditKind.UPDATED;
                List<MutationResult> results = mutateBatchWithTelemetry(
                        context, mutationExecutor, intent, requests, entityName, auditKind.name().toLowerCase(Locale.ROOT));
                for (int index = 0; index < requests.size(); index++) {
                    completed.add(new PendingMutation(descriptor, targets.get(index), results.get(index),
                            predecessorVersions.get(index),
                            auditKind, snapshots.get(index), governance, intent, requests.get(index).getTraceChain(), graphRedactions));
                }
            }
        }
        return completed;
    }

    /** Provider operands are rebuilt only from the detached, reviewed plan. */
    private EntityChangeSet preparedChanges(MutationPlan prepared) {
        var changes = new EntityChangeSet();
        for (var operation : prepared.operations()) {
            if (operation.kind() == MutationOperationKind.DELETE) continue;
            operation.changedValues().forEach((field, value) -> {
                if (value instanceof io.teaql.data.dynamic.DynamicFieldMutation mutation
                        && field.equals("#" + mutation.code())) {
                    changes.setDynamic(operation.entity(), mutation);
                    return;
                }
                changes.set(operation.entity(), field, value);
            });
        }
        return changes;
    }

    private static final class GraphCompletion {
        final Runnable fenceReconciliationFailure;
        final List<java.util.function.IntSupplier> audits = new ArrayList<>();
        boolean synchronizedTransaction;
        Runnable reconcile = () -> {};

        GraphCompletion(Runnable fenceReconciliationFailure) {
            this.fenceReconciliationFailure = fenceReconciliationFailure;
        }

        void deliver() {
            Throwable failure = null;
            try {
                reconcile.run();
            } catch (RuntimeException error) {
                fenceReconciliationFailure.run();
                failure = new CommittedStateReconciliationException();
            }
            int failedDeliveries = 0;
            for (var audit : audits) {
                try { failedDeliveries += audit.getAsInt(); }
                catch (RuntimeException | Error error) {
                    failure = combineFailures(failure, error);
                }
            }
            if (failedDeliveries != 0) {
                var auditFailure = new AuditDeliveryAfterCommitException(failedDeliveries);
                failure = combineFailures(failure, auditFailure);
            }
            if (failure instanceof Error error) throw error;
            if (failure instanceof RuntimeException error) throw error;
        }

        private static Throwable combineFailures(Throwable failure, Throwable next) {
            if (failure == null) return next;
            if (failure != next) failure.addSuppressed(next);
            return failure;
        }
    }

    private Runnable captureGraphRollback(Collection<BaseEntity> entities) {
        List<BaseEntity> targets = List.copyOf(entities);
        List<Runnable> restore = new ArrayList<>();
        Set<EntityMutationLedger> ledgers = Collections.newSetFromMap(new IdentityHashMap<>());
        Map<EntityKey, BaseEntity> byKey = new HashMap<>();
        for (BaseEntity target : targets) {
            byKey.put(new EntityKey(target.typeName(), target.getId()), target);
            Map<String, Object> values = new LinkedHashMap<>();
            for (var descriptor = metadata.resolveEntityDescriptor(target.typeName()); descriptor != null; descriptor = descriptor.getParent()) {
                for (var property : descriptor.getProperties()) {
                    if (target.isPropertyLoaded(property.getName())
                            || io.teaql.core.FieldLayout.forType(target.getClass()).findIndex(property.getName()) != null) {
                        Object value = target.getProperty(property.getName());
                        if (!(value instanceof Iterable<?>)) values.put(property.getName(), value);
                    }
                }
            }
            Runnable state = target.__internalCaptureMutationRollback();
            restore.add(() -> { values.forEach(target::__internalSet); state.run(); });
            var ledger = target.getEntityMutationLedger();
            if (ledgers.add(ledger)) restore.add(ledger.__internalCaptureRollback());
        }
        return () -> {
            // Completion callbacks unwind newest-to-oldest. Capture later
            // saved/unsaved intent before restoring an older snapshot, or the
            // first save would silently erase every subsequent field edit.
            Map<BaseEntity, Map<String, Object>> nativeInput = new IdentityHashMap<>();
            Map<BaseEntity, Map<String, io.teaql.data.dynamic.DynamicFieldMutation>> dynamicInput = new IdentityHashMap<>();
            for (BaseEntity target : targets) {
                Map<String, Object> fields = new LinkedHashMap<>();
                for (String field : target.getUpdatedProperties()) {
                    var change = target.__internalPropertyChange(field);
                    if (change != null) fields.put(field, change.getNewValue());
                }
                nativeInput.put(target, fields);
                dynamicInput.put(target, new LinkedHashMap<>(target.__internalDynamicMutations()));
            }
            List<Runnable> rawInput = new ArrayList<>();
            for (var ledger : ledgers) {
                var changes = ledger.currentChangeSet();
                changes.changes().forEach((key, fields) -> fields.forEach((name, value) -> {
                    var target = byKey.get(key);
                    if (target == null || !nativeInput.get(target).containsKey(name)) {
                        // Raw keys are not generated updaters. Retain them as
                        // raw input for the next normal admission, including
                        // unknown keys and explicit NULL, without normalization.
                        rawInput.add(() -> (target == null ? ledger : target.getEntityMutationLedger()).set(key, name, value));
                    }
                }));
                changes.dynamicChanges().forEach((key, fields) -> fields.forEach((name, value) -> {
                    var target = byKey.get(key);
                    if (target == null || !dynamicInput.get(target).containsKey(name)) {
                        rawInput.add(() -> (target == null ? ledger : target.getEntityMutationLedger()).setDynamic(key, value));
                    }
                }));
            }
            restore.forEach(Runnable::run);
            for (BaseEntity target : targets) {
                nativeInput.get(target).forEach(target::__internalReplayRetryNative);
                dynamicInput.get(target).values().forEach(target::__internalReplayRetryDynamic);
            }
            rawInput.forEach(Runnable::run);
        };
    }

    private void completeGraphPlan(List<PendingMutation> completed,
            Map<EntityKey, io.teaql.data.dynamic.DynamicFieldValues> readbacks,
            Map<EntityKey, BaseEntity> entities, EntityMutationLedger ledger) {
        readbacks.forEach((key, values) -> {
            BaseEntity target = entities.get(key);
            target.__internalHydrateDynamicFields(values, target.__internalLoadState().withDynamicSelection(values.selectedCodes()));
        });
        for (PendingMutation mutation : completed) {
            applyPersistedEntity(mutation.descriptor(), mutation.target(), mutation.result());
            mutation.target().__internalClearDynamicMutations();
        }
        ledger.clearCurrentChangeSet();
    }

    private void prepareCommittedAudits(UserContext context, List<PendingMutation> completed,
            GraphCompletion completion) {
        for (PendingMutation mutation : completed) {
            completion.audits.add(prepareAuditEvent(
                    context, mutation.target(), mutation.auditKind(), mutation.changedValues(),
                    mutation.governance(), mutation.intent(), mutation.traceChain(), mutation.redactions(),
                    mutation.result().persistedEntity().getVersion()));
        }
    }

    private Map<String, Object> snapshotChanges(Map<String, Object> changes) {
        return Collections.unmodifiableMap(new LinkedHashMap<>(changes));
    }

    private Map<String, Object> changesWithDynamic(EntityChangeSet changes, EntityKey key) {
        Map<String, Object> fields = new LinkedHashMap<>(changes.changes().getOrDefault(key, Map.of()));
        changes.dynamicChanges().getOrDefault(key, Map.of()).forEach((code, mutation) -> fields.put("#" + code, mutation));
        return fields;
    }

    private BaseEntity mutationEntity(EntityDescriptor descriptor, BaseEntity target) {
        try {
            return (BaseEntity) descriptor.createEntity();
        } catch (IllegalStateException missingSupplier) {
            if (target != null) return target;
            throw missingSupplier;
        }
    }

    private record PendingMutation(
            EntityDescriptor descriptor,
            BaseEntity target,
            MutationResult result,
            Long baseVersion,
            MutationAuditKind auditKind,
            Map<String, Object> changedValues,
            MutationGovernanceSnapshot governance, MutationIntent intent, List<TraceNode> traceChain,
            SqlIntentRedactions redactions) {}

    private Map<EntityKey, Map<String, Object>> captureCommittedPreimages(
            UserContext context, MutationExecutor mutationExecutor, MutationPlan plan) {
        if (!(mutationExecutor instanceof QueryExecutor queryExecutor)) {
            throw new TeaQLRuntimeException(
                    "Committed update capture requires query access on the same transaction executor");
        }
        Map<EntityKey, Map<String, Object>> preimages = new TreeMap<>();
        for (MutationOperation operation : plan.operations()) {
            if (operation.kind() != MutationOperationKind.UPDATE
                    && operation.kind() != MutationOperationKind.RECOVER) continue;
            EntityKey key = operation.entity();
            EntityDescriptor descriptor = metadata.resolveEntityDescriptor(key.entity());
            if (descriptor == null || descriptor.getTargetType() == null) {
                throw new TeaQLRuntimeException("Committed preimage has no entity metadata: " + key.entity());
            }
            BaseRequest.TempRequest request = new BaseRequest.TempRequest(
                    descriptor.getTargetType(), descriptor.getType(), descriptor::createEntity);
            request.bindMetadata(metadata);
            for (EntityDescriptor current = descriptor; current != null; current = current.getParent()) {
                for (PropertyDescriptor property : current.getOwnProperties()) {
                    request.selectProperty(property.getName());
                }
            }
            request.appendSearchCriteria(request.createBasicSearchCriteria(
                    BaseEntity.ID_PROPERTY, io.teaql.core.criteria.Operator.EQUAL, key.id()));
            // Recovery reads a negative-version tombstone. Explicit version
            // intent suppresses the normal visible-row default in SQL providers.
            request.appendSearchCriteria(request.createBasicSearchCriteria(
                    BaseEntity.VERSION_PROPERTY, io.teaql.core.criteria.Operator.IS_NOT_NULL));
            request.top(2);
            QueryIntent intent = QueryIntent.of(
                    "capture committed mutation preimage", "compare authoritative pre/post write fields");
            QueryResult result = queryExecutor.query(context, new DefaultQueryRequest(request, intent));
            if (!(result instanceof DefaultQueryResult rows) || rows.getResult().size() != 1
                    || !(rows.getResult().get(0) instanceof BaseEntity persisted)) {
                throw new TeaQLRuntimeException("Committed mutation preimage must contain one row: " + key.entity());
            }
            Map<String, Object> fields = new LinkedHashMap<>();
            for (EntityDescriptor current = descriptor; current != null; current = current.getParent()) {
                for (PropertyDescriptor property : current.getOwnProperties()) {
                    String name = property.getName();
                    if (property.isId() || property.isVersion() || fields.containsKey(name)) continue;
                    if (!persisted.isPropertyLoaded(name)) {
                        throw new TeaQLRuntimeException("Committed preimage omitted modeled field " + name);
                    }
                    fields.put(name, committedFieldValue(property, persisted.getProperty(name)));
                }
            }
            preimages.put(key, fields);
        }
        return preimages;
    }

    private List<CommittedMutationFact> freezeCommittedFacts(
            List<PendingMutation> completed, Map<EntityKey, Map<String, Object>> preimages) {
        List<CommittedMutationFact> facts = new ArrayList<>(completed.size());
        for (PendingMutation pending : completed) {
            if (pending.result() == null || !(pending.result().persistedEntity() instanceof BaseEntity persisted)
                    || persisted.getId() == null || persisted.getVersion() == null) {
                throw new TeaQLRuntimeException("Committed mutation has no authoritative provider readback");
            }
            boolean created = pending.auditKind() == MutationAuditKind.CREATED;
            boolean deleted = pending.auditKind() == MutationAuditKind.DELETED;
            Long baseVersion = pending.baseVersion();
            if (!created && baseVersion == null) {
                throw new TeaQLRuntimeException("Committed mutation has no predecessor version");
            }
            Map<String, Object> fields = new LinkedHashMap<>();
            EntityKey key = new EntityKey(persisted.typeName(), persisted.getId());
            Map<String, Object> prior = created || deleted ? null : preimages.get(key);
            if (!created && !deleted && prior == null) {
                throw new TeaQLRuntimeException("Committed update has no transaction preimage: " + key.entity());
            }
            if (!deleted) {
                for (EntityDescriptor current = pending.descriptor(); current != null; current = current.getParent()) {
                    for (PropertyDescriptor property : current.getOwnProperties()) {
                        String name = property.getName();
                        if (property.isId() || property.isVersion() || fields.containsKey(name)) continue;
                        if (!persisted.isPropertyLoaded(name)) {
                            throw new TeaQLRuntimeException("Committed provider readback omitted modeled field " + name);
                        }
                        if (prior != null && !prior.containsKey(name)) {
                            throw new TeaQLRuntimeException("Committed update preimage omitted modeled field " + name);
                        }
                        Object committedValue = committedFieldValue(property, persisted.getProperty(name));
                        if (prior == null || !Objects.equals(prior.get(name), committedValue)) {
                            fields.put(name, committedValue);
                        }
                    }
                }
            }
            String operation = switch (pending.auditKind()) {
                case CREATED -> "create";
                case UPDATED -> "update";
                case DELETED -> "delete";
                case RECOVERED -> "recover";
            };
            facts.add(new CommittedMutationFact(persisted.typeName(), persisted.getId().toString(),
                    operation, baseVersion == null ? null : baseVersion.toString(),
                    persisted.getVersion().toString(), fields, pending.traceChain()));
        }
        return List.copyOf(facts);
    }

    private Object committedFieldValue(PropertyDescriptor property, Object value) {
        if (value == null) return null;
        if (property instanceof Relation relation) {
            if (relation.getReverseProperty() == null || relation.getReverseProperty().getOwner() == null) {
                throw new TeaQLRuntimeException("Committed relation has no target metadata: " + property.getName());
            }
            String type = relation.getReverseProperty().getOwner().getType();
            Long id = value instanceof Entity entity ? entity.getId()
                    : value instanceof Number number ? number.longValue() : null;
            if (id == null) throw new TeaQLRuntimeException("Committed relation has no scalar identity: " + property.getName());
            return Map.of("entity_type", type, "entity_id", id.toString());
        }
        if (value instanceof Long || value instanceof Integer || value instanceof Short
                || value instanceof Byte) return value.toString();
        if (value instanceof String || value instanceof Boolean) return value;
        if (value instanceof java.math.BigDecimal decimal) return decimal.toPlainString();
        if (value instanceof java.math.BigInteger integer) return integer.toString();
        if (value instanceof Double number) {
            if (!Double.isFinite(number)) throw new TeaQLRuntimeException("Non-finite committed numeric value");
            return number;
        }
        if (value instanceof Float number) {
            if (!Float.isFinite(number)) throw new TeaQLRuntimeException("Non-finite committed numeric value");
            return number;
        }
        if (value instanceof java.time.Instant instant) return committedInstantMillis(instant);
        if (value instanceof java.time.LocalDate date) return date.toString();
        if (value instanceof java.time.LocalDateTime) {
            throw new TeaQLRuntimeException("Zone-free LocalDateTime has no committed instant mapping");
        }
        if (value instanceof java.time.temporal.TemporalAccessor) {
            throw new TeaQLRuntimeException("Committed temporal field has unsupported type: " + property.getName());
        }
        if (value instanceof java.util.UUID || value instanceof Enum<?>) return value.toString();
        if (value instanceof java.util.Date date) {
            // JDBC date/time subclasses deliberately throw from toInstant().
            // Keep this model-level runtime independent of the java.sql module.
            try { return committedInstantMillis(date.toInstant()); }
            catch (UnsupportedOperationException unsupported) {
                String calendarDate = date.toString();
                if (calendarDate.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return calendarDate;
                throw new TeaQLRuntimeException("Committed temporal field has unsupported type: " + property.getName());
            }
        }
        if (value instanceof byte[] bytes) return Map.of("$binary_base64",
                java.util.Base64.getEncoder().encodeToString(bytes));
        throw new TeaQLRuntimeException("Committed field has unsupported type: " + property.getName());
    }

    private static String committedInstantMillis(java.time.Instant instant) {
        if (instant.getNano() % 1_000_000 != 0) {
            throw new TeaQLRuntimeException("Committed instant has finer than millisecond precision");
        }
        try { return Long.toString(instant.toEpochMilli()); }
        catch (ArithmeticException overflow) {
            throw new TeaQLRuntimeException("Committed instant exceeds epoch-millisecond range");
        }
    }

    private record PersistenceState(
            Long version, io.teaql.core.EntityStatus status, boolean versionLoaded) {}

    private void restoreGraphPersistenceState(
            Entity entity,
            EntityMutationLedger ledger,
            Map<BaseEntity, PersistenceState> states,
            Set<Entity> visited) {
        if (!(entity instanceof BaseEntity baseEntity) || !visited.add(entity)) return;
        EntityKey key = new EntityKey(baseEntity.typeName(), baseEntity.getId());
        PersistenceState state = states.get(baseEntity);
        restoreEntityState(ledger, key, baseEntity, state);
        visitRelatedEntities(entity, related ->
                restoreGraphPersistenceState(related, ledger, states, visited));
    }

    private void restoreEntityState(
            EntityMutationLedger ledger,
            EntityKey key,
            BaseEntity baseEntity,
            PersistenceState state) {
        if (ledger.isNew(key)) {
            baseEntity.__internalRestorePersistenceState(
                    null, io.teaql.core.EntityStatus.NEW, false);
            return;
        }
        if (state != null) {
        baseEntity.__internalRestorePersistenceState(
             state.version(), state.status(), state.versionLoaded());
        }
    }

    private void applyPersistedEntity(
            EntityDescriptor descriptor, BaseEntity target, MutationResult result) {
        if (result == null || result.persistedEntity() == null) {
            throw new TeaQLRuntimeException(
                    "Mutation did not return the authoritative persisted entity for "
                            + descriptor.getType());
        }
        BaseEntity persisted = (BaseEntity) result.persistedEntity();
        for (EntityDescriptor current = descriptor; current != null; current = current.getParent()) {
            for (PropertyDescriptor property : current.getProperties()) {
                if (!persisted.isPropertyLoaded(property.getName())) continue;
                Object value = persisted.getProperty(property.getName());
                if (property instanceof io.teaql.core.meta.Relation
                        && value instanceof BaseEntity reference
                        && reference.get$status() == io.teaql.core.EntityStatus.REFER
                        && target.getProperty(property.getName()) instanceof Entity materialized
                        && reference.getId() != null
                        && reference.typeName().equals(materialized.typeName())
                        && reference.getId().equals(materialized.getId())) {
                    // A provider's FK-only readback confirms identity; it must
                    // not replace the already materialized graph member with a
                    // stub and orphan that member's next pending mutation.
                    value = materialized;
                }
                target.__internalSet(property.getName(), value);
            }
        }
        target.set$status(((BaseEntity) persisted).get$status());
        target.clearUpdatedProperties();
    }

    private MutationResult mutateWithTelemetry(
            UserContext context,
            MutationExecutor executor,
            PersistenceMutation mutation,
            String entityType,
            String operation) {
        String provider = executor.getClass().getSimpleName();
        RuntimeTelemetry.Scope scope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("provider", provider + ".mutation", Map.of(
                        "teaql.provider.kind", provider,
                        "teaql.provider.operation", operation,
                        "teaql.entity.type", entityType)));
        try {
            MutationResult result = executor.mutate(context, mutation);
            scope.success();
            return result;
        } catch (RuntimeException | Error error) {
            scope.failure(error);
            throw error;
        }
    }

    private List<MutationResult> mutateBatchWithTelemetry(
            UserContext context, MutationExecutor executor, MutationIntent intent,
            List<EntityPersistenceMutation> requests, String entityType, String operation) {
        if (requests.size() < 2 || !(executor instanceof io.teaql.core.BatchMutationExecutor batchExecutor)) {
            List<MutationResult> results = new ArrayList<>();
            for (EntityPersistenceMutation request : requests) {
                results.add(mutateWithTelemetry(context, executor, request, entityType, operation));
            }
            return results;
        }
        var request = new io.teaql.core.MutationBatchRequest(intent, requests);
        String provider = executor.getClass().getSimpleName();
        RuntimeTelemetry.Scope scope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("provider", provider + ".mutation.batch", Map.of(
                        "teaql.provider.kind", provider,
                        "teaql.provider.operation", operation,
                        "teaql.entity.type", entityType,
                        "teaql.batch.size", requests.size())));
        try {
            List<MutationResult> results = batchExecutor.mutateBatch(context, request);
            if (results == null || results.size() != requests.size()) {
                throw new TeaQLRuntimeException("Batch mutation must return one ordered result per item");
            }
            for (int index = 0; index < results.size(); index++) {
                MutationResult result = results.get(index);
                if (result == null || result.persistedEntity() == null) {
                    throw new TeaQLRuntimeException("Batch mutation did not return an authoritative persisted entity");
                }
                Entity expected = requests.get(index).getEntity();
                Entity persisted = result.persistedEntity();
                if (!expected.typeName().equals(persisted.typeName())
                        || !Objects.equals(expected.getId(), persisted.getId())) {
                    throw new TeaQLRuntimeException("Batch mutation result identity does not match its ordered command");
                }
            }
            scope.success();
            return results;
        } catch (RuntimeException | Error error) {
            scope.failure(error);
            throw error;
        }
    }

    private java.util.function.IntSupplier prepareAuditEvent(
            UserContext context,
            Entity entity,
            MutationAuditKind kind,
            Map<String, Object> changedValues,
            MutationGovernanceSnapshot governance, MutationIntent intent, List<TraceNode> traceChain,
            SqlIntentRedactions redactions, Long committedVersion) {
        List<AuditFieldChange> changes = new ArrayList<>();
        if (changedValues != null) {
            for (Map.Entry<String, Object> entry : changedValues.entrySet()) {
                if (entry.getKey() == null || entry.getKey().startsWith("_")) continue;
                Object value = entry.getValue();
                Object previous = null;
                if (value instanceof io.teaql.data.dynamic.DynamicFieldMutation mutation) {
                    if (entity instanceof BaseEntity base) {
                        var original = base.__internalDynamicOriginalValues().get(mutation.code());
                        if (original != null && original.isLoaded()) previous = original.value();
                    }
                    var details = new LinkedHashMap<String, Object>();
                    details.put("operation", mutation.kind().name());
                    if (mutation.kind() == io.teaql.data.dynamic.DynamicFieldMutation.Kind.SET) details.put("value", mutation.value());
                    value = Collections.unmodifiableMap(details);
                }
                changes.add(new AuditFieldChange(entry.getKey(), previous, value));
            }
        }
        changes.sort(Comparator.comparing(AuditFieldChange::field));
        RawAuditEvent rawEvent = new RawAuditEvent(
                kind,
                entity.typeName(),
                entity.getId(),
                changes,
                traceChain,
                context.getAttribute(GeneratedSchemaBootstrap.AUDIT_ACTOR_ATTRIBUTE, String.class),
                context.getAttribute(GeneratedSchemaBootstrap.AUDIT_CATEGORY_ATTRIBUTE, String.class),
                intent.auditReason(),
                committedVersion,
                java.time.Instant.now(),
                governance);

        return () -> deliverAuditEvent(context, rawEvent, redactions);
    }

    private int deliverAuditEvent(UserContext context, RawAuditEvent rawEvent, SqlIntentRedactions redactions) {
        RuntimeTelemetry.Scope telemetryScope = RuntimeTelemetry.startSafely(operationTelemetry,
                new RuntimeTelemetry.Operation("audit", rawEvent.entityType() + ".audit", Map.of(
                        "teaql.entity.type", rawEvent.entityType(),
                        "teaql.mutation.kind", rawEvent.kind().name().toLowerCase(Locale.ROOT),
                        "teaql.audit.changed_field_count", rawEvent.changes().size())));
        try {
            int failures = 0;
            // The server-owned and application sinks are independent delivery
            // attempts. One failure must not suppress the other after commit.
            if (logSink != null) {
                try {
                    logSink.writeAuditEvent(context,
                            LogPrivacy.audit(rawEvent, LogPrivacy.plaintextEnabled(), redactions));
                } catch (RuntimeException failure) {
                    failures++;
                }
            }

            AppAuditEventSink appSink = context.capability(AppAuditEventSink.class);
            if (appSink != null) {
                try {
                    appSink.onAuditEvent(context, buildSafeAuditEvent(rawEvent, redactions));
                } catch (RuntimeException failure) {
                    failures++;
                }
            }
            if (failures == 0) {
                telemetryScope.success();
                return failures;
            }
            telemetryScope.failure(new AuditDeliveryAfterCommitException(failures));
            return failures;
        } catch (RuntimeException | Error error) {
            telemetryScope.failure(error);
            throw error;
        }
    }

    private SafeAuditEvent buildSafeAuditEvent(RawAuditEvent event, SqlIntentRedactions redactions) {
        EntityDescriptor descriptor = metadata.resolveEntityDescriptor(event.entityType());
        Set<String> maskFields = descriptor == null
                ? Collections.emptySet()
                : new HashSet<>(descriptor.getAuditMaskFields());
        Integer maxLength = descriptor == null ? null : descriptor.getAuditValueMaxLength();
        List<SafeAuditField> fields = new ArrayList<>();
        List<Object> sensitiveValues = new ArrayList<>();
        boolean allowPlaintext = LogPrivacy.plaintextEnabled();
        redactions.appendTo(sensitiveValues, allowPlaintext);
        for (AuditFieldChange change : event.changes()) {
            if ((!allowPlaintext && (maskFields.contains(change.field()) || change.field().startsWith("#"))) || LogPrivacy.credential(change.field())
                    || LogPrivacy.hasCredentials(change.oldValue()) || LogPrivacy.hasCredentials(change.newValue())) {
                sensitiveValues.add(change.oldValue());
                sensitiveValues.add(change.newValue());
            }
        }
        for (AuditFieldChange change : event.changes()) {
            Object value = change.newValue() != null ? change.newValue() : change.oldValue();
            String raw = value == null ? null : String.valueOf(value);
            boolean masked = raw != null && ((!allowPlaintext && (maskFields.contains(change.field()) || change.field().startsWith("#")))
                    || LogPrivacy.credential(change.field()) || LogPrivacy.hasCredentials(change.oldValue())
                    || LogPrivacy.hasCredentials(change.newValue()));
            boolean credential = LogPrivacy.credential(change.field())
                    || LogPrivacy.hasCredentials(change.oldValue()) || LogPrivacy.hasCredentials(change.newValue());
            String safe = masked ? (credential ? LogPrivacy.REDACTED : maskAuditValue(raw))
                    : LogPrivacy.scrub(raw, sensitiveValues);
            int rawLength = raw == null ? 0 : raw.length();
            boolean truncated = safe != null && maxLength != null && safe.length() > maxLength;
            if (truncated) safe = limitAuditValue(safe, maxLength);
            fields.add(new SafeAuditField(
                    change.field(), safe, masked, truncated,
                    raw == null ? null : rawLength,
                    safe == null ? null : safe.length()));
        }
        List<Object> intentValues = new ArrayList<>(sensitiveValues);
        if (event.entityId() != null) intentValues.add(event.entityId());
        return new SafeAuditEvent(
                event.kind(), event.entityType(), event.entityId(), fields,
                LogPrivacy.trace(event.traceChain(), intentValues), event.governance());
    }

    static String maskAuditValue(String value) {
        return io.teaql.core.utils.SensitiveValueProjection.maskAuditValue(value);
    }

    static String limitAuditValue(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) return value;
        if (maxLength <= 3) return "*".repeat(maxLength);
        int remaining = maxLength - 3;
        int head = remaining / 2;
        int tail = remaining - head;
        return value.substring(0, head) + "..." + value.substring(value.length() - tail);
    }

    public static class Builder {
        private EntityMetaFactory metadata;
        private DataServiceRegistry registry = new DefaultDataServiceRegistry();
        private QueryPolicy queryPolicy;
        private MutationPolicyRegistry mutationPolicyRegistry = MutationPolicyRegistry.empty();
        private MutationPolicyApprovalProvider mutationPolicyApprovalProvider =
                MutationPolicyApprovalProvider.none();
        private InternalIdGenerationService idGenerationService;
        private RuntimeLogSink logSink = new DefaultTextRuntimeLogSink();
        private boolean customLogSink;
        private RuntimeLogger logger;
        private RuntimeLogger.Options loggingOptions = new RuntimeLogger.Options();
        // Operation logging is default-on, while the default sink deliberately
        // excludes bind values and rendered Debug SQL.
        private boolean queryExecutionLoggingEnabled = true;
        private boolean mutationExecutionLoggingEnabled = true;
        private RuntimeTelemetry telemetry;
        private SchemaExecutor schemaExecutor;
        private BusinessIdService businessIdService;
        private BusinessIdSchemaContributor businessIdSchemaContributor;
        private BusinessIdKeyProvider businessIdKeyProvider;
        private boolean objectReferencesEnabled;
        private ObjectReferenceCodec objectReferenceCodec;
        private RoundTripReferenceProvider roundTripReferenceProvider;
        private BusinessClock businessClock = SystemBusinessClock.INSTANCE;
        private CommittedMutationRecorder committedMutationRecorder;

        public Builder metadata(EntityMetaFactory metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder registry(DataServiceRegistry registry) {
            this.registry = registry;
            return this;
        }

        public Builder dataService(String name, DataServiceExecutor executor) {
            if (!(this.registry instanceof DefaultDataServiceRegistry dsr)) {
                throw new IllegalStateException("Cannot register data service on custom registry");
            }
            dsr.register(name, executor);
            if (schemaExecutor == null && executor instanceof SchemaExecutor schema) {
                schemaExecutor = schema;
            }
            return this;
        }

        public Builder queryPolicy(QueryPolicy queryPolicy) {
            this.queryPolicy = queryPolicy;
            return this;
        }

        public Builder mutationPolicyRegistry(MutationPolicyRegistry mutationPolicyRegistry) {
            this.mutationPolicyRegistry = Objects.requireNonNull(mutationPolicyRegistry);
            return this;
        }

        public Builder mutationPolicyApprovalProvider(
                MutationPolicyApprovalProvider mutationPolicyApprovalProvider) {
            this.mutationPolicyApprovalProvider =
                    Objects.requireNonNull(mutationPolicyApprovalProvider);
            return this;
        }

        public Builder idGenerationService(InternalIdGenerationService idGenerationService) {
            this.idGenerationService = idGenerationService;
            return this;
        }

        /** Installs a Business ID service without an infrastructure schema contribution. */
        public Builder businessIdService(BusinessIdService businessIdService) {
            this.businessIdService = businessIdService;
            return this;
        }

        /** Installs the time source visible to domain behavior in each context. */
        public Builder businessClock(BusinessClock businessClock) {
            this.businessClock = java.util.Objects.requireNonNull(businessClock, "businessClock");
            return this;
        }

        /** Enables graph-atomic, pre-commit capture through a trusted provider recorder. */
        public Builder committedMutationRecorder(CommittedMutationRecorder recorder) {
            this.committedMutationRecorder = Objects.requireNonNull(recorder, "recorder");
            return this;
        }

        /**
         * Installs one provider-backed allocator for generated Fix execution and
         * the explicit {@code context.ensureSchema()} lifecycle.
         */
        public <A extends BusinessIdAllocator & BusinessIdSchemaContributor>
                Builder businessIdInfrastructure(A allocator) {
            java.util.Objects.requireNonNull(allocator, "allocator");
            this.businessIdService = new DefaultBusinessIdService(allocator);
            this.businessIdSchemaContributor = allocator;
            return this;
        }

        /** Installs application-owned versioned key material for the default profile. */
        public Builder businessIdKeyProvider(BusinessIdKeyProvider keyProvider) {
            this.businessIdKeyProvider =
                    java.util.Objects.requireNonNull(keyProvider, "keyProvider");
            return this;
        }

        /** Installs context-bound identity serialization without coupling it to a Web framework. */
        public Builder enableObjectReferences() {
            this.objectReferencesEnabled = true;
            return this;
        }

        public Builder objectReferenceCodec(ObjectReferenceCodec codec) {
            this.objectReferenceCodec = Objects.requireNonNull(codec, "codec");
            return this;
        }

        private ObjectReferenceCodec resolveObjectReferenceCodec() {
            if (objectReferenceCodec != null || !objectReferencesEnabled) {
                return objectReferenceCodec;
            }
            try {
                Iterator<ObjectReferenceCodecFactory> providers =
                        ServiceLoader.load(ObjectReferenceCodecFactory.class).iterator();
                if (!providers.hasNext()) {
                    throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
                }
                ObjectReferenceCodecFactory factory = providers.next();
                if (providers.hasNext()) {
                    throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
                }
                ObjectReferenceCodec codec = factory.create();
                if (codec != null) return codec;
            } catch (ServiceConfigurationError error) {
                throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
            }
            throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
        }

        public Builder roundTripReferenceProvider(RoundTripReferenceProvider provider) {
            this.roundTripReferenceProvider = java.util.Objects.requireNonNull(provider, "provider");
            return this;
        }

        public Builder logSink(RuntimeLogSink logSink) {
            this.logSink = logSink;
            this.customLogSink = true;
            return this;
        }

        public Builder runtimeLogger(RuntimeLogger logger) {
            this.logger = Objects.requireNonNull(logger, "logger");
            return this;
        }

        public Builder loggingOptions(RuntimeLogger.Options options) {
            this.loggingOptions = Objects.requireNonNull(options, "options");
            return this;
        }

        public Builder logName(String name) {
            this.loggingOptions = new RuntimeLogger.Options(Objects.requireNonNull(name, "name"),
                    loggingOptions.modelNames(), loggingOptions.environment(), loggingOptions.workingDirectory(), loggingOptions.logFormat());
            return this;
        }

        public Builder logFormat(String format) {
            this.loggingOptions = new RuntimeLogger.Options(loggingOptions.logName(), loggingOptions.modelNames(),
                    loggingOptions.environment(), loggingOptions.workingDirectory(), Objects.requireNonNull(format, "format"));
            return this;
        }

        public Builder knownModelNames(List<String> names) {
            this.loggingOptions = new RuntimeLogger.Options(loggingOptions.logName(), names,
                    loggingOptions.environment(), loggingOptions.workingDirectory(), loggingOptions.logFormat());
            return this;
        }

        /**
         * Controls construction and delivery of execution-log metadata.
         * Defaults to true. Disabling this does not disable audit events or
         * runtime telemetry, which have independent lifecycle and sampling.
         */
        public Builder executionLogging(boolean enabled) {
            this.queryExecutionLoggingEnabled = enabled;
            this.mutationExecutionLoggingEnabled = enabled;
            return this;
        }

        public Builder queryExecutionLogging(boolean enabled) {
            this.queryExecutionLoggingEnabled = enabled;
            return this;
        }

        public Builder mutationExecutionLogging(boolean enabled) {
            this.mutationExecutionLoggingEnabled = enabled;
            return this;
        }

        /**
         * Selects the built-in value-bearing, copy-paste SQL destination.
         * This does not change the independent Query and Mutation logging
         * controls. Ordinary RuntimeTelemetry and audit delivery are also
         * independent.
         */
        public Builder diagnosticSqlLogging(boolean enabled) {
            this.logSink = enabled
                    ? new SensitiveDiagnosticTextRuntimeLogSink()
                    : new DefaultTextRuntimeLogSink();
            this.customLogSink = enabled;
            return this;
        }

        public Builder telemetry(RuntimeTelemetry telemetry) {
            this.telemetry = telemetry;
            return this;
        }

        public TeaQLRuntime build() {
            if (metadata == null) {
                throw new IllegalStateException("EntityMetaFactory metadata is required");
            }
            return new TeaQLRuntime(this);
        }
    }
}

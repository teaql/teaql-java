package io.teaql.runtime;

import io.teaql.core.*;
import io.teaql.core.criteria.Operator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.Test;
import static org.junit.Assert.*;

/** Entity-shaped execution must prepare statistical predicates just like aggregation. */
public class StatisticalMembershipPreparationTest {
    private static class Request extends BaseRequest<TeaQLRuntimeTest.DummyEntity> {
        Request(String comment, String purpose) {
            super(TeaQLRuntimeTest.DummyEntity.class); internalComment(comment); internalPurpose(purpose);
            selectProperty("id"); selectProperty("version"); offset(0, 5);
        }
        @Override public String getTypeName() { return "Dummy"; }
    }
    private static final class TypedRequest extends Request {
        TypedRequest(String comment, String purpose) { super(comment, purpose); }
        @Override protected TypedRequest internalCopyTarget() { return new TypedRequest(null, null); }
    }
    private static class Provider implements QueryExecutor, StreamingQueryExecutor {
        final List<SearchRequest<?>> requests = new ArrayList<>();
        @Override public QueryResult query(UserContext context, QueryRequest request) {
            requests.add(((DefaultQueryRequest)request).getSearchRequest()); return new DefaultQueryResult(new SmartList<>());
        }
        @Override public <T extends Entity> Stream<T> queryForStream(UserContext context, QueryRequest request) {
            requests.add(((DefaultQueryRequest)request).getSearchRequest()); return Stream.empty();
        }
        @Override public String name() { return "dummy"; }
        @Override public DataServiceCapabilities capabilities() { return null; }
    }
    private void verify(boolean stream, boolean internal) {
        var provider = new Provider(); var reviewed = new ArrayList<SearchRequest<?>>();
        var runtime = TeaQLRuntime.builder().metadata(new TeaQLRuntimeTest.DummyMetaFactory()).dataService("dummy", provider)
                .queryPolicy(new QueryPolicy() {
                    @Override public void enforceSelect(UserContext context, SearchRequest<?> request) {
                        assertTrue("Policies keep the native typed builder", request instanceof Request); reviewed.add(request);
                    }
                }).build();
        var rootIntent = QueryIntent.of("load root", "render bounded list");
        var root = internal ? new Request(null, null) {
            @Override public QueryIntent inheritedQueryIntent() { return rootIntent; }
        } : new Request(rootIntent.comment(), rootIntent.purpose());
        var child = statisticalChild();
        root.appendSearchCriteria(SearchCriteria.or(new SubQuerySearchCriteria("id", child, "id"),
                root.createBasicSearchCriteria("name", Operator.EQUAL, "fallback")));
        var context = new DefaultUserContext(runtime);
        if (stream) try (var values = internal ? runtime.internalExecuteForStream(context, root)
                : runtime.executeForStream(context, root)) { assertEquals(0, values.count()); }
        else if (internal) runtime.internalExecuteForList(context, root); else runtime.executeForList(context, root);
        assertEquals(List.of(root, child), reviewed); assertEquals(1, provider.requests.size());
        var prepared = provider.requests.get(0); var booleanGroup = (FunctionApply)prepared.getSearchCriteria();
        assertEquals(2, booleanGroup.getExpressions().size());
        var membership = (SubQuerySearchCriteria)booleanGroup.first(); var subquery = membership.getDependsOn();
        assertNotNull(subquery.requestScope()); assertSame(prepared.requestScope(), subquery.requestScope().rootRequest());
        assertEquals("eligible totals", subquery.requestScope().comment());
        assertEquals("render bounded list", subquery.requestScope().purpose());
        assertEquals(QueryOperation.Kind.AGGREGATE, subquery.requestScope().parentRequest().operation().kind());
        assertNotNull(subquery.getHaving()); assertEquals(1, subquery.getSlice().getSize());
        assertNull("Reusable native builders must not acquire execution headers", child.requestScope());
        assertNotSame(child, subquery);
    }
    private static Request statisticalChild() {
        var child = new Request("eligible totals", null);
        child.getAggregations().getSimpleDimensions().add(new SimpleNamedExpression("id", new PropertyReference("id")));
        child.count("n"); child.having("n", Operator.GREATER_THAN, 0L); child.offset(0, 1); return child;
    }
    @Test public void publicListPreparesStatisticalMembership() { verify(false, false); }
    @Test public void publicStreamPreparesStatisticalMembership() { verify(true, false); }
    @Test public void internalListPreparesStatisticalMembership() { verify(false, true); }
    @Test public void internalStreamPreparesStatisticalMembership() { verify(true, true); }

    @Test public void statsFromPreparesTypedRollupsAndIndependentMembershipPerInvocation() {
        var provider = new Provider();
        var reviewed = new ArrayList<String>();
        var runtime = TeaQLRuntime.builder().metadata(new TeaQLRuntimeTest.DummyMetaFactory())
                .dataService("dummy", provider).queryPolicy(new QueryPolicy() {
                    @Override public void enforceSelect(UserContext context, SearchRequest<?> query) {
                        assertTrue(query instanceof TypedRequest);
                        assertEquals("show totals", query.purpose());
                        reviewed.add(query.comment());
                        if ("group by kind".equals(query.comment())) {
                            var kind = (TypedRequest) query;
                            assertNull("Previous invocation leaked a policy filter", kind.getSearchCriteria());
                            kind.appendSearchCriteria(kind.createBasicSearchCriteria("id", Operator.EQUAL, 42L));
                        }
                    }
                }).build();
        var root = new TypedRequest("list stores", "show totals");
        var orders = new TypedRequest("sum orders", null);
        var kind = new TypedRequest("group by kind", null);
        kind.groupBy("name");
        orders.count("orders");
        orders.groupBy("kind", kind, QueryOperation.nativeMethod(
                QueryOperation.Kind.AGGREGATE, "rollUpToKind", null, "kind"));
        orders.appendSearchCriteria(new SubQuerySearchCriteria("kind", kind, "id"));
        var eligible = new TypedRequest("eligible kinds", null);
        eligible.groupBy("id");
        eligible.count("n");
        eligible.having("n", Operator.GREATER_THAN, 0L);
        orders.appendSearchCriteria(new SubQuerySearchCriteria("kind", eligible, "id"));
        root.addRelationAggregate("byKind", orders, "store", false,
                QueryOperation.nativeMethod(QueryOperation.Kind.AGGREGATE, "statsFromOrdersAs", "byKind", "orders"));
        // Registration freezes the graph, including the identity shared by the roll-up and its predicate.
        kind.appendSearchCriteria(kind.createBasicSearchCriteria("id", Operator.EQUAL, 99L));
        assertNull(orders.getPartitionProperty());
        for (var current : List.of(root, root, root.copy())) {
            reviewed.clear();
            runtime.executeForList(new DefaultUserContext(runtime), current);
            assertEquals(List.of("list stores", "sum orders", "group by kind", "eligible kinds"), reviewed);
            var prepared = provider.requests.get(provider.requests.size()-1);
            var aggregate = prepared.getDynamicAggregateAttributes().get(0);
            assertFalse(aggregate.isSingleNumber());
            assertEquals("byKind", aggregate.getName());
            SearchRequest<?> child = aggregate.getAggregateRequest();
            assertEquals("store", child.getPartitionProperty());
            var dimension = child.getPropagateDimensions().get("kind");
            assertSame(prepared.requestScope(), dimension.requestScope().rootRequest());
            assertEquals(List.of("show totals", "list stores", "statsFromOrdersAs(\"byKind\")", "sum orders",
                    "rollUpToKind()", "group by kind"),
                    dimension.requestScope().traceChain().stream().map(TraceNode::getComment).toList());
            assertEquals(kind.createBasicSearchCriteria("id", Operator.EQUAL, 42L), dimension.getSearchCriteria());
            var independent = ((SubQuerySearchCriteria) child.getSearchCriteria()).getDependsOn();
            assertNotNull(independent.getHaving());
            assertSame(child.requestScope(), independent.requestScope().parentRequest().parentRequest());
        }
        assertNotSame(provider.requests.get(0).requestScope(), provider.requests.get(1).requestScope());
    }

    @Test public void statsFromRollupPolicyCanDenyBeforeAnyProviderCall() {
        var provider = new Provider();
        var runtime = TeaQLRuntime.builder().metadata(new TeaQLRuntimeTest.DummyMetaFactory())
                .dataService("dummy", provider).queryPolicy(new QueryPolicy() {
                    @Override public void enforceSelect(UserContext context, SearchRequest<?> query) {
                        if ("restricted kinds".equals(query.comment())) throw new TeaQLRuntimeException("denied kind");
                    }
                }).build();
        var root = new Request("list stores", "show totals");
        var orders = new Request(null, null);
        var kind = new Request("restricted kinds", null);
        kind.groupBy("name");
        orders.groupBy("kind", kind);
        orders.count("n");
        root.addRelationAggregate("byKind", orders, "store", false, null);
        var error = assertThrows(TeaQLRuntimeException.class,
                () -> runtime.executeForList(new DefaultUserContext(runtime), root));
        assertEquals("denied kind", error.getMessage());
        assertTrue(provider.requests.isEmpty());
    }

    private void verifyOrdinaryWrapper(boolean stream, boolean reject) {
        for (boolean internal : List.of(false, true)) {
            var provider = new Provider();
            var reviewed = new ArrayList<SearchRequest<?>>();
            var rootIntent = QueryIntent.of("load root", "render bounded list");
            var root = internal ? new Request(null, null) {
                @Override public QueryIntent inheritedQueryIntent() { return rootIntent; }
            } : new Request(rootIntent.comment(), rootIntent.purpose());
            var wrapper = new Request("Find eligible identities", null);
            var child = statisticalChild();
            wrapper.appendSearchCriteria(new SubQuerySearchCriteria("id", child, "id"));
            root.appendSearchCriteria(new SubQuerySearchCriteria("id", wrapper, "id"));
            var runtime = TeaQLRuntime.builder().metadata(new TeaQLRuntimeTest.DummyMetaFactory()).dataService("dummy", provider)
                    .queryPolicy(new QueryPolicy() {
                        @Override public void enforceSelect(UserContext context, SearchRequest<?> request) {
                            assertTrue("Policies retain native builders", request instanceof Request);
                            reviewed.add(request);
                            if (reject && request == child) throw new TeaQLRuntimeException("nested child policy rejected");
                        }
                    }).build();
            var context = new DefaultUserContext(runtime);
            Runnable execute = () -> {
                if (stream) try (var values = internal ? runtime.internalExecuteForStream(context, root)
                        : runtime.executeForStream(context, root)) { assertEquals(0, values.count()); }
                else if (internal) runtime.internalExecuteForList(context, root); else runtime.executeForList(context, root);
            };
            if (reject) {
                var error = assertThrows(TeaQLRuntimeException.class, execute::run);
                assertEquals("nested child policy rejected", error.getMessage());
                assertTrue("Rejection occurs before any provider call", provider.requests.isEmpty());
            } else {
                execute.run();
                assertEquals(1, provider.requests.size());
                var prepared = provider.requests.get(0);
                var preparedWrapper = ((SubQuerySearchCriteria)prepared.getSearchCriteria()).getDependsOn();
                var preparedChild = ((SubQuerySearchCriteria)preparedWrapper.getSearchCriteria()).getDependsOn();
                assertEquals("Find eligible identities", preparedWrapper.requestScope().comment());
                assertSame(prepared.requestScope(), preparedWrapper.requestScope().parentRequest());
                assertNull("An ordinary wrapper is not an aggregate operation", preparedWrapper.requestScope().operation());
                assertSame(preparedWrapper.requestScope(), preparedChild.requestScope().parentRequest().parentRequest());
                assertEquals("eligible totals", preparedChild.requestScope().comment());
                assertNotNull(preparedChild.getHaving());
            }
            assertEquals(List.of(root, wrapper, child), reviewed);
            assertNull(wrapper.requestScope()); assertNull(child.requestScope());
        }
    }
    @Test public void ordinaryWrapperPreservesNestedStatisticsInLists() { verifyOrdinaryWrapper(false, false); }
    @Test public void ordinaryWrapperPreservesNestedStatisticsInStreams() { verifyOrdinaryWrapper(true, false); }
    @Test public void ordinaryWrapperCannotBypassNestedListPolicy() { verifyOrdinaryWrapper(false, true); }
    @Test public void ordinaryWrapperCannotBypassNestedStreamPolicy() { verifyOrdinaryWrapper(true, true); }

    @Test public void childPolicyRejectionStopsBeforeProviderExecution() {
        var provider = new Provider(); var child = statisticalChild();
        var runtime = TeaQLRuntime.builder().metadata(new TeaQLRuntimeTest.DummyMetaFactory()).dataService("dummy", provider)
                .queryPolicy(new QueryPolicy() {
                    @Override public void enforceSelect(UserContext context, SearchRequest<?> request) {
                        if (request == child) throw new TeaQLRuntimeException("child policy rejected");
                    }
                }).build();
        var root = new Request("load root", "verify rejection");
        root.appendSearchCriteria(new SubQuerySearchCriteria("id", child, "id"));
        var error = assertThrows(TeaQLRuntimeException.class, () -> runtime.executeForList(new DefaultUserContext(runtime), root));
        assertEquals("child policy rejected", error.getMessage()); assertTrue(provider.requests.isEmpty());
    }
}

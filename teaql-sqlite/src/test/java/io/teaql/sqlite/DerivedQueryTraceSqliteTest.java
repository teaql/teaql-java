package io.teaql.sqlite;

import io.teaql.core.*;
import io.teaql.core.criteria.Operator;
import io.teaql.core.meta.*;
import io.teaql.core.sql.*;
import io.teaql.core.sqlite.SqliteDataServiceExecutor;
import io.teaql.provider.jdbc.JdbcSqlExecutor;
import io.teaql.runtime.*;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Supplier;
import org.junit.Test;
import org.sqlite.SQLiteDataSource;
import static org.junit.Assert.*;

/** #202: native dynamic aggregation -> actual SQLite -> safe statement-owned provenance. */
public class DerivedQueryTraceSqliteTest {
    private static final String PRIVATE_NAME = "PRIVATE-DOCUMENT-NAME";

    private static List<String> businessComments(ExecutionMetadata entry) {
        return entry.getRequestTraceChain().stream().filter(node -> node.getKind() == TraceKind.COMMENT)
                .map(TraceNode::getComment).toList();
    }

    @Test public void selectedRelationSqlCarriesNativeOperationAndExplicitOrDefaultComment() throws Exception {
        for (boolean logging : List.of(false, true)) {
        for (String childComment : new String[]{null, "load visible lines"}) {
            var fixture = new Fixture(logging);
            fixture.receivedChains.clear();
            var child = fixture.lines().intent(childComment, null);
            var root = fixture.documents().where("id", Operator.EQUAL, 100L)
                    .intent("load documents", "render document details");
            root.enhanceRelation("lines", child, QueryOperation.nativeMethod(
                    QueryOperation.Kind.RELATION_SELECT, "selectLinesWith", null, "lines"));
            var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
            assertEquals(1, rows.size());
            assertEquals(2, ((SmartList<?>) rows.get(0).getProperty("lines")).size());
            assertEquals(2, fixture.receivedChains.size());
            assertEquals(List.of("load documents", "selectLinesWith(...)", childComment == null ? "load TraceLine" : childComment),
                    fixture.receivedChains.get(1).stream().filter(node -> node.getKind() == TraceKind.COMMENT)
                            .map(TraceNode::getComment).toList());
            assertEquals(logging ? 2 : 0, fixture.sql.size());
            if (logging) {
            assertEquals(List.of("load documents"), businessComments(fixture.sql.get(0)));
            assertEquals(List.of("load documents", "selectLinesWith(...)", childComment == null ? "load TraceLine" : childComment),
                    businessComments(fixture.sql.get(1)));
            assertEquals("load documents", fixture.sql.get(1).getComment());
            assertEquals("render document details", fixture.sql.get(1).getPurpose());
            }
            assertEquals(childComment, child.comment()); assertNull(child.requestScope());
            assertTrue(fixture.context.getTraceChain().isEmpty());
            System.out.println("RTC_COM_02_PASS logging=" + logging + " explicit=" + (childComment != null));
        }
        }
    }

    @Test public void explicitlyBlankRelationCommentRejectsBeforeChildProviderWithLoggingOnAndOff() throws Exception {
        for (boolean logging : List.of(false, true)) {
            for (String blank : List.of("", " \t", "\u0085")) {
                var fixture = new Fixture(logging);
                fixture.receivedChains.clear();
                var child = fixture.lines().intent(blank, null);
                var root = fixture.documents().where("id", Operator.EQUAL, 100L)
                        .intent("load documents", "validate nested input");
                root.enhanceRelation("lines", child, QueryOperation.nativeMethod(
                        QueryOperation.Kind.RELATION_SELECT, "selectLinesWith", null, "lines"));
                var error = assertThrows(RequestIntentException.class,
                        () -> fixture.context.getRuntime().executeForList(fixture.context, root));
                assertEquals("comment", error.getField());
                assertTrue("Only a valid root may have entered the provider", fixture.receivedChains.size() <= 1);
                assertTrue(fixture.receivedChains.stream().allMatch(chain ->
                        chain.stream().filter(node -> node.getKind() == TraceKind.COMMENT).count() == 1));
                assertEquals(blank, child.comment());
                System.out.println("RTC_COM_04_RELATION_PASS logging=" + logging + " invalid_child_provider=0");
            }
        }
    }

    @Test public void explicitlyBlankFacetValueCommentRejectsBeforeValueProviderWithLoggingOnAndOff() throws Exception {
        for (boolean logging : List.of(false, true)) {
            for (String blank : List.of("", " \t", "\u0085")) {
                var fixture = new Fixture(logging);
                fixture.receivedChains.clear();
                var child = fixture.documents().intent(blank, null);
                var root = fixture.lines().intent("load lines", "validate facet input");
                root.addFacet("documents", "document", child, true, QueryOperation.nativeMethod(
                        QueryOperation.Kind.FACET, "facetByDocumentAs", "documents", "document"));
                var error = assertThrows(RequestIntentException.class,
                        () -> fixture.context.getRuntime().executeForList(fixture.context, root));
                assertEquals("comment", error.getField());
                assertTrue(fixture.receivedChains.stream().noneMatch(chain ->
                        chain.get(chain.size() - 1).getName().equals("TraceDocument")));
                assertEquals(blank, child.comment());
                System.out.println("RTC_COM_04_FACET_PASS logging=" + logging + " invalid_value_provider=0");
            }
        }
    }

    @Test public void namedPageCountKeepsAliasAndDoesNotMutateCallerOrInventRelation() throws Exception {
        for (boolean logging : List.of(true, false)) {
            var fixture = new Fixture(logging);
            String alias = "totalDocuments'\\tail";
            var root = fixture.documents().intent("load documents", "render document page");
            root.count(alias);
            root.setPageCountOperation(QueryOperation.nativeMethod(QueryOperation.Kind.NAMED_COUNT, "countAs", alias, null));
            root.offset(1, 1);
            int originalSize = root.getSlice().getSize();
            var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
            assertEquals(1, rows.size()); assertEquals(2, rows.getTotalCount());
            assertEquals(2, ((Number) rows.aggregationNumberProperties().get(alias)).intValue());
            assertEquals(originalSize, root.getSlice().getSize());
            assertEquals(1, root.getAggregations().getAggregates().size());
            var raw = fixture.returnedQueries.get(fixture.returnedQueries.size() - 1).statements();
            assertEquals(1, raw.size());
            assertEquals(List.of("load documents", "countAs(\"totalDocuments'\\\\tail\")"), businessComments(raw.get(0)));
            assertFalse(raw.get(0).getTracePath().stream().anyMatch(node -> node.getKind() == TraceKind.RELATION));
            assertEquals(logging ? 2 : 0, fixture.sql.size());
            fixture.sql.clear(); fixture.returnedQueries.clear();
            var unnamed = fixture.documents().intent("load documents", "render document page");
            unnamed.offset(0, 1).count();
            var defaultRows = fixture.context.getRuntime().executeForList(fixture.context, unnamed);
            assertEquals(2, defaultRows.getTotalCount());
            var defaultCount = fixture.returnedQueries.get(fixture.returnedQueries.size() - 1).statements().get(0);
            assertEquals(List.of("load documents", "count()"), businessComments(defaultCount));
            assertTrue(defaultCount.getParameterizedQuery().contains(TeaQLConstants.ROOT_LIST_PARAMETER_NAME));
            assertFalse(businessComments(defaultCount).toString().contains(TeaQLConstants.ROOT_LIST_PARAMETER_NAME));
            assertFalse(defaultCount.getTracePath().stream().anyMatch(node -> node.getKind() == TraceKind.RELATION));
            assertEquals(logging ? 2 : 0, fixture.sql.size());
            System.out.println("RTC_COM_05_PASS logging=" + logging + " named=true unnamed=true");
        }
    }

    @Test public void facetAggregateAndValueSqlShareNativeParentWithoutFakeOperationStatements() throws Exception {
        var fixture = new Fixture(true);
        var values = fixture.documents().intent("load document facets", null);
        var root = fixture.lines().where("state", Operator.EQUAL, "OPEN")
                .intent("load open lines", "render line facets");
        root.addFacet("documents", "document", values, true,
                QueryOperation.nativeMethod(QueryOperation.Kind.FACET, "facetByDocumentAs", "documents", "document"));
        var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
        assertEquals(2, rows.size()); assertEquals(2, rows.getFacet("documents").size());
        assertEquals(3, fixture.sql.size());
        assertEquals(List.of("load open lines", "facetByDocumentAs(\"documents\")", "aggregate document"), businessComments(fixture.sql.get(1)));
        assertEquals(List.of("load open lines", "facetByDocumentAs(\"documents\")", "load document facets"), businessComments(fixture.sql.get(2)));
        assertTrue(fixture.sql.stream().allMatch(entry -> "render line facets".equals(entry.getPurpose())));
        assertNull(values.purpose()); assertNull(values.requestScope());
    }

    @Test public void nestedSiblingFacetsRetainOperationParentsAndIndependentComments() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging, JdbcSqlExecutor::new, true);
            fixture.document.updateProperty("peer", fixture.document);
            fixture.document.auditAs("seed nested facet relation").save(fixture.context);
            var outer = fixture.lines().where("document", Operator.EQUAL, fixture.document)
                    .intent("load nested facets", "render facet branches");
            for (String alias : List.of("left", "right")) {
                var nested = fixture.documents().intent("load " + alias + " peers", null);
                nested.count("documentCount");
                var values = fixture.documents().intent("load " + alias + " documents", null);
                values.count("lineCount");
                values.addFacet("peers", "peer", nested, false,
                        QueryOperation.nativeMethod(QueryOperation.Kind.FACET, "facetByPeerAs", "peers", "peer"));
                outer.addFacet(alias, "document", values, false,
                        QueryOperation.nativeMethod(QueryOperation.Kind.FACET, "facetByDocumentAs", alias, "document"));
            }
            fixture.sql.clear(); fixture.returnedQueries.clear();
            var result = fixture.context.getRuntime().executeForList(fixture.context, outer);
            assertEquals(2, result.size());
            // The completed root result already carries nested physical
            // statements. Flattening every intermediate result double-counts.
            var facts = fixture.returnedQueries.get(fixture.returnedQueries.size() - 1).statements();
            for (String alias : List.of("left", "right")) {
                assertEquals(1, result.getFacet(alias).size());
                assertEquals(1, result.getFacet(alias).getFacet("peers").size());
                var prefix = List.of("load nested facets", "facetByDocumentAs(\"" + alias + "\")");
                var statements = facts.stream()
                        .filter(entry -> businessComments(entry).size() > 1 && businessComments(entry).subList(0,2).equals(prefix)).toList();
                assertEquals(4, statements.size());
                var chains = statements.stream().map(DerivedQueryTraceSqliteTest::businessComments).toList();
                assertTrue(chains.contains(List.of(prefix.get(0), prefix.get(1), "aggregate document")));
                assertTrue(chains.contains(List.of(prefix.get(0), prefix.get(1), "load " + alias + " documents")));
                for (String local : List.of("aggregate peer", "load " + alias + " peers"))
                    assertTrue(chains.contains(List.of(prefix.get(0), prefix.get(1), "load " + alias + " documents", "facetByPeerAs(\"peers\")", local)));
                assertTrue(statements.stream().allMatch(entry -> entry.getPurpose().equals("render facet branches")));
            }
            assertEquals(logging ? 9 : 0, fixture.sql.size());
            assertEquals(9, facts.size());
            System.out.println("RTC_COM_06_PASS logging=" + logging + " nested=true siblings=true");
        }
    }

    @Test public void prefixesAndFacetAliasEscapingPreserveBindingsUnderPrivacyProjection() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging);
            for (boolean privateInput : List.of(false, true)) {
                String alias = "choices\"\\\n" + (privateInput ? PRIVATE_NAME : "");
                String nativeComment = "facetByDocumentAs(\"choices\\\"\\\\\\n" + (privateInput ? PRIVATE_NAME : "") + "\")";
                String comment = privateInput ? "what: load " + PRIVATE_NAME : "what: load lines";
                String purpose = privateInput ? "why: inspect " + PRIVATE_NAME : "why: inspect lines";
                var child = fixture.documents().intent(privateInput ? "load " + PRIVATE_NAME + " facets" : "load document facets", null);
                child.count("lineCount");
                if (privateInput) child.where("name", Operator.EQUAL, PRIVATE_NAME);
                var query = fixture.lines().intent(comment, purpose); query.setSize(10);
                var operation = QueryOperation.nativeMethod(QueryOperation.Kind.FACET, "facetByDocumentAs", alias, "document");
                assertEquals(nativeComment, operation.comment());
                query.addFacet(alias, "document", child, false, operation);
                fixture.sql.clear(); fixture.returnedQueries.clear();
                var rows = fixture.context.getRuntime().executeForList(fixture.context, query);
                assertEquals(3, rows.size());
                assertEquals(privateInput ? 1 : 2, rows.getFacet(alias).size());
                if (privateInput) assertEquals(100L, ((Entity) rows.getFacet(alias).get(0)).getId().longValue());
                assertEquals(comment, query.comment()); assertEquals(purpose, query.purpose());
                assertEquals(privateInput ? "load " + PRIVATE_NAME + " facets" : "load document facets", child.comment());
                var facts = fixture.returnedQueries.get(fixture.returnedQueries.size() - 1).statements();
                assertEquals(3, facts.size()); assertEquals(logging ? 3 : 0, fixture.sql.size());
                assertEquals(List.of(comment), businessComments(facts.get(0)));
                // Provider metadata is internal and retains intent. The actual
                // diagnostic sink (or the same explicit projection when off)
                // is the privacy boundary, not mutation of the caller's tree.
                var safeFacts = logging ? fixture.sql : facts.stream().map(entry -> LogPrivacy.sql(entry, false)).toList();
                String safeComment = privateInput ? "what: load [REDACTED]" : comment;
                String safePurpose = privateInput ? "why: inspect [REDACTED]" : purpose;
                assertEquals(List.of(safeComment), businessComments(safeFacts.get(0)));
                for (String local : List.of("aggregate document", privateInput ? "load [REDACTED] facets" : "load document facets"))
                    assertTrue(safeFacts.stream().map(DerivedQueryTraceSqliteTest::businessComments).anyMatch(chain -> chain.equals(
                            List.of(safeComment, nativeComment.replace(PRIVATE_NAME, "[REDACTED]"), local))));
                assertTrue(safeFacts.stream().allMatch(entry -> safePurpose.equals(entry.getPurpose())));
                if (privateInput) assertTrue(safeFacts.stream().allMatch(entry -> !entry.getRequestTraceChain().toString().contains(PRIVATE_NAME)));
            }
            System.out.println("RTC_COM_09_12_PASS logging=" + logging + " plain=true private=true escaped=true bindings=true");
        }
    }

    @Test public void compoundAggregatesEmitOnePhysicalStatementWithLoggingOnAndOff() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging);
            var query = fixture.lines().intent("calculate line totals", "render totals");
            query.count("lineCount"); query.sum("documentTotal", "documentNumber");
            var result = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(query));
            var values = result.getAggregationResult().toList().get(0);
            assertEquals(3L, ((Number) values.get("lineCount")).longValue());
            assertEquals(400L, ((Number) values.get("documentTotal")).longValue());
            assertEquals(1, result.statements().size());
            var entry = result.statements().get(0);
            assertTrue(entry.getParameterizedQuery().toUpperCase(Locale.ROOT).contains("COUNT("));
            assertTrue(entry.getParameterizedQuery().toUpperCase(Locale.ROOT).contains("SUM("));
            assertEquals(List.of("calculate line totals"), businessComments(entry));
            assertEquals(logging ? 1 : 0, fixture.sql.size());
            System.out.println("RTC_COM_07_AGGREGATE_PASS logging=" + logging + " expressions=2 statements=1");
        }
    }

    /** #271: a scalar relation aggregate is not necessarily COUNT. */
    @Test public void emptyAggregateBucketsKeepCountZeroButSumNull() throws Exception {
        for (boolean logging : List.of(false, true)) {
            try (var fixture = new Fixture(logging)) {
            // All-null bucket, genuine zero bucket and absent bucket must differ.
            for (long id : List.of(101L, 102L, 201L)) {
                var line = fixture.context.getRuntime().executeForList(fixture.context,
                        fixture.lines().where("id", Operator.EQUAL, id)
                                .intent("load aggregate operand", "prepare null and zero controls")).get(0);
                line.updateProperty("documentNumber", id == 201L ? 0L : null);
                line.auditAs("prepare nullable aggregate operand").save(fixture.context);
            }
            var empty = fixture.create(new TraceDocument(), 300, "Document without lines");
            empty.auditAs("prepare absent aggregate bucket").save(fixture.context);

            for (boolean facet : List.of(false, true)) {
                fixture.sql.clear(); fixture.returnedQueries.clear();
                var sum = fixture.lines(); sum.sum("amount", "documentNumber");
                sum.setPartitionProperty("document");
                var count = fixture.lines(); count.count("count"); count.setPartitionProperty("document");
                var owners = fixture.documents(); owners.setSize(10);
                owners.addSingleAggregateDynamicProperty("lineSum", sum);
                owners.addSingleAggregateDynamicProperty("lineCount", count);
                var request = facet ? fixture.lines() : owners;
                if (facet) request.addFacet("documents", "document", owners, true);
                request.intent("inspect empty aggregates", "distinguish no contribution from numeric zero");
                var result = fixture.context.getRuntime().executeForList(fixture.context, request);
                var rows = facet ? result.getFacet("documents") : result;
                assertEquals(3, rows.size());
                for (Object value : rows) {
                    var row = (Entity) value;
                    long id = row.getId();
                    assertTrue("selected null is a present property", ((BaseEntity) row).hasDynamicProperty("lineSum"));
                    if (id == 200) assertEquals(0L, ((Number) row.getDynamicProperty("lineSum")).longValue());
                    else assertNull("all-null and absent buckets must not invent a sum", row.getDynamicProperty("lineSum"));
                    assertEquals(id == 100 ? 2L : id == 200 ? 1L : 0L,
                            ((Number) row.getDynamicProperty("lineCount")).longValue());
                }
                assertTrue(fixture.context.getTraceChain().isEmpty());
                // Facet count + root + value enumeration + SUM + related COUNT.
                int statements = facet ? 5 : 3;
                assertEquals(logging ? statements : 0, fixture.sql.size());
                System.out.println("EMPTY_AGGREGATE_BUCKET_PASS facet=" + facet + " logging=" + logging);
            }
            }
        }
    }

    @Test public void emptyMinimumBucketsKeepNullForRelationsAndFacets() throws Exception {
        assertNullableStatisticBuckets(AggrFunction.MIN);
    }

    @Test public void emptyMaximumBucketsKeepNullForRelationsAndFacets() throws Exception {
        assertNullableStatisticBuckets(AggrFunction.MAX);
    }

    @Test public void emptyAverageBucketsKeepNullForRelationsAndFacets() throws Exception {
        assertNullableStatisticBuckets(AggrFunction.AVG);
    }

    private static void assertNullableStatisticBuckets(AggrFunction function) throws Exception {
        for (boolean logging : List.of(false, true)) {
            try (var fixture = new Fixture(logging)) {
                // Mixed null/value, genuine zero, absent and all-null buckets.
                for (long id : List.of(101L, 102L, 201L)) {
                    var line = fixture.context.getRuntime().executeForList(fixture.context,
                            fixture.lines().where("id", Operator.EQUAL, id)
                                    .intent("prepare a statistic operand", "distinguish null and numeric zero")).get(0);
                    line.updateProperty("documentNumber", id == 101L ? null : id == 102L ? 8L : 0L);
                    line.auditAs("prepare statistic operand").save(fixture.context);
                }
                var empty = fixture.create(new TraceDocument(), 300, "Absent statistic bucket");
                empty.auditAs("prepare absent statistic bucket").save(fixture.context);
                var allNull = fixture.create(new TraceDocument(), 400, "All-null statistic bucket");
                allNull.auditAs("prepare all-null statistic bucket").save(fixture.context);
                var nullLine = fixture.create(new TraceLine(), 401, "Null statistic operand");
                nullLine.updateProperty("document", allNull);
                nullLine.updateProperty("state", "OPEN");
                nullLine.updateProperty("documentNumber", null);
                nullLine.auditAs("prepare null statistic operand").save(fixture.context);

                for (boolean facet : List.of(false, true)) {
                    fixture.sql.clear(); fixture.returnedQueries.clear();
                    var metric = fixture.lines();
                    switch (function) {
                        case MIN -> metric.min("metric", "documentNumber");
                        case MAX -> metric.max("metric", "documentNumber");
                        case AVG -> metric.avg("metric", "documentNumber");
                        default -> throw new AssertionError("unexpected statistic");
                    }
                    metric.setPartitionProperty("document");
                    var count = fixture.lines(); count.count("count"); count.setPartitionProperty("document");
                    var owners = fixture.documents(); owners.setSize(10);
                    owners.addSingleAggregateDynamicProperty("metric", metric);
                    owners.addSingleAggregateDynamicProperty("lineCount", count);
                    var request = facet ? fixture.lines() : owners;
                    if (facet) request.addFacet("documents", "document", owners, true);
                    request.intent("inspect nullable statistics", "preserve empty, null and zero independently");
                    var result = fixture.context.getRuntime().executeForList(fixture.context, request);
                    var rows = facet ? result.getFacet("documents") : result;
                    assertEquals(4, rows.size());
                    for (Object item : rows) {
                        var row = (BaseEntity) item;
                        assertTrue("selected null statistic is present", row.hasDynamicProperty("metric"));
                        Number value = row.getDynamicProperty("metric");
                        if (row.getId() == 100L) assertEquals(8.0, value.doubleValue(), 0.0);
                        else if (row.getId() == 200L) assertEquals(0.0, value.doubleValue(), 0.0);
                        else assertNull("absent and all-null statistics must not become zero", value);
                        assertEquals(row.getId() == 100L ? 2L : row.getId() == 300L ? 0L : 1L,
                                ((Number) row.getDynamicProperty("lineCount")).longValue());
                    }
                    assertEquals(logging ? facet ? 5 : 3 : 0, fixture.sql.size());
                    assertTrue(fixture.context.getTraceChain().isEmpty());
                    assertEquals(1, metric.getAggregations().getAggregates().size());
                    assertNull(metric.comment());
                    System.out.printf("EMPTY_STATISTIC_BUCKET_PASS function=%s facet=%s logging=%s buckets=4%n", function, facet, logging);
                }
            }
        }
    }

    @Test public void emptyAggregateDirectSqlDistinguishesAbsentGroupFromNullSum() throws Exception {
        try (var fixture = new Fixture(false)) {
        var query = fixture.lines().where("id", Operator.EQUAL, -1L)
                .intent("calculate empty aggregate", "verify scalar and grouped SQL semantics");
        query.count("count"); query.sum("sum", "documentNumber");
        var result = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(query));
        var rows = result.getAggregationResult().toList();
        assertEquals(1, rows.size()); assertTrue(rows.get(0).containsKey("sum"));
        assertNull(rows.get(0).get("sum")); assertEquals(0L, ((Number) rows.get(0).get("count")).longValue());
        // Explicit defaulting must not rewrite the underlying nullable result.
        var onlySum = fixture.lines().where("id", Operator.EQUAL, -1L)
                .intent("read nullable sum", "verify explicit caller fallback");
        onlySum.sum("sum", "documentNumber");
        var nullable = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(onlySum));
        assertNull(nullable.getAggregationResult().toNumber(null));
        assertEquals(0L, nullable.getAggregationResult().toNumber(0L).longValue());
        assertNull(nullable.getAggregationResult().toList().get(0).get("sum"));
        query.groupBy("state");
        var grouped = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(query));
        assertTrue(grouped.getAggregationResult().toList().isEmpty());
        System.out.println("EMPTY_AGGREGATE_DIRECT_PASS");
        }
    }

    @Test public void idSetDiscoveryOwnsHelperAndRetainedPagesDoNotInventCountSql() throws Exception {
        for (boolean logging : List.of(true, false)) {
            var fixture = new Fixture(logging);
            var root = fixture.documents().intent("load documents", "render document page");
            root.count("cachedTotal");
            root.setPageCountOperation(QueryOperation.nativeMethod(QueryOperation.Kind.NAMED_COUNT, "countAs", "cachedTotal", null));
            root.offset(1, 1); root.optimizePaginationWithIdSet("request-tree-documents", 60, 10);
            fixture.returnedQueries.clear();
            var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
            assertEquals(2, rows.getTotalCount());
            assertEquals(200L, rows.get(0).getId().longValue());
            var facts = fixture.returnedQueries.stream().flatMap(result -> result.statements().stream()).toList();
            assertEquals(2, facts.size());
            assertEquals(List.of("load documents", "collect TraceDocument IDs for pagination"), businessComments(facts.get(0)));
            assertEquals(List.of("load documents"), businessComments(facts.get(1)));
            assertEquals(logging ? 2 : 0, fixture.sql.size());
            root.offset(0, 1); fixture.returnedQueries.clear(); fixture.sql.clear();
            root.offset(0, 1);
            rows = fixture.context.getRuntime().executeForList(fixture.context, root);
            assertEquals(2, rows.getTotalCount());
            assertEquals(100L, rows.get(0).getId().longValue());
            facts = fixture.returnedQueries.stream().flatMap(result -> result.statements().stream()).toList();
            assertEquals(1, facts.size());
            assertEquals(List.of("load documents"), businessComments(facts.get(0)));
            assertFalse(facts.get(0).getTracePath().stream().anyMatch(node -> node.getKind() == TraceKind.RELATION));
            assertFalse(facts.get(0).getParameterizedQuery().toUpperCase(Locale.ROOT).contains("COUNT("));
            System.out.println("RTC_COM_07_CACHE_PASS logging=" + logging + " accuracy=EXACT hit_statements=1");
        }
    }

    @Test public void statsFromRollupPreservesEachParentAndItsIndependentBreakdowns() throws Exception {
        try (var fixture = new Fixture(true)) {
            var documents = fixture.documents().intent("load documents", "compare line activity");
            var byDocument = fixture.lines().intent("group lines by document", null);
            byDocument.count("lines");
            byDocument.sum("total", "documentNumber");
            var dimension = fixture.documents().intent("group visible documents", null);
            dimension.groupBy("documentId", "id");
            // Generated rollUpTo binds the same builder as both membership and dimension.
            byDocument.appendSearchCriteria(new SubQuerySearchCriteria("document", dimension, "id"));
            byDocument.groupBy("document", dimension, QueryOperation.nativeMethod(
                    QueryOperation.Kind.AGGREGATE, "rollUpToDocument", null, "document"));
            // The fixture stores the owning ID separately from the relation being rolled up.
            documents.addRelationAggregate("byDocument", byDocument, "documentNumber", false,
                    QueryOperation.nativeMethod(QueryOperation.Kind.AGGREGATE, "statsFromLinesAs", "byDocument", "lines"));
            var open = fixture.lines().where("state", Operator.EQUAL, "OPEN");
            open.count("lines");
            open.groupBy("state");
            documents.addRelationAggregate("open", open, "document", false,
                    QueryOperation.nativeMethod(QueryOperation.Kind.AGGREGATE, "statsFromLinesAs", "open", "lines"));

            var rows = fixture.context.getRuntime().executeForList(fixture.context, documents);
            assertEquals(2, rows.size());
            for (var row : rows) {
                long id = row.getId(), expected = id == 100 ? 2 : 1;
                var buckets = (List<?>) row.getDynamicProperty("byDocument");
                assertEquals(1, buckets.size());
                var bucket = (Map<?, ?>) buckets.get(0);
                assertEquals(id, ((Number) ((Map<?, ?>) bucket.get("document")).get("documentId")).longValue());
                assertEquals(expected, ((Number) bucket.get("lines")).longValue());
                assertEquals(id * expected, ((Number) bucket.get("total")).longValue());
                assertFalse(bucket.containsKey("documentNumber"));
                var filtered = (List<?>) row.getDynamicProperty("open");
                assertEquals(1, filtered.size());
                var onlyOpen = (Map<?, ?>) filtered.get(0);
                assertEquals("OPEN", onlyOpen.get("state"));
                assertEquals(1, ((Number) onlyOpen.get("lines")).intValue());
            }
            assertEquals(List.of("load documents", "statsFromLinesAs(\"open\")"), businessComments(fixture.sql.get(2)));
            assertNull(byDocument.getPartitionProperty());
            assertSame(dimension, ((SubQuerySearchCriteria) byDocument.getSearchCriteria()).getDependsOn());
            assertNull(dimension.requestScope());
        }
    }

    @Test public void nativeRelatedCountOwnsOneOperationNodeAndRetainsPrivacy() throws Exception {
        var fixture = new Fixture(true);
        var root = fixture.withOpenCount().where("name", Operator.EQUAL, PRIVATE_NAME)
                .intent("load " + PRIVATE_NAME, "render counts");
        root.getDynamicAggregateAttributes().get(0).setOperation(QueryOperation.nativeMethod(
                QueryOperation.Kind.RELATION_COUNT, "countLinesAs", "openLineCount", "lines"));
        var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
        assertEquals(1, ((Number) rows.get(0).getDynamicProperty("openLineCount")).intValue());
        assertEquals(2, fixture.sql.size());
        assertEquals(List.of("load [REDACTED]", "countLinesAs(\"openLineCount\")"), businessComments(fixture.sql.get(1)));
        assertFalse(fixture.sql.stream().flatMap(entry -> entry.getRequestTraceChain().stream())
                .anyMatch(node -> node.getComment().contains(PRIVATE_NAME)));
    }

    @Test public void facetReverseSumKeepsExplicitCommentAndRejectsBlankBeforeAggregateSql() throws Exception {
        for (boolean logging : List.of(true, false)) {
            for (String comment : Arrays.asList(null, "sum visible document numbers", "", " \t", "\u0085")) {
                var fixture = new Fixture(logging);
                var sum = fixture.lines().intent(comment, null);
                var values = fixture.documents().intent("load document facets", null);
                values.addRelationScalarAggregate("documentTotal", sum, "document", "documentNumber", AggrFunction.SUM,
                        QueryOperation.nativeMethod(QueryOperation.Kind.AGGREGATE,
                                "sumDocumentNumberOfLinesAs", "documentTotal", "lines"));
                var root = fixture.lines().where("state", Operator.EQUAL, "OPEN")
                        .intent("load open lines", "render line facets");
                root.addFacet("documents", "document", values, true,
                        QueryOperation.nativeMethod(QueryOperation.Kind.FACET, "facetByDocumentAs", "documents", "document"));
                fixture.returnedQueries.clear();
                if (comment != null && !comment.equals("sum visible document numbers")) {
                    assertThrows(RequestIntentException.class,
                            () -> fixture.context.getRuntime().executeForList(fixture.context, root));
                    assertTrue("invalid aggregate must not reach SQLite", fixture.returnedQueries.stream()
                            .flatMap(result -> result.statements().stream())
                            .noneMatch(entry -> businessComments(entry).contains("sumDocumentNumberOfLinesAs(\"documentTotal\")")
                                    || businessComments(entry).size() > 3));
                    continue;
                }
                var rows = fixture.context.getRuntime().executeForList(fixture.context, root);
                var facets = rows.getFacet("documents");
                assertEquals(2, facets.size());
                for (var value : facets) {
                    Entity document = (Entity) value;
                    assertEquals(document.getId().longValue(),
                            ((Number) document.getDynamicProperty("documentTotal")).longValue());
                }
                // Parent results also embed their descendants' statement metadata.
                // Count each execution object once, never deduplicate by comment text.
                Set<ExecutionMetadata> statements = Collections.newSetFromMap(new IdentityHashMap<>());
                fixture.returnedQueries.forEach(result -> statements.addAll(result.statements()));
                assertEquals(4, statements.size());
                var expected = new ArrayList<>(List.of("load open lines", "facetByDocumentAs(\"documents\")",
                        "aggregate document"));
                if (comment != null) expected.add(comment);
                // Without a local comment the facet count and its reverse SUM share a trace path.
                assertEquals(comment == null ? 2 : 1,
                        statements.stream().filter(entry -> businessComments(entry).equals(expected)).count());
                assertEquals(logging ? 4 : 0, fixture.sql.size());
                assertEquals(comment, sum.comment()); assertNull(sum.requestScope());
            }
        }
    }

    public abstract static class Row extends BaseEntity {
        private final Map<String,Object> values = new HashMap<>();
        @Override public Object __internalGet(String field) {
            return field.equals("name") || field.equals("state") || field.equals("document") || field.equals("lines") || field.equals("documentNumber") || field.equals("peer") || field.equals("peers")
                    ? values.get(field) : super.__internalGet(field);
        }
        @Override public void __internalSet(String field, Object value) {
            if (field.equals("name") || field.equals("state") || field.equals("document") || field.equals("lines") || field.equals("documentNumber") || field.equals("peer") || field.equals("peers"))
                values.put(field,value);
            else super.__internalSet(field,value);
        }
    }
    public static final class TraceDocument extends Row {
        @Override public String typeName() { return "TraceDocument"; }
    }
    public static final class TraceLine extends Row {
        @Override public String typeName() { return "TraceLine"; }
    }
    private static final class Request<T extends Entity> extends BaseRequest<T> {
        private final String type;
        Request(Class<T> type, Supplier<T> factory) {
            super(type,factory); this.type=type.getSimpleName();
        }
        @Override public String getTypeName() { return type; }
        Request<T> where(String field, Operator operator, Object value) {
            appendSearchCriteria(createBasicSearchCriteria(field,operator,value)); return this;
        }
        Request<T> intent(String comment, String purpose) {
            internalComment(comment); internalPurpose(purpose); return this;
        }
    }

    private static final class Fixture implements AutoCloseable {
        final java.nio.file.Path databaseFile;
        final List<ExecutionMetadata> sql = new CopyOnWriteArrayList<>();
        final List<DefaultQueryResult> returnedQueries = new CopyOnWriteArrayList<>();
        final List<List<TraceNode>> receivedChains = new CopyOnWriteArrayList<>();
        final SimpleEntityMetaFactory metadata = new SimpleEntityMetaFactory();
        final DefaultUserContext context;
        final SqliteDataServiceExecutor provider;
        final TraceDocument document;
        final TraceLine open;
        Fixture(boolean logging) throws Exception {
            this(logging, JdbcSqlExecutor::new);
        }
        Fixture(boolean logging, Function<SQLiteDataSource, JdbcSqlExecutor> driverFactory) throws Exception {
            this(logging, driverFactory, false);
        }
        Fixture(boolean logging, Function<SQLiteDataSource, JdbcSqlExecutor> driverFactory, boolean nestedPeers) throws Exception {
            var source = new SQLiteDataSource();
            databaseFile = Files.createTempFile("teaql-derived-trace-", ".db");
            source.setUrl("jdbc:sqlite:" + databaseFile);
            var documents = descriptor(TraceDocument.class,TraceDocument::new);
            var lines = descriptor(TraceLine.class,TraceLine::new);
            var state = (GenericSQLProperty) lines.addSimpleProperty("state",String.class);
            state.setColumnType("VARCHAR(255)");
            var documentNumber = (GenericSQLProperty) lines.addSimpleProperty("documentNumber",Long.class);
            documentNumber.setColumnType("BIGINT");
            var relation = (GenericSQLRelation) lines.addObjectProperty(metadata,"document", "TraceDocument", "lines",TraceDocument.class);
            relation.setColumnType("BIGINT");
            if (nestedPeers) {
                var peer = (GenericSQLRelation) documents.addObjectProperty(metadata,
                        "peer", "TraceDocument", "peers", TraceDocument.class);
                peer.setColumnType("BIGINT");
            }
            var driver = driverFactory.apply(source);
            provider = new SqliteDataServiceExecutor("sqlite",driver,source) {
                @Override public QueryResult query(UserContext caller, QueryRequest request) {
                    receivedChains.add(request.businessTraceChain());
                    var result = super.query(caller, request);
                    returnedQueries.add((DefaultQueryResult) result);
                    return result;
                }
            };
            var runtime = TeaQLRuntime.builder().metadata(metadata).dataService("sqlite",provider)
                    .queryExecutionLogging(logging).logSink((caller,entry)->sql.add(entry)).build();
            context = new DefaultUserContext(runtime); context.ensureSchema();
            document = create(new TraceDocument(),100,PRIVATE_NAME);
            document.auditAs("seed the selected document").save(context);
            var unrelated = create(new TraceDocument(),200,"Other document");
            unrelated.auditAs("seed an unrelated document").save(context);
            open = create(new TraceLine(),101,"Selected open line");
            seedLine(open,document,"OPEN");
            seedLine(create(new TraceLine(),102,"Selected closed line"),document,"CLOSED");
            seedLine(create(new TraceLine(),201,"Other open line"),unrelated,"OPEN");
            sql.clear();
        }
        private <T extends Row> SQLEntityDescriptor descriptor(Class<T> type,Supplier<T> supplier) {
            var descriptor = new SQLEntityDescriptor();
            descriptor.setType(type.getSimpleName()); descriptor.setTargetType(type);
            descriptor.setEntitySupplier(supplier); descriptor.setDataService("sqlite");
            descriptor.setAuditMaskFields(List.of("name"));
            for (String field : List.of("id","version","name")) {
                var property = (GenericSQLProperty) descriptor.addSimpleProperty(field,field.equals("name")?String.class:Long.class);
                property.setColumnType(field.equals("name")?"VARCHAR(255)":"BIGINT");
            }
            metadata.register(descriptor); return descriptor;
        }
        private <T extends Row> T create(T row,long id,String name) {
            row.__internalInitializeNewEntityId(id); row.updateProperty("name",name); return row;
        }
        private void seedLine(TraceLine line,TraceDocument owner,String state) {
            line.updateProperty("document",owner); line.updateProperty("state",state);
            line.updateProperty("documentNumber",owner.getId());
            line.auditAs("seed a document line").save(context);
        }
        Request<TraceDocument> documents() {
            var request = new Request<>(TraceDocument.class,TraceDocument::new);
            request.bindMetadata(metadata);
            for (String field : List.of("id","version","name")) request.selectProperty(field);
            return request;
        }
        Request<TraceLine> lines() {
            var request = new Request<>(TraceLine.class,TraceLine::new);
            request.bindMetadata(metadata);
            for (String field : List.of("id","version","name","document","documentNumber","state")) request.selectProperty(field);
            return request;
        }
        Request<TraceDocument> withOpenCount() {
            var count = lines().where("state",Operator.EQUAL,"OPEN");
            count.setPartitionProperty("document"); count.count("count");
            var root = documents(); root.addSingleAggregateDynamicProperty("openLineCount",count); return root;
        }
        @Override public void close() throws Exception {
            Files.deleteIfExists(databaseFile);
        }
    }

    @Test public void loadedCollectionFacetsRetainPerParentMembershipCountsAndRequestedEmpty() throws Exception {
        for (boolean logging : List.of(false, true)) {
            for (boolean includeAll : List.of(false, true)) {
                var fixture = new Fixture(logging);
                var empty = fixture.create(new TraceDocument(), 300, "Document without lines");
                empty.auditAs("seed a parent with no child membership").save(fixture.context);
                fixture.sql.clear(); fixture.returnedQueries.clear();
                var children = fixture.lines(); children.setSize(1);
                children.addOrderByDescending("id");
                var targets = fixture.documents().where("id", Operator.IN, List.of(100L, 200L, 300L)); targets.setSize(3);
                children.addFacet("documents", "document", targets, includeAll);
                var root = fixture.documents().where("id", Operator.IN, List.of(100L, 200L, 300L))
                        .intent("load scoped child facets", "verify collection metadata and full membership");
                root.setSize(3); root.enhanceRelation("lines", children);
                SmartList<TraceDocument> rows = fixture.context.getRuntime().executeForList(fixture.context, root);
                assertEquals(3, rows.size());
                assertEquals("Facet helpers must not remove the reusable child page", 1, children.getSlice().getSize());
                assertEquals("Facet helpers must not remove the reusable child order", 1, children.getOrderBy().getOrderBys().size());
                for (var parent : rows) {
                    SmartList<TraceLine> lines = parent.getProperty("lines");
                    assertNotNull("requested empty reverse relation must be loaded", lines);
                    assertEquals(parent.getId() == 300L ? 0 : 1, lines.size());
                    var facets = lines.getFacet("documents");
                    assertNotNull("loaded collection must retain its Facet metadata", facets);
                    int expectedSize = includeAll ? 3 : parent.getId() == 300L ? 0 : 1;
                    assertEquals("Facet membership must be independently scoped to each parent", expectedSize, facets.size());
                    for (Object value : facets) {
                        var target = (Entity) value;
                        int expected = target.getId().equals(parent.getId()) ? parent.getId() == 100L ? 2 : parent.getId() == 200L ? 1 : 0 : 0;
                        assertEquals("counts cover the whole source, not the one-row child page", expected,
                                ((Number) target.getDynamicProperty("count")).intValue());
                    }
                }
                var raw = fixture.returnedQueries.get(fixture.returnedQueries.size() - 1).statements();
                assertEquals(10, raw.size());
                for (int i = 0; i < raw.size(); i++) {
                    var expected = new ArrayList<>(List.of(new TraceNode(TraceKind.OPERATION,"TraceDocument",null,"query"),
                            new TraceNode(TraceKind.REQUEST,"TraceDocument",null,"")));
                    if (i > 0) expected.add(new TraceNode(TraceKind.RELATION,"lines",null,"TraceDocument.lines"));
                    if (i > 0 && i % 3 == 0) expected.add(new TraceNode(TraceKind.RELATION,"document",null,"TraceLine.document"));
                    expected.add(new TraceNode(TraceKind.PROVIDER,"sqlite",null,""));
                    expected.add(new TraceNode(TraceKind.SQL,"select",null,""));
                    assertEquals(expected, raw.get(i).getTraceChain());
                    assertEquals("load scoped child facets",raw.get(i).getComment());
                    assertEquals("verify collection metadata and full membership",raw.get(i).getPurpose());
                }
                assertEquals(logging ? 10 : 0,fixture.sql.size());
                assertTrue(fixture.context.getTraceChain().isEmpty());
                System.out.printf("JAVA_COLLECTION_FACET logging=%s includeAll=%s parents=3 fullCounts=true requestedEmpty=true physicalStatements=10%n",logging,includeAll);
            }
        }
    }

    /** Hold completed physical root reads, not merely two starts at a barrier. */
    private static final class PausedRoots extends JdbcSqlExecutor {
        final CountDownLatch bothReturned = new CountDownLatch(2);
        final CountDownLatch release = new CountDownLatch(1);
        final AtomicInteger roots = new AtomicInteger();
        volatile boolean armed;
        PausedRoots(SQLiteDataSource source) { super(source); }
        private void hold(String sql) {
            if (!armed || !sql.toLowerCase(Locale.ROOT).contains("trace_document_data")) return;
            roots.incrementAndGet(); bothReturned.countDown();
            try {
                assertTrue("completed SQLite roots must be released", release.await(10, TimeUnit.SECONDS));
            } catch (InterruptedException failure) {
                Thread.currentThread().interrupt(); throw new AssertionError(failure);
            }
        }
        @Override public <T extends Entity> List<T> query(String sql, Object[] args, CompiledRowMapper<T> mapper) {
            var rows = super.query(sql, args, mapper); hold(sql); return rows;
        }
        @Override public List<Map<String, Object>> queryForList(String sql, Object[] args) {
            var rows = super.queryForList(sql, args); hold(sql); return rows;
        }
    }

    @Test public void twoLiveSqliteQueriesOnOneContextKeepPhysicalIntentAndRelationsIsolated() throws Exception {
        verifyTwoLiveSqliteQueries(false);
    }

    @Test public void sharedTemplateConcurrentParentsKeepSeparateOwners() throws Exception {
        verifyTwoLiveSqliteQueries(true);
    }

    private void verifyTwoLiveSqliteQueries(boolean sharedTemplate) throws Exception {
        for (boolean logging : List.of(false, true)) {
            var driver = new AtomicReference<PausedRoots>();
            var fixture = new Fixture(logging, source -> {
                var value = new PausedRoots(source); driver.set(value); return value;
            });
            var gate = driver.get(); gate.armed = true;
            fixture.context.pushTrace("unrelated application diagnostic");
            var baseline = fixture.context.getTraceChain();
            var workers = Executors.newFixedThreadPool(2);
            try {
                var alpha = fixture.documents().where("id", Operator.EQUAL, 100L)
                        .intent("load alpha graph", "render alpha graph");
                var beta = fixture.documents().where("id", Operator.EQUAL, 200L)
                        .intent("load beta graph", "render beta graph");
                alpha.setSize(1); beta.setSize(1);
                var alphaLines = fixture.lines(); alphaLines.setSize(10);
                var betaLines = sharedTemplate ? alphaLines : fixture.lines(); betaLines.setSize(10);
                var templateProjections = List.copyOf(alphaLines.getProjections());
                alpha.enhanceRelation("lines", alphaLines); beta.enhanceRelation("lines", betaLines);
                var first = workers.submit(() -> fixture.context.getRuntime().executeForList(fixture.context, alpha));
                var second = workers.submit(() -> fixture.context.getRuntime().executeForList(fixture.context, beta));
                assertTrue("two physical roots must return before either query completes",
                        gate.bothReturned.await(10, TimeUnit.SECONDS));
                assertFalse(first.isDone()); assertFalse(second.isDone());
                assertEquals(2, gate.roots.get()); assertTrue(fixture.sql.isEmpty());
                assertTrue(fixture.returnedQueries.isEmpty());
                assertEquals("live requests must not put their frames on Context", baseline, fixture.context.getTraceChain());
                assertNull(alphaLines.requestScope()); assertNull(alphaLines.comment()); assertNull(alphaLines.purpose());
                assertEquals(templateProjections, alphaLines.getProjections()); assertEquals(10, alphaLines.getSlice().getSize());
                System.out.printf("LIVE_SQLITE_BARRIER logging=%s physicalRoots=2 unfinishedQueries=2 contextUnchanged=true logs=0%n", logging);
                gate.release.countDown();
                var results = List.of(first.get(10, TimeUnit.SECONDS), second.get(10, TimeUnit.SECONDS));
                assertEquals("two roots and two real derived provider requests", 4, fixture.returnedQueries.size());
                for (int i = 0; i < results.size(); i++) {
                    var rows = results.get(i); var label = i == 0 ? "alpha" : "beta";
                    assertEquals(1, rows.size());
                    assertEquals(Long.valueOf(i == 0 ? 100 : 200), rows.get(0).getId());
                    SmartList<? extends Entity> children = rows.get(0).getProperty("lines");
                    assertEquals(i == 0 ? 2 : 1, children.size());
                    assertEquals(i == 0 ? List.of(101L, 102L) : List.of(201L),
                            children.stream().map(Entity::getId).sorted().toList());
                    var ownResults = fixture.returnedQueries.stream()
                            .filter(r -> r.getResult().get(0).typeName().equals("TraceDocument"))
                            .filter(r -> r.statements().get(0).getComment().equals("load " + label + " graph")).toList();
                    assertEquals(1, ownResults.size());
                    var result = ownResults.get(0); assertEquals(2, result.statements().size());
                    for (int depth = 0; depth < 2; depth++) {
                        var statement = result.statements().get(depth);
                        assertEquals("load " + label + " graph", statement.getComment());
                        assertEquals("render " + label + " graph", statement.getPurpose());
                        assertPath(statement, "TraceDocument", depth == 0 ? List.of() : List.of("lines"));
                        assertEquals(depth == 0 ? List.of() : List.of("TraceDocument.lines"),
                                statement.getTraceChain().stream().filter(n -> n.getKind() == TraceKind.RELATION)
                                        .map(TraceNode::getComment).toList());
                        assertEquals("query", statement.getTraceChain().get(0).getComment());
                        assertEquals("", statement.getTraceChain().get(1).getComment());
                    }
                }
                assertEquals(logging ? 4 : 0, fixture.sql.size());
                if (logging) {
                    for (String label : List.of("alpha", "beta")) {
                        var own = fixture.sql.stream().filter(e -> e.getComment().equals("load " + label + " graph")).toList();
                        assertEquals(2, own.size());
                        assertTrue(own.stream().allMatch(e -> e.getPurpose().equals("render " + label + " graph")));
                        assertPath(own.get(0), "TraceDocument", List.of());
                        assertPath(own.get(1), "TraceDocument", List.of("lines"));
                    }
                }
                assertEquals(baseline, fixture.context.getTraceChain());
                assertNull(alphaLines.requestScope()); assertNull(alphaLines.comment()); assertNull(alphaLines.purpose());
                assertEquals(templateProjections, alphaLines.getProjections()); assertEquals(10, alphaLines.getSlice().getSize());
                System.out.printf("LIVE_SQLITE_RESULT logging=%s physicalStatements=4 inheritedRelations=2 safeLogs=%d contextUnchanged=true%n", logging, fixture.sql.size());
            } finally {
                gate.release.countDown(); workers.shutdownNow();
                assertTrue(workers.awaitTermination(10, TimeUnit.SECONDS));
            }
        }
    }

    private static void assertPath(ExecutionMetadata entry,String root,List<String> relations) {
        var kinds = new ArrayList<>(List.of(TraceKind.OPERATION,TraceKind.REQUEST));
        relations.forEach(relation -> kinds.add(TraceKind.RELATION));
        kinds.add(TraceKind.PROVIDER); kinds.add(TraceKind.SQL);
        assertEquals(kinds,entry.getTraceChain().stream().map(TraceNode::getKind).toList());
        assertEquals(root,entry.getTraceChain().get(0).getName());
        assertEquals(root,entry.getTraceChain().get(1).getName());
        assertEquals("sqlite",entry.getTraceChain().get(entry.getTraceChain().size()-2).getName());
        assertEquals("select",entry.getTraceChain().get(entry.getTraceChain().size()-1).getName());
        assertEquals(relations,entry.getTraceChain().stream().filter(node->node.getKind()==TraceKind.RELATION)
                .map(TraceNode::getName).toList());
    }

    @Test public void childMembershipSurvivesFilteredForwardIdentityReferences() throws Exception {
        verifyFilteredReferenceMembership(false);
    }

    @Test public void nestedChildMembershipSurvivesFilteredForwardIdentityReferences() throws Exception {
        verifyFilteredReferenceMembership(true);
    }

    private void verifyFilteredReferenceMembership(boolean nested) throws Exception {
        for (boolean logging : List.of(false, true)) {
            for (boolean filtered : List.of(false, true)) {
                for (int threshold : List.of(0, 32)) {
                    verifyFilteredReferenceMembership(nested, logging, filtered, threshold);
                }
            }
        }
    }

    private void verifyFilteredReferenceMembership(boolean nested, boolean logging, boolean filtered, int threshold) throws Exception {
                var fixture = new Fixture(logging);
                var selectedParent = fixture.documents().where("name", Operator.EQUAL,
                        filtered ? "ABSENT-DOCUMENT" : PRIVATE_NAME);
                var children = fixture.lines();
                children.setSize(10);
                children.topNProbeParentThreshold(threshold);
                children.enhanceRelation("document", selectedParent);
                var documents = fixture.withOpenCount().where("id", Operator.EQUAL, 100L);
                documents.setSize(1);
                documents.enhanceRelation("lines", children);
                Request<?> request = documents;
                if (nested) {
                    var outer = fixture.lines().where("id", Operator.EQUAL, 101L);
                    outer.setSize(1);
                    outer.enhanceRelation("document", documents);
                    request = outer;
                }
                request.intent("load selected document graph", "verify filtered membership and safe E access");
                var result = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(request));
                assertSame("internal projection must preserve the caller's nested load",
                        selectedParent, children.enhanceRelations().get("document"));
                assertEquals(1, result.getResult().size());
                TraceDocument owner = nested
                        ? (TraceDocument) result.getResult().get(0).getProperty("document")
                        : (TraceDocument) result.getResult().get(0);
                SmartList<? extends Entity> loaded = owner.getProperty("lines");
                assertNotNull(loaded);
                assertEquals(2, loaded.size());
                assertEquals(1, ((Number) owner.getDynamicProperty("openLineCount")).intValue());
                for (Entity child : loaded) {
                    var reference = (TraceDocument) child.getProperty("document");
                    assertNotNull("Java retains the FK identity stub, not null", reference);
                    assertEquals(Long.valueOf(100), reference.getId());
                    assertEquals(!filtered, reference.isPropertyLoaded("name"));
                    var expression = new io.teaql.core.value.BaseEntityExpression<TraceDocument, TraceDocument>() {
                        @Override public TraceDocument eval(TraceDocument value) { return value; }
                        @Override public TraceDocument $getRoot() { return reference; }
                    };
                    if (filtered) {
                        assertThrows(io.teaql.core.value.TeaQLNotLoadedException.class,
                                () -> expression.loaded("name", e -> e.getProperty("name")).eval());
                    } else {
                        assertEquals(PRIVATE_NAME, expression.loaded("name", e -> e.getProperty("name")).eval());
                    }
                    assertTrue(child.getUpdatedProperties().isEmpty());
                }
                int expected = nested ? 5 : 4;
                assertEquals(expected, result.statements().size());
                assertEquals(threshold == 0, result.statements().get(nested ? 2 : 1)
                        .getParameterizedQuery().toUpperCase(Locale.ROOT).contains("ROW_NUMBER"));
                assertEquals(logging ? expected : 0, fixture.sql.size());
                var relations = nested ? List.of("document", "lines", "document") : List.of("lines", "document");
                assertPath(result.statements().get(expected - 2), nested ? "TraceLine" : "TraceDocument", relations);
                assertPath(result.statements().get(expected - 1), nested ? "TraceLine" : "TraceDocument",
                        nested ? List.of("document", "lines") : List.of("lines"));
                assertTrue(fixture.context.getTraceChain().isEmpty());
                var independent = (DefaultQueryResult) fixture.provider.query(fixture.context, new DefaultQueryRequest(
                        fixture.lines().where("id", Operator.EQUAL, 101L).intent("independent line", "verify original FK")));
                assertEquals(Long.valueOf(100), ((TraceDocument) independent.getResult().get(0).getProperty("document")).getId());
                assertEquals(1, independent.statements().size());
                assertPath(independent.statements().get(0), "TraceLine", List.of());
                System.out.printf("PASS Java relation membership: nested=%s logging=%s filtered=%s threshold=%s; identity stub retained, E guarded%n",
                        nested, logging, filtered, threshold);
    }

    @Test public void dynamicCountRetainsItsRootRelationAndPrivateIntentProvenance() throws Exception {
        var fixture = new Fixture(true);
        var request = fixture.withOpenCount().where("name",Operator.EQUAL,PRIVATE_NAME)
                .intent("inspect " + PRIVATE_NAME,"render document statistics");
        var rows = fixture.context.getRuntime().executeForList(fixture.context,request);
        assertEquals(1,rows.size()); assertEquals(Long.valueOf(100),rows.get(0).getId());
        assertEquals(PRIVATE_NAME,rows.get(0).getProperty("name"));
        assertEquals(1,((Number) rows.get(0).getDynamicProperty("openLineCount")).intValue());
        assertEquals(2,fixture.sql.size());
        assertPath(fixture.sql.get(0),"TraceDocument",List.of());
        assertPath(fixture.sql.get(1),"TraceDocument",List.of("lines"));
        for (var entry : fixture.sql) {
            assertFalse(entry.getComment().contains(PRIVATE_NAME));
            assertTrue(entry.getComment().contains("[REDACTED]"));
            assertEquals("render document statistics",entry.getPurpose());
        }
        assertEquals("inspect " + PRIVATE_NAME,request.comment());
        assertTrue(fixture.context.getTraceChain().isEmpty());
    }

    @Test public void dynamicCountInsideALoadedRelationPreservesAllAncestorFrames() throws Exception {
        var fixture = new Fixture(true);
        var request = fixture.lines().where("id",Operator.EQUAL,fixture.open.getId())
                .intent("inspect the selected line context","render parent statistics");
        request.selectProperty("id"); request.selectProperty("version"); request.selectProperty("document");
        request.enhanceRelation("document",fixture.withOpenCount());
        var rows = fixture.context.getRuntime().executeForList(fixture.context,request);
        assertEquals(1,rows.size());
        var parent = (TraceDocument) rows.get(0).getProperty("document");
        assertEquals(Long.valueOf(100),parent.getId());
        assertEquals(1,((Number) parent.getDynamicProperty("openLineCount")).intValue());
        assertEquals(3,fixture.sql.size());
        assertPath(fixture.sql.get(0),"TraceLine",List.of());
        assertPath(fixture.sql.get(1),"TraceLine",List.of("document"));
        assertPath(fixture.sql.get(2),"TraceLine",List.of("document","lines"));
        assertTrue(fixture.sql.stream().allMatch(entry -> request.comment().equals(entry.getComment())
                && request.purpose().equals(entry.getPurpose())));
        assertTrue(fixture.context.getTraceChain().isEmpty());
    }

    @Test public void derivedCountStillExecutesWithLoggingDisabled() throws Exception {
        var fixture = new Fixture(false);
        var request = fixture.withOpenCount().where("id",Operator.EQUAL,100L)
                .intent("inspect the selected document","render counts without SQL logging");
        var rows = fixture.context.getRuntime().executeForList(fixture.context,request);
        assertEquals(1,rows.size());
        assertEquals(1,((Number) rows.get(0).getDynamicProperty("openLineCount")).intValue());
        assertTrue(fixture.sql.isEmpty()); assertTrue(fixture.context.getTraceChain().isEmpty());
    }

    @Test public void numericPartitionInheritsTheRootWithoutInventingAModelRelation() throws Exception {
        var fixture = new Fixture(true);
        var count = fixture.lines().where("state",Operator.EQUAL,"OPEN");
        count.setPartitionProperty("documentNumber"); count.count("count");
        var request = fixture.documents().where("id",Operator.EQUAL,100L)
                .intent("inspect an explicit numeric partition","render partition statistics");
        request.addSingleAggregateDynamicProperty("openLineCount",count);
        var rows = fixture.context.getRuntime().executeForList(fixture.context,request);
        assertEquals(1,rows.size()); assertEquals(Long.valueOf(100),rows.get(0).getId());
        assertEquals(1,((Number) rows.get(0).getDynamicProperty("openLineCount")).intValue());
        assertEquals(2,fixture.sql.size());
        for (var entry : fixture.sql) {
            assertPath(entry,"TraceDocument",List.of());
            assertEquals(request.comment(),entry.getComment()); assertEquals(request.purpose(),entry.getPurpose());
        }
        assertTrue(fixture.context.getTraceChain().isEmpty());
    }

    @Test public void returnedStatementsRetainNestedPathsAndPrivacyInBothLoggingModes() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging);
            var request = fixture.lines().where("id", Operator.EQUAL, fixture.open.getId())
                    .intent("inspect " + PRIVATE_NAME, "render nested counts");
            request.enhanceRelation("document", fixture.withOpenCount().where("name", Operator.EQUAL, PRIVATE_NAME));
            var result = fixture.provider.query(fixture.context, new DefaultQueryRequest(request));
            assertEquals(3, result.statements().size());
            assertPath(result.statements().get(0), "TraceLine", List.of());
            assertPath(result.statements().get(1), "TraceLine", List.of("document"));
            assertPath(result.statements().get(2), "TraceLine", List.of("document", "lines"));
            assertEquals(logging ? 3 : 0, fixture.sql.size());
            for (var entry : result.statements()) {
                assertEquals("success", entry.getExecutionOutcome());
                assertEquals(request.comment(), entry.getComment());
            }
            // The parent predicate has reached the collector before its derived aggregate.
            var safe = io.teaql.runtime.LogPrivacy.sql(result.statements().get(2), false);
            assertFalse(safe.getComment().contains(PRIVATE_NAME));
            assertThrows(UnsupportedOperationException.class, () -> result.statements().clear());
            var later = fixture.provider.query(fixture.context, new DefaultQueryRequest(
                    fixture.documents().where("id", Operator.EQUAL, 200L).intent("independent", "verify request ownership")));
            assertEquals(1, later.statements().size());
            assertEquals("independent", later.statements().get(0).getComment());
            assertEquals(3, result.statements().size());
            assertTrue(fixture.context.getTraceChain().isEmpty());
        }
    }

    @Test public void returnedAggregateAndEmptyResultStillCarryPhysicalEvidence() throws Exception {
        var fixture = new Fixture(false);
        var aggregate = fixture.lines().intent("count lines", "render totals");
        aggregate.count("count");
        var count = fixture.provider.query(fixture.context, new DefaultQueryRequest(aggregate));
        assertEquals(1, count.statements().size());
        assertPath(count.statements().get(0), "TraceLine", List.of());
        var empty = fixture.provider.query(fixture.context, new DefaultQueryRequest(
                fixture.documents().where("id", Operator.EQUAL, -1L).intent("find absent row", "verify empty evidence")));
        assertEquals(1, empty.statements().size());
        assertEquals(Integer.valueOf(0), empty.statements().get(0).getResultCount());
        assertTrue(fixture.sql.isEmpty());
    }

    @Test public void returnedCursorsOwnTerminalEvidenceAcrossInterleavedConsumption() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging);
            var request = fixture.documents().where("name", Operator.EQUAL, PRIVATE_NAME)
                    .intent("inspect " + PRIVATE_NAME, "retain cursor evidence");
            try (var first = fixture.provider.<TraceDocument>queryForCursor(fixture.context, new DefaultQueryRequest(request));
                 var second = fixture.provider.<TraceDocument>queryForCursor(fixture.context, new DefaultQueryRequest(
                         fixture.documents().intent("independent stream", "verify early close")))) {
                var before = first.statements();
                assertTrue(before.isEmpty()); assertTrue(second.statements().isEmpty());
                assertEquals(1, second.stream().limit(1).toList().size());
                assertTrue("short circuit is not closed yet", second.statements().isEmpty());
                second.close();
                assertEquals("cancelled", second.statements().get(0).getExecutionOutcome());
                assertEquals("independent stream", second.statements().get(0).getComment());
                assertEquals(1, first.stream().toList().size());
                assertTrue("prior snapshots stay immutable", before.isEmpty());
                assertEquals(1, first.statements().size());
                var fact = first.statements().get(0);
                assertPath(fact, "TraceDocument", List.of());
                assertEquals("success", fact.getExecutionOutcome());
                assertEquals(Integer.valueOf(1), fact.getResultCount());
                assertFalse(LogPrivacy.sql(fact, false).getComment().contains(PRIVATE_NAME));
                assertThrows(UnsupportedOperationException.class, () -> first.statements().clear());
            }
            try (var failed = fixture.provider.<TraceDocument>queryForCursor(fixture.context, new DefaultQueryRequest(
                    fixture.documents().intent("failed consumer", "retain failure outcome")))) {
                var expected = new IllegalStateException("consumer failure");
                assertSame(expected, assertThrows(IllegalStateException.class,
                        () -> failed.stream().forEach(row -> { throw expected; })));
                assertEquals("failure", failed.statements().get(0).getExecutionOutcome());
                assertEquals(Integer.valueOf(1), failed.statements().get(0).getResultCount());
            }
            assertEquals(logging ? 3 : 0, fixture.sql.size());
            assertTrue(fixture.context.getTraceChain().isEmpty());
        }
    }

    @Test public void derivedRelationCursorPreservesOperationAndLocalCommentWithLoggingOnAndOff() throws Exception {
        for (boolean logging : List.of(false, true)) {
            var fixture = new Fixture(logging);
            var root = new DefaultQueryRequest(fixture.documents().intent("load documents", "render line stream"));
            var child = root.derive(fixture.lines().where("document", Operator.EQUAL, 100L)
                    .intent("stream selected lines", null), QueryOperation.nativeMethod(
                            QueryOperation.Kind.RELATION_SELECT, "selectLinesWith", null, "lines"));
            try (var cursor = fixture.provider.<TraceLine>queryForCursor(fixture.context, child)) {
                assertEquals(2, cursor.stream().toList().size());
                assertEquals(1, cursor.statements().size());
                var entry = cursor.statements().get(0);
                assertEquals(List.of("load documents", "selectLinesWith(...)", "stream selected lines"), businessComments(entry));
                assertEquals("render line stream", entry.getPurpose());
                assertEquals("success", entry.getExecutionOutcome());
                assertFalse(entry.getTracePath().stream().anyMatch(node -> node.getKind() == TraceKind.RELATION));
            }
            assertEquals(logging ? 1 : 0, fixture.sql.size());
            assertTrue(fixture.context.getTraceChain().isEmpty());
        }
    }
}

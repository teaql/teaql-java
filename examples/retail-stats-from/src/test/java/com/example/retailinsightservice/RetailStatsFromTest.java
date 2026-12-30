package com.example.retailinsightservice;

import com.example.retailinsightservice.retailstore.RetailStore;
import io.teaql.core.meta.SimpleEntityMetaFactory;
import io.teaql.core.sql.portable.IdSpaceIdGenerator;
import io.teaql.core.sqlite.SqliteDataServiceExecutor;
import io.teaql.provider.jdbc.JdbcSqlExecutor;
import io.teaql.runtime.DefaultUserContext;
import io.teaql.runtime.TeaQLRuntime;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.sqlite.SQLiteDataSource;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.Assert.*;

public class RetailStatsFromTest {
    @Rule public TemporaryFolder files = new TemporaryFolder();

    private static final class Context extends DefaultUserContext implements RetailInsightServiceUserContext {
        Context(TeaQLRuntime runtime) { super(runtime); }
    }

    @Test public void independentGroupsForEachStore() throws Exception {
        var db = new SQLiteDataSource();
        db.setUrl("jdbc:sqlite:" + files.newFile("orders.db").getAbsolutePath());
        var sql = new JdbcSqlExecutor(db);
        var provider = new SqliteDataServiceExecutor("sqlite", sql, db);
        var ids = new IdSpaceIdGenerator(new WorkspaceTeaQLDatabase(sql, db));
        try (var runtime = TeaQLRuntime.builder().metadata(new SimpleEntityMetaFactory())
                .dataService("default", provider).dataService("sqlite", provider)
                .idGenerationService(ids).executionLogging(false).build()
                .install(GeneratedRuntimeModule.module())) {
            var context = new Context(runtime);
            context.ensureSchema();
            RetailSeed.seed(context);
            var rows = NestedStoreDashboard.load(context, YearMonth.of(2026, 10), "CNY");
            var stores = new HashMap<String, RetailStore>();
            for (var store : rows) {
                assertNull(stores.put(E.retailStore(store).getStoreCode().eval(), store));
            }
            assertEquals(Set.of("E1", "E2", "E3"), stores.keySet());
            var first = stores.get("E1");
            var second = stores.get("E2");
            check(first, "byStatus", "order_status", "status", "DRAFT:1:10000", "PAID:1:20000");
            check(first, "byChannel", "sales_channel", "channel", "ONLINE:1:20000");
            check(first, "byMember", "member_account", "member", "A:1:20000");
            check(first, "byDay", null, "day", "2026-10-02:1:20000");
            check(second, "byStatus", "order_status", "status", "PAID:2:120000");
            check(second, "byChannel", "sales_channel", "channel", "ONLINE:1:30000", "COUNTER:1:90000");
            check(second, "byMember", "member_account", "member", "B:1:30000", "A:1:90000");
            check(second, "byDay", null, "day", "2026-10-03:1:30000", "2026-10-04:1:90000");
            for (String alias : List.of("byStatus", "byChannel", "byMember", "byDay")) {
                assertFalse(stores.get("E3").hasDynamicProperty(alias));
            }
            System.out.println("PASS Java statsFrom: 3 stores, 4 breakdowns, 12 groups");
        }
    }

    // Compare every group independently. A swapped channel amount must fail even if the sum is unchanged.
    private static void check(RetailStore store, String alias, String relation, String key, String... expected) {
        var rows = (List<?>) store.getDynamicProperty(alias);
        assertEquals(alias, expected.length, rows.size());
        var actual = new java.util.TreeSet<String>();
        for (Object entry : rows) {
            var row = (Map<?, ?>) entry;
            var group = relation == null ? row : (Map<?, ?>) row.get(relation);
            String bucket = group.get(key) + ":" + integer(row.get("orders")) + ":" + integer(row.get("amount"));
            assertTrue("Duplicate group", actual.add(bucket));
        }
        assertEquals(alias, Set.of(expected), actual);
        System.out.println(E.retailStore(store).getStoreCode().eval() + " " + alias + " " + actual);
    }

    private static long integer(Object value) {
        return new BigDecimal(value.toString()).longValueExact();
    }
}

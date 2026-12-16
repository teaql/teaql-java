package io.teaql.sqlite;

import io.teaql.core.sqlite.SqliteDataServiceExecutor;
import io.teaql.provider.jdbc.JdbcSqlExecutor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.Test;
import org.sqlite.SQLiteDataSource;
import static org.junit.Assert.*;

/** A separate receiver process must not need ensureSchema to install connection codecs. */
public class SqliteColdDecimalConnectionTest {
    @Test public void freshPhysicalConnectionsHaveExactDecimalWithoutSchemaOrSeeding() throws Exception {
        Path directory = Files.createDirectories(Path.of("target", "cold-decimal-fixtures"));
        Path database = Files.createTempFile(directory, "cold-decimal-", ".sqlite");
        AtomicInteger connections = new AtomicInteger();
        SQLiteDataSource dataSource = new SQLiteDataSource() {
            @Override public Connection getConnection() throws SQLException {
                connections.incrementAndGet();
                return super.getConnection();
            }
        };
        dataSource.setUrl("jdbc:sqlite:" + database.toAbsolutePath());
        JdbcSqlExecutor sql = new JdbcSqlExecutor(dataSource);
        new SqliteDataServiceExecutor("sqlite", sql, dataSource);
        assertEquals(0L, ((Number)sql.queryForList(
                "SELECT count(*) AS n FROM sqlite_master WHERE type='table'", new Object[0]).get(0).get("n")).longValue());
        assertEquals(1L, ((Number)sql.queryForList(
                "SELECT teaql_decimal_valid(?) AS valid", new Object[] {"1.2500000"}).get(0).get("valid")).longValue());
        sql.execute("CREATE TABLE cold_decimal(value DECIMAL_TEXT(19,7) COLLATE TEAQL_DECIMAL "
                + "CHECK(value IS NULL OR teaql_decimal_valid(value)))");
        sql.update("INSERT INTO cold_decimal(value) VALUES(?)", new Object[] {"1.2500000"});
        assertEquals("1.2500000", sql.queryForList("SELECT value FROM cold_decimal", new Object[0]).get(0).get("value"));
        sql.update("UPDATE cold_decimal SET value=?", new Object[] {"2.0000000"});
        assertEquals("2.0000000", sql.queryForList("SELECT teaql_decimal_sum(value) AS total FROM cold_decimal",
                new Object[0]).get(0).get("total"));
        assertEquals(1L, ((Number)sql.queryForList("SELECT '10' > '2' COLLATE TEAQL_DECIMAL AS ordered",
                new Object[0]).get(0).get("ordered")).longValue());
        assertThrows(RuntimeException.class, () -> sql.update("UPDATE cold_decimal SET value=?", new Object[] {"1e3"}));
        assertEquals("2.0000000", sql.queryForList("SELECT value FROM cold_decimal", new Object[0]).get(0).get("value"));
        assertTrue("Each operation uses a fresh physical connection", connections.get() >= 9);
        // The task's build runner retains this fixture before disposable build cleanup.
    }
}

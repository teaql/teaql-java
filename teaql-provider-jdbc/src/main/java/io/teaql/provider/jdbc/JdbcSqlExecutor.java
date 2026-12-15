package io.teaql.provider.jdbc;

import io.teaql.core.TransactionOutcomeUnknownException;
import io.teaql.dataservice.sql.SqlExecutionAdapter;
import io.teaql.dataservice.sql.SqlRowMapper;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.logging.Logger;

public class JdbcSqlExecutor implements SqlExecutionAdapter {

    private static final Logger LOG = Logger.getLogger(JdbcSqlExecutor.class.getName());
    // Cap SQLite plain-text materialization before expanding exponent-form
    // BigDecimal inputs. Model precision/scale checks remain separate.
    private static final long MAX_SQLITE_DECIMAL_TEXT_LENGTH = 1_000_000L;

    private final DataSource dataSource;
    private Predicate<SQLException> confirmedCommitRejection = failure -> false;
    private volatile boolean ordinaryMutationsReadOnly;
    // A held view retains only this token, not the executor, connection or DataSource.
    private final Object storageIdentity = new Object();
    private final ThreadLocal<Connection> transactionConnection = new ThreadLocal<>();
    private final ThreadLocal<TransactionCompletion> transactionCompletion = new ThreadLocal<>();
    private static final class TransactionCompletion {
        final List<Runnable> commits = new ArrayList<>(), rollbacks = new ArrayList<>(), unknown = new ArrayList<>();
        boolean rollbackOnly;
    }
    private final List<Consumer<Connection>> connectionInitializers = new CopyOnWriteArrayList<>();

    public JdbcSqlExecutor(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @io.teaql.core.FrameworkInternal("Dialect-owned classification of a definitive physical commit rejection")
    public void setConfirmedCommitRejection(Predicate<SQLException> classifier) {
        confirmedCommitRejection = java.util.Objects.requireNonNull(classifier);
    }

    @Override
    public Object storageIdentity() { return storageIdentity; }

    @Override public void restrictOrdinaryMutations() { ordinaryMutationsReadOnly = true; }

    @Override public void requireOrdinaryMutationAllowed() {
        if (ordinaryMutationsReadOnly) throw new io.teaql.core.TeaQLRuntimeException(
                "READ_ONLY_TARGET: ordinary mutations are disabled on this replication target");
    }

    public JdbcSqlExecutor addConnectionInitializer(Consumer<Connection> initializer) {
        connectionInitializers.add(initializer);
        return this;
    }

    private Connection openConnection() throws SQLException {
        Connection connection = dataSource.getConnection();
        try {
            for (Consumer<Connection> initializer : connectionInitializers) initializer.accept(connection);
            return connection;
        } catch (RuntimeException exception) {
            try { connection.close(); } catch (SQLException ignored) { }
            throw exception;
        }
    }

    @Override
    public <T> List<T> query(String sql, Map<String, Object> params, SqlRowMapper<T> rowMapper) {
        // Simple placeholder for named parameters translation and execution
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public <T> Stream<T> queryForStream(String sql, Map<String, Object> params, SqlRowMapper<T> rowMapper) {
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public Stream<Map<String, Object>> queryForStream(String sql, Object[] params) {
        return streamQuery(sql, params, rows -> {
            String[] columnLabels = columnLabels(rows);
            JdbcColumnRow.Layout layout = new JdbcColumnRow.Layout(columnLabels);
            return () -> readColumnRow(rows, layout, columnLabels.length);
        });
    }

    @Override public boolean supportsCompiledStreamMapping() { return true; }

    @Override
    public <T extends io.teaql.core.Entity> Stream<T> queryForStream(
            String sql, Object[] params, io.teaql.core.CompiledRowMapper<T> mapper) {
        return streamQuery(sql, params, rows -> {
            io.teaql.core.DataRow row = new JdbcDataRow(rows);
            return () -> mapper.map(row);
        });
    }

    @FunctionalInterface private interface RowReader<T> { T read() throws SQLException; }
    @FunctionalInterface private interface RowReaderFactory<T> { RowReader<T> create(ResultSet rows) throws SQLException; }

    private <T> Stream<T> streamQuery(String sql, Object[] params, RowReaderFactory<T> factory) {
        StreamResources resources = new StreamResources();
        try {
            Connection connection = resources.connection = openConnection();
            PreparedStatement ps = resources.statement = connection.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
            ps.setFetchSize(200);
            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    bind(ps, i + 1, params[i]);
                }
            }
            ResultSet rs = resources.resultSet = ps.executeQuery();
            RowReader<T> reader = factory.create(rs);
            java.util.Iterator<T> iterator = new java.util.Iterator<>() {
                private boolean ready;
                private boolean hasNext;

                @Override
                public boolean hasNext() {
                    if (!ready) {
                        try {
                            hasNext = rs.next();
                            ready = true;
                        } catch (SQLException e) {
                            resources.close();
                            throw new RuntimeException(e);
                        }
                    }
                    if (!hasNext) resources.close();
                    return hasNext;
                }

                @Override
                public T next() {
                    if (!hasNext()) throw new java.util.NoSuchElementException();
                    ready = false;
                    try {
                        return reader.read();
                    } catch (SQLException e) {
                        resources.close();
                        throw new RuntimeException(e);
                    } catch (RuntimeException | Error failure) {
                        resources.close();
                        throw failure;
                    }
                }
            };
            return java.util.stream.StreamSupport.stream(java.util.Spliterators.spliteratorUnknownSize(iterator, java.util.Spliterator.ORDERED), false)
                    .onClose(resources::close);
        } catch (SQLException e) {
            resources.close();
            throw new RuntimeException("JDBC streaming query failed", e);
        } catch (RuntimeException | Error failure) {
            resources.close();
            throw failure;
        }
    }

    private static final class StreamResources {
        private Connection connection;
        private PreparedStatement statement;
        private ResultSet resultSet;
        private boolean closed;

        private void close() {
            if (closed) return;
            closed = true;
            // Retain the adapter's existing best-effort cleanup policy, including partially acquired resources.
            try { if (resultSet != null) resultSet.close(); } catch (SQLException ignored) { }
            try { if (statement != null) statement.close(); } catch (SQLException ignored) { }
            try { if (connection != null) connection.close(); } catch (SQLException ignored) { }
        }
    }

    @Override
    public List<Map<String, Object>> queryForList(String sql, Map<String, Object> params) {
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public List<Map<String, Object>> queryForList(String sql, Object[] params) {
        List<Map<String, Object>> result = new ArrayList<>();
        Connection connection = null;
        boolean owned = false;
        try {
            connection = transactionConnection.get();
            if (connection == null) { connection = openConnection(); owned = true; }
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    bind(ps, i + 1, params[i]);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                String[] columnLabels = columnLabels(rs);
                JdbcColumnRow.Layout layout = new JdbcColumnRow.Layout(columnLabels);
                while (rs.next()) {
                    result.add(readColumnRow(rs, layout, columnLabels.length));
                }
            }
                return result;
            }
        } catch (SQLException e) {
            markTransactionRollbackOnly();
            throw new RuntimeException("JDBC query failed for parameterized SQL: " + sql, e);
        } catch (RuntimeException | Error failure) {
            markTransactionRollbackOnly();
            throw failure;
        } finally {
            if (owned && connection != null) try { connection.close(); } catch (SQLException ignored) { }
        }
    }

    @Override
    public <T extends io.teaql.core.Entity> List<T> query(
            String sql, Object[] params, io.teaql.core.CompiledRowMapper<T> rowMapper) {
        List<T> result = new ArrayList<>();
        Connection connection = null;
        boolean owned = false;
        try {
            connection = transactionConnection.get();
            if (connection == null) { connection = openConnection(); owned = true; }
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                if (params != null) {
                    for (int i = 0; i < params.length; i++) bind(statement, i + 1, params[i]);
                }
                try (ResultSet rows = statement.executeQuery()) {
                    io.teaql.core.DataRow dataRow = new JdbcDataRow(rows);
                    while (rows.next()) result.add(rowMapper.map(dataRow));
                }
            }
            return result;
        } catch (SQLException exception) {
            markTransactionRollbackOnly();
            throw new RuntimeException("JDBC typed query failed for parameterized SQL: " + sql, exception);
        } catch (RuntimeException | Error failure) {
            markTransactionRollbackOnly();
            throw failure;
        } finally {
            if (owned && connection != null) try { connection.close(); } catch (SQLException ignored) { }
        }
    }

    private record JdbcDataRow(ResultSet resultSet) implements io.teaql.core.DataRow {
        @Override
        public Object get(int columnIndex) {
            try {
                return finiteColumn(resultSet, columnIndex);
            } catch (SQLException exception) {
                throw new RuntimeException("Failed to read JDBC column " + columnIndex, exception);
            }
        }

        @Override
        public <V> V get(int columnIndex, Class<V> type) {
            try {
                Object value = finiteConversion(resultSet.getObject(columnIndex));
                return convertColumn(type, value);
            } catch (SQLException exception) {
                throw new RuntimeException("Failed to read JDBC column " + columnIndex + " as "
                        + type.getName(), exception);
            } catch (ArithmeticException | IllegalArgumentException invalid) {
                String label = null;
                try {
                    label = resultSet.getMetaData().getColumnLabel(columnIndex);
                } catch (SQLException ignored) { }
                // NumberFormatException messages and causes can retain private
                // text. Report the column/type, not the value or its exception.
                throw io.teaql.dataservice.sql.SqlNumericConversions.invalidColumn(columnIndex, label, type);
            }
        }

        @SuppressWarnings("unchecked")
        private static <V> V convertColumn(Class<V> type, Object value) {
            if (value == null) return null;
            // Check floating targets even when JDBC already returned the same
            // boxed type; otherwise NaN/Infinity bypass validation entirely.
            if (value instanceof Number number && (type == Float.class || type == Double.class)) {
                return (V) io.teaql.dataservice.sql.SqlNumericConversions.convert(type, number);
            }
            if (type.isInstance(value)) return (V) value;
            if (value instanceof Number number) {
                if (type == java.time.Instant.class) {
                    if (!(number instanceof Long || number instanceof Integer
                            || number instanceof Short || number instanceof Byte)) {
                        throw new IllegalArgumentException("Instant JDBC value is not an exact integer");
                    }
                    return (V) java.time.Instant.ofEpochMilli(number.longValue());
                }
                if (io.teaql.dataservice.sql.SqlNumericConversions.supports(type)) return (V) io.teaql.dataservice.sql.SqlNumericConversions.convert(type, number);
                if (type == Boolean.class) return (V) Boolean.valueOf(number.longValue() != 0);
            }
            if (type == java.time.LocalDateTime.class && value instanceof java.sql.Timestamp timestamp) {
                return (V) timestamp.toLocalDateTime();
            }
            if (type == java.time.Instant.class && value instanceof java.sql.Timestamp timestamp) {
                return (V) timestamp.toInstant();
            }
            if (type == java.time.Instant.class && value instanceof CharSequence text) {
                return (V) java.time.Instant.parse(text);
            }
            if (type == java.time.LocalDateTime.class) {
                return (V) java.time.LocalDateTime.parse(String.valueOf(value).replace(' ', 'T'));
            }
            if (type == java.time.LocalDate.class && value instanceof java.sql.Date date) {
                return (V) date.toLocalDate();
            }
            if (type == java.time.LocalDate.class && value instanceof java.sql.Timestamp timestamp) {
                return (V) timestamp.toLocalDateTime().toLocalDate();
            }
            if (type == java.time.LocalDate.class) {
                String text = String.valueOf(value);
                return (V) java.time.LocalDate.parse(text.substring(0, Math.min(10, text.length())));
            }
            if (type == java.time.LocalTime.class && value instanceof java.sql.Time time) {
                return (V) time.toLocalTime();
            }
            if (type == java.time.LocalTime.class && value instanceof java.sql.Timestamp timestamp) {
                return (V) timestamp.toLocalDateTime().toLocalTime();
            }
            if (type == java.time.LocalTime.class) {
                String text = String.valueOf(value);
                int separator = Math.max(text.indexOf('T'), text.indexOf(' '));
                return (V) java.time.LocalTime.parse(separator < 0 ? text : text.substring(separator + 1));
            }
            if (type == String.class) return (V) String.valueOf(value);
            if (type == java.math.BigDecimal.class && value instanceof CharSequence text) {
                return (V) new java.math.BigDecimal(text.toString());
            }
            throw new IllegalArgumentException("Cannot convert JDBC value " + value.getClass().getName()
                    + " to " + type.getName());
        }
    }

    private static JdbcColumnRow readColumnRow(ResultSet resultSet, JdbcColumnRow.Layout layout, int width)
            throws SQLException {
        Object[] values = new Object[width];
        for (int i = 0; i < width; i++) values[i] = finiteColumn(resultSet, i + 1);
        return new JdbcColumnRow(layout, values);
    }

    private static Object finiteColumn(ResultSet resultSet, int column) throws SQLException {
        Object value = resultSet.getObject(column);
        if (nonFiniteNumber(value))
            throw new SQLException("Non-finite JDBC numeric field " + resultSet.getMetaData().getColumnLabel(column));
        return value;
    }

    private static Object finiteConversion(Object value) {
        if (nonFiniteNumber(value))
            throw new IllegalArgumentException("JDBC numeric value is outside the finite target range");
        return value;
    }

    private static boolean nonFiniteNumber(Object value) {
        return value instanceof Double doubleValue && !Double.isFinite(doubleValue)
                || value instanceof Float floatValue && !Float.isFinite(floatValue);
    }

    private static String[] columnLabels(ResultSet resultSet) throws SQLException {
        java.sql.ResultSetMetaData metadata = resultSet.getMetaData();
        int columnCount = metadata.getColumnCount();
        String[] labels = new String[columnCount];
        for (int i = 0; i < columnCount; i++) {
            String label = metadata.getColumnLabel(i + 1);
            labels[i] = label == null ? null : label.toLowerCase(java.util.Locale.ROOT);
        }
        return labels;
    }

    @Override
    public Map<String, Object> queryForMap(String sql, Map<String, Object> params) {
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public <T> T queryForObject(String sql, Map<String, Object> params, Class<T> requiredType) {
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public void execute(String sql) {
        Connection connection = null;
        boolean owned = false;
        try {
            connection = transactionConnection.get();
            if (connection == null) { connection = openConnection(); owned = true; }
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.execute();
            }
        } catch (SQLException e) {
            markTransactionRollbackOnly();
            throw new RuntimeException(e);
        } catch (RuntimeException | Error failure) {
            markTransactionRollbackOnly();
            throw failure;
        } finally {
            if (owned && connection != null) try { connection.close(); } catch (SQLException ignored) { }
        }
    }

    @Override
    public int update(String sql, Map<String, Object> params) {
        throw new UnsupportedOperationException("Not fully implemented yet");
    }

    @Override
    public int update(String sql, Object[] params) {
        Connection connection = null;
        boolean owned = false;
        try {
            connection = transactionConnection.get();
            if (connection == null) { connection = openConnection(); owned = true; }
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                bind(ps, i + 1, params[i]);
            }
                return ps.executeUpdate();
            }
        } catch (SQLException e) {
            markTransactionRollbackOnly();
            throw new RuntimeException(e);
        } catch (RuntimeException | Error failure) {
            markTransactionRollbackOnly();
            throw failure;
        } finally {
            if (owned && connection != null) try { connection.close(); } catch (SQLException ignored) { }
        }
    }

    @Override
    public int[] batchUpdate(String sql, List<Object[]> paramsList) {
        Connection connection = null;
        boolean owned = false;
        try {
            connection = transactionConnection.get();
            if (connection == null) { connection = openConnection(); owned = true; }
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Object[] params : paramsList) {
                for (int i = 0; i < params.length; i++) {
                    bind(ps, i + 1, params[i]);
                }
                ps.addBatch();
            }
                return ps.executeBatch();
            }
        } catch (SQLException e) {
            markTransactionRollbackOnly();
            throw new RuntimeException(e);
        } catch (RuntimeException | Error failure) {
            markTransactionRollbackOnly();
            throw failure;
        } finally {
            if (owned && connection != null) try { connection.close(); } catch (SQLException ignored) { }
        }
    }

    @Override
    public void executeInTransaction(Runnable action) {
        if (transactionConnection.get() != null) {
            try {
                action.run();
            } catch (RuntimeException | Error failure) {
                // The nested action shares the outer JDBC transaction. Without a
                // savepoint, its partial writes cannot be committed safely even if
                // application code catches the exception before the outer returns.
                transactionCompletion.get().rollbackOnly = true;
                throw failure;
            }
            return;
        }
        var completion = new TransactionCompletion();
        Throwable failure = null;
        Connection connection;
        try {
            connection = openConnection();
        } catch (SQLException openFailure) {
            throw new RuntimeException("JDBC transaction failed", openFailure);
        }
        boolean committed = false;
        boolean outcomeUnknown = false;
        boolean rollbackUnconfirmed = false;
        try {
            boolean autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);
            transactionConnection.set(connection);
            transactionCompletion.set(completion);
            try {
                try {
                    action.run();
                    if (completion.rollbackOnly) {
                        throw new IllegalStateException(
                                "JDBC transaction is rollback-only after a failed operation");
                    }
                } catch (RuntimeException | Error actionFailure) {
                    try {
                        connection.rollback();
                    } catch (SQLException | RuntimeException | Error rollbackFailure) {
                        outcomeUnknown = true;
                        rollbackUnconfirmed = true;
                        warnTransactionCleanup("rollback after failed action", false, true);
                        if (actionFailure instanceof Error) {
                            // The graph runtime must fence the ledger before
                            // rethrowing the original Error. A suppressed marker
                            // is unreliable because Error may disable suppression.
                            throw new TransactionOutcomeUnknownException((Error) actionFailure);
                        }
                        if (rollbackFailure instanceof Error) {
                            throw new TransactionOutcomeUnknownException((Error) rollbackFailure);
                        }
                        throw new TransactionOutcomeUnknownException();
                    }
                    throw actionFailure;
                }
                try {
                    connection.commit();
                    committed = true;
                } catch (SQLException | RuntimeException | Error commitFailure) {
                    // The database may have committed before the driver lost the
                    // acknowledgement. Conversely, restoring autoCommit without a
                    // rollback can commit a transaction the driver never attempted.
                    outcomeUnknown = !isConfirmedCommitRejection(commitFailure);
                    try {
                        connection.rollback();
                    } catch (SQLException | RuntimeException | Error rollbackFailure) {
                        outcomeUnknown = true;
                        rollbackUnconfirmed = true;
                        warnTransactionCleanup("rollback after unsuccessful commit", false, true);
                    }
                    if (!outcomeUnknown) throw commitFailure;
                    warnTransactionCleanup("commit confirmation", false, true);
                    throw commitFailure instanceof Error
                            ? new TransactionOutcomeUnknownException((Error) commitFailure)
                            : new TransactionOutcomeUnknownException();
                }
            } finally {
                transactionConnection.remove();
                transactionCompletion.remove();
                // A confirmed rollback leaves no pending write to commit. If
                // rollback itself failed, changing autoCommit could commit it.
                if (!rollbackUnconfirmed) {
                    try {
                        connection.setAutoCommit(autoCommit);
                    } catch (SQLException | RuntimeException | Error cleanupFailure) {
                        // A successful commit is already durable. A cleanup error
                        // must not make the caller replay that business mutation.
                        warnTransactionCleanup("autoCommit restoration", committed, outcomeUnknown);
                    }
                }
            }
        } catch (RuntimeException | Error | SQLException transactionFailure) {
            failure = transactionFailure;
        } finally {
            disposeConnection(rollbackUnconfirmed, connection, committed, outcomeUnknown);
        }
        // Never deliver audit while a connection is still marked active. A sink
        // failure after successful commit must not manufacture a rollback.
        var callbacks = committed ? completion.commits : outcomeUnknown ? completion.unknown : completion.rollbacks;
        for (int index = 0; index < callbacks.size(); index++) {
            int selected = committed ? index : callbacks.size() - 1 - index;
            try { callbacks.get(selected).run(); }
            catch (RuntimeException | Error error) {
                failure = combineFailures(failure, error);
            }
        }
        if (failure instanceof Error error) throw error;
        if (failure instanceof RuntimeException error) throw error;
        if (failure != null) throw new RuntimeException("JDBC transaction failed", failure);
    }

    private void disposeConnection(
            boolean rollbackUnconfirmed,
            Connection connection,
            boolean committed,
            boolean outcomeUnknown) {
        if (rollbackUnconfirmed) {
            // JDBC leaves close() with an active transaction implementation-defined.
            // A pool may even commit when close() returns the connection, so never
            // return an unconfirmed transaction to it. A one-shot rollback fault
            // can recover on retry, allowing a confirmed rollback before close.
            boolean rollbackConfirmed = false;
            try {
                connection.rollback();
                rollbackConfirmed = true;
            } catch (SQLException | RuntimeException | Error cleanupFailure) {
                warnTransactionCleanup("rollback retry before connection disposal", committed, outcomeUnknown);
            }
            if (rollbackConfirmed) {
                try {
                    connection.close();
                } catch (SQLException | RuntimeException | Error cleanupFailure) {
                    warnTransactionCleanup("connection close after confirmed rollback", committed, outcomeUnknown);
                }
                return;
            }
            try {
                connection.abort(Runnable::run);
                // Some drivers incorrectly implement abort() as a no-op.
                if (!connection.isClosed()) {
                    warnTransactionCleanup("connection abort completion", committed, outcomeUnknown);
                }
            } catch (SQLException | RuntimeException | Error cleanupFailure) {
                // Do not fall back to close(): correctness takes precedence
                // over reclaiming a still-active transaction.
                warnTransactionCleanup("connection abort", committed, outcomeUnknown);
            }
            return;
        }
        try {
            connection.close();
        } catch (SQLException | RuntimeException | Error cleanupFailure) {
            warnTransactionCleanup("connection close", committed, outcomeUnknown);
        }
    }

    private static Throwable combineFailures(Throwable failure, Throwable next) {
        if (failure == null) return next;
        if (failure != next) failure.addSuppressed(next);
        return failure;
    }

    private boolean isConfirmedCommitRejection(Throwable failure) {
        if (!(failure instanceof SQLException sqlFailure)) return false;
        try {
            return confirmedCommitRejection.test(sqlFailure);
        } catch (RuntimeException | Error classifierFailure) {
            return false;
        }
    }

    private static void warnTransactionCleanup(String operation, boolean committed, boolean outcomeUnknown) {
        try {
            String state = committed ? "committed" : outcomeUnknown ? "outcome unknown" : "unsuccessful";
            LOG.warning("JDBC transaction " + state + "; " + operation + " failed");
        } catch (RuntimeException | Error ignored) {
            // A user-installed logging handler must not turn a committed write
            // back into an apparently retryable transaction failure, even if it
            // throws an Error with suppressed diagnostics disabled.
        }
    }

    private void markTransactionRollbackOnly() {
        // A failed statement, mapper or adapter operation may have left earlier
        // writes in the shared transaction. Without a savepoint, catching the
        // failure cannot make the transaction safe to commit.
        var completion = transactionCompletion.get();
        if (completion != null) completion.rollbackOnly = true;
    }

    @Override public boolean hasActiveTransaction() { return transactionConnection.get() != null; }

    @Override public <T> T withoutActiveTransaction(java.util.function.Supplier<T> work) {
        Connection connection = transactionConnection.get();
        if (connection == null) return work.get();
        var completion = transactionCompletion.get();
        transactionConnection.remove();
        transactionCompletion.remove();
        try { return work.get(); }
        finally {
            transactionConnection.set(connection);
            transactionCompletion.set(completion);
        }
    }

    @Override public boolean registerTransactionSynchronization(Runnable committed, Runnable rolledBack) {
        return registerTransactionSynchronization(committed, rolledBack, () -> {});
    }

    @Override public boolean registerTransactionSynchronization(Runnable committed, Runnable rolledBack, Runnable unknown) {
        var completion = transactionCompletion.get();
        if (completion == null) return false;
        completion.commits.add(java.util.Objects.requireNonNull(committed));
        completion.rollbacks.add(java.util.Objects.requireNonNull(rolledBack));
        completion.unknown.add(java.util.Objects.requireNonNull(unknown));
        return true;
    }

    static void bind(PreparedStatement statement, int index, Object value) throws SQLException {
        if (value == null) {
            // Let the driver infer the target column type. DB2 rejects the
            // generic JDBC type code Types.NULL (0), while setObject(null)
            // preserves SQL NULL and uses prepared-statement metadata.
            statement.setObject(index, null);
            return;
        }
        if (value instanceof Long number) {
            statement.setLong(index, number);
            return;
        }
        if (value instanceof Integer number) {
            statement.setInt(index, number);
            return;
        }
        if (value instanceof Short number) {
            statement.setShort(index, number);
            return;
        }
        if (value instanceof Byte number) {
            statement.setByte(index, number);
            return;
        }
        if (value instanceof java.math.BigDecimal number) {
            // SQLite's exact Decimal columns require canonical plain text. The
            // driver binds exponent-form BigDecimal values (for example 1E-7)
            // as exponent text, which the column CHECK correctly rejects.
            // Keep native numeric binding for the other JDBC providers.
            if (isSqlite(statement)) {
                long precision = number.precision();
                long scale = number.scale();
                long plainLength = scale <= 0
                        ? precision - scale
                        : Math.max(precision, scale + 1) + 1;
                if (number.signum() < 0) plainLength++;
                if (plainLength > MAX_SQLITE_DECIMAL_TEXT_LENGTH) {
                    throw new SQLException("SQLite Decimal plain-text representation exceeds safe length");
                }
                statement.setString(index, number.toPlainString());
                return;
            }
            statement.setBigDecimal(index, number);
            return;
        }
        if (value instanceof Double number) {
            if (!Double.isFinite(number)) throw new SQLException("Non-finite JDBC floating-point parameter " + index);
            statement.setDouble(index, number);
            return;
        }
        if (value instanceof Float number) {
            if (!Float.isFinite(number)) throw new SQLException("Non-finite JDBC floating-point parameter " + index);
            statement.setFloat(index, number);
            return;
        }
        if (value instanceof Boolean booleanValue) {
            statement.setBoolean(index, booleanValue);
            return;
        }
        if (value instanceof String text) {
            statement.setString(index, text);
            return;
        }
        if (value instanceof java.time.LocalDate date) {
            if (isSqlite(statement)) {
                statement.setString(index, date.toString());
                return;
            }
            statement.setDate(index, java.sql.Date.valueOf(date));
            return;
        }
        if (value instanceof java.time.LocalDateTime dateTime) {
            if (isSqlite(statement)) {
                statement.setString(index, io.teaql.core.utils.LocalDateTimeUtil.formatSql(dateTime));
                return;
            }
            statement.setTimestamp(index, java.sql.Timestamp.valueOf(dateTime));
            return;
        }
        if (value instanceof java.time.Instant instant && isSqlite(statement)) {
            if (instant.getNano() % 1_000_000 != 0) {
                throw new SQLException("Instant has precision finer than milliseconds");
            }
            try { statement.setLong(index, instant.toEpochMilli()); }
            catch (ArithmeticException overflow) {
                throw new SQLException("Instant exceeds epoch-millisecond range", overflow);
            }
            return;
        }
        if (value instanceof java.time.LocalTime time) {
            if (isSqlite(statement)) {
                statement.setString(index, time.toString());
                return;
            }
            statement.setTime(index, java.sql.Time.valueOf(time));
            return;
        }
        statement.setObject(index, value);
    }

    private static boolean isSqlite(PreparedStatement statement) throws SQLException {
        String productName = statement.getConnection().getMetaData().getDatabaseProductName();
        return productName != null && productName.toLowerCase(java.util.Locale.ROOT).contains("sqlite");
    }
}

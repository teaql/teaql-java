package io.teaql.dataservice.sql;

import io.teaql.core.ExecutionMetadata;
import io.teaql.core.UserContext;
import java.util.Spliterator;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/** Package-private cursor lifecycle. Does not make Stream safe for concurrent consumers. */
final class SqlDiagnosticStream<T> implements Spliterator<T> {
    private final UserContext context;
    private final Stream<T> source;
    private final ExecutionMetadata metadata;
    private final long start;
    private final io.teaql.core.sql.portable.SqlLogBindings bindings;
    private final boolean logging;
    private final io.teaql.core.SqlStatementObservation observation;
    private Spliterator<T> rows;
    private boolean done;
    private long delivered;

    private SqlDiagnosticStream(UserContext context, Stream<T> source, ExecutionMetadata metadata, long start,
            io.teaql.core.sql.portable.SqlLogBindings bindings, boolean logging,
            io.teaql.core.SqlStatementObservation observation) {
        this.context = context;
        this.source = source;
        this.metadata = metadata;
        this.start = start;
        this.bindings = bindings;
        this.logging = logging;
        this.observation = observation;
    }

    static <T> Stream<T> wrap(UserContext context, Stream<T> source, ExecutionMetadata metadata, long start,
            io.teaql.core.sql.portable.SqlLogBindings bindings, boolean logging,
            io.teaql.core.SqlStatementObservation observation) {
        var cursor = new SqlDiagnosticStream<>(context, source, metadata, start, bindings, logging, observation);
        try (var activation = observation.activate()) {
            cursor.rows = source.spliterator();
        } catch (RuntimeException | Error failure) {
            cursor.finish(outcome(failure), failure);
            throw failure;
        }
        return StreamSupport.stream(cursor, false).onClose(() -> cursor.finish("cancelled", null));
    }

    @Override public boolean tryAdvance(Consumer<? super T> action) {
        if (done) return false;
        try (var activation = observation.activate()) {
            boolean more = rows.tryAdvance(row -> {
                // Count rows handed to the caller, not prefetched rows or rows successfully processed.
                delivered++;
                action.accept(row);
            });
            if (!more) finish("success", null);
            return more;
        } catch (RuntimeException | Error failure) {
            finish(outcome(failure), failure);
            throw failure;
        }
    }

    private void finish(String outcome, Throwable original) {
        if (done) return;
        done = true;
        Throwable failure = original;
        try {
            source.close();
        } catch (RuntimeException | Error closeFailure) {
            if (failure == null) outcome = outcome(closeFailure);
            failure = combineFailures(failure, closeFailure);
        }
        Throwable executionFailure = failure;
        if (metadata != null) {
            metadata.setElapsedUs((System.nanoTime() - start) / 1000);
            metadata.setExecutionOutcome(outcome);
            metadata.setResultCount(delivered <= Integer.MAX_VALUE ? (int) delivered : null);
            metadata.setResultSummary("Cursor " + outcome + "; delivered " + delivered + " rows");
            try {
                bindings.recordStatement(metadata);
                if (logging || metadata.getSqlExecutionCorrelation() != null) context.recordExecutionMetadata(metadata);
            } catch (RuntimeException | Error sinkFailure) {
                if (failure == null) failure = sinkFailure;
            }
        }
        completeObservation(executionFailure, outcome);
        // The original traversal exception is rethrown by the caller of finish.
        if (original == null) {
            if (failure instanceof RuntimeException runtimeFailure) throw runtimeFailure;
            if (failure instanceof Error fatal) throw fatal;
        }
    }

    private static Throwable combineFailures(Throwable failure, Throwable next) {
        if (failure == null) return next;
        if (failure != next) failure.addSuppressed(next);
        return failure;
    }

    private void completeObservation(Throwable executionFailure, String outcome) {
        if (executionFailure != null) {
            observation.failure(executionFailure);
            return;
        }
        if ("cancelled".equals(outcome)) {
            observation.failure(new CancellationException());
            return;
        }
        observation.success();
    }

    private static String outcome(Throwable failure) {
        return failure instanceof CancellationException ? "cancelled" : "failure";
    }

    @Override public Spliterator<T> trySplit() { return null; }
    @Override public long estimateSize() { return Long.MAX_VALUE; }
    // No SIZED: count() must traverse rather than elide resource cleanup and diagnostics.
    @Override public int characteristics() { return ORDERED; }
}

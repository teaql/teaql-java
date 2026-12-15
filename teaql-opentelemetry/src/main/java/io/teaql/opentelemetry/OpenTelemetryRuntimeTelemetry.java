package io.teaql.opentelemetry;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.common.AttributesBuilder;
import io.opentelemetry.api.metrics.DoubleHistogram;
import io.opentelemetry.api.metrics.LongCounter;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.logs.Severity;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.SpanContext;
import io.opentelemetry.api.trace.TraceFlags;
import io.opentelemetry.api.trace.TraceState;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.context.Context;
import io.opentelemetry.context.propagation.ContextPropagators;
import io.opentelemetry.context.propagation.TextMapGetter;
import io.opentelemetry.context.propagation.TextMapSetter;
import io.teaql.runtime.RuntimeTelemetry;
import java.util.Map;

/** OpenTelemetry bridge backed by application-owned Tracer and Meter providers. */
public final class OpenTelemetryRuntimeTelemetry implements RuntimeTelemetry {
    private final Tracer tracer;
    private final DoubleHistogram duration;
    private final LongCounter operations;
    private final Logger logger;
    private final Runnable flush;
    private final Runnable shutdown;
    private final ContextPropagators propagators;

    private static final TextMapSetter<Map<String, String>> SETTER = Map::put;
    private static final TextMapGetter<Map<String, String>> GETTER =
            new TextMapGetter<>() {
                @Override public Iterable<String> keys(Map<String, String> carrier) {
                    return carrier.keySet();
                }

                @Override public String get(Map<String, String> carrier, String key) {
                    if (carrier == null) return null;
                    for (Map.Entry<String, String> entry : carrier.entrySet()) {
                        if (entry.getKey().equalsIgnoreCase(key)) return entry.getValue();
                    }
                    return null;
                }
            };

    public OpenTelemetryRuntimeTelemetry(Tracer tracer, Meter meter) {
        this(tracer, meter, null, () -> {}, () -> {});
    }

    public OpenTelemetryRuntimeTelemetry(Tracer tracer, Meter meter, Logger logger) {
        this(tracer, meter, logger, () -> {}, () -> {});
    }

    public OpenTelemetryRuntimeTelemetry(
            Tracer tracer, Meter meter, Runnable flush, Runnable shutdown) {
        this(tracer, meter, null, flush, shutdown);
    }

    public OpenTelemetryRuntimeTelemetry(
            Tracer tracer, Meter meter, Logger logger, Runnable flush, Runnable shutdown) {
        this(tracer, meter, logger, flush, shutdown, GlobalOpenTelemetry.getPropagators());
    }

    public OpenTelemetryRuntimeTelemetry(
            Tracer tracer, Meter meter, Logger logger, Runnable flush, Runnable shutdown,
            ContextPropagators propagators) {
        this.tracer = tracer;
        this.logger = logger;
        this.duration = meter.histogramBuilder("teaql.runtime.operation.duration")
                .setDescription("TeaQL runtime operation duration")
                .setUnit("ms")
                .build();
        this.operations = meter.counterBuilder("teaql.runtime.operation.count")
                .setDescription("Completed TeaQL runtime operations")
                .setUnit("{operation}")
                .build();
        this.flush = flush == null ? () -> {} : flush;
        this.shutdown = shutdown == null ? () -> {} : shutdown;
        this.propagators = propagators == null
                ? ContextPropagators.noop() : propagators;
    }

    @Override
    public void inject(Map<String, String> carrier) {
        propagators.getTextMapPropagator().inject(Context.current(), carrier, SETTER);
    }

    @Override
    public PropagationScope extractAndActivate(Map<String, String> carrier) {
        Context extracted = propagators.getTextMapPropagator()
                .extract(Context.current(), carrier, GETTER);
        io.opentelemetry.context.Scope scope = extracted.makeCurrent();
        return scope::close;
    }

    @Override
    public Scope start(Operation operation) {
        long startedAt = System.nanoTime();
        Span span = tracer.spanBuilder("teaql." + operation.family())
                .setAllAttributes(attributes(operation.attributes()))
                .startSpan();
        Context statementContext = Context.current().with(span);
        io.opentelemetry.context.Scope initialActivation = statementContext.makeCurrent();
        return new Scope() {
            private boolean ended;
            private io.opentelemetry.context.Scope activation = initialActivation;

            @Override public io.teaql.core.SqlExecutionCorrelation correlation() {
                var identity = span.getSpanContext();
                return identity.isValid() ? new io.teaql.core.SqlExecutionCorrelation(identity.getTraceId(), identity.getSpanId()) : null;
            }
            @Override public synchronized void detach() {
                if (activation != null) { activation.close(); activation = null; }
            }
            @Override public PropagationScope activate() {
                var scope = statementContext.makeCurrent();
                return scope::close;
            }

            @Override
            public synchronized void success(Map<String, Object> completion) {
                if (ended) return;
                applyCompletion(span, completion);
                span.setStatus(StatusCode.OK);
                finish("success");
            }

            @Override
            public synchronized void failure(Throwable error) {
                failureWithAttributes(error, Map.of());
            }

            @Override
            public synchronized void failureWithAttributes(Throwable error, Map<String, Object> completion) {
                if (ended) return;
                applyCompletion(span, completion);
                String category = RuntimeTelemetry.errorCategory(error);
                span.setAttribute("teaql.error.type",
                        error == null ? "unknown" : error.getClass().getSimpleName());
                span.setAttribute("teaql.error.category", category);
                span.setStatus(StatusCode.ERROR);
                finish("failure", category);
            }

            private void finish(String outcome) {
                finish(outcome, null);
            }

            private void finish(String outcome, String errorCategory) {
                ended = true;
                double durationMs = Math.max(0d, (System.nanoTime() - startedAt) / 1_000_000d);
                Attributes dimensions = Attributes.builder()
                        .put("teaql.operation.family", operation.family())
                        .put("teaql.operation.outcome", outcome)
                        .build();
                duration.record(durationMs, dimensions);
                operations.add(1, dimensions);
                if (logger != null) {
                    var record = logger.logRecordBuilder()
                            .setContext(statementContext)
                            .setSeverity(Severity.INFO)
                            .setSeverityText("INFO")
                            .setBody("TeaQL runtime operation completed")
                            .setAttribute("teaql.operation.family", operation.family())
                            .setAttribute("teaql.operation.name", operation.name())
                            .setAttribute("teaql.operation.outcome", outcome)
                            .setAttribute("teaql.operation.duration_ms", durationMs);
                    if (errorCategory != null) {
                        record.setAttribute("teaql.error.category", errorCategory);
                    }
                    record.emit();
                }
                detach();
                span.end();
            }
        };
    }

    @Override public boolean recordsSqlDiagnostics() { return logger != null; }

    @Override public void recordDiagnostic(Diagnostic event) {
        if (logger == null || event == null || event.correlation() == null) return;
        var identity = event.correlation();
        SpanContext span = SpanContext.create(identity.traceId(), identity.spanId(), TraceFlags.getSampled(), TraceState.getDefault());
        if (!span.isValid()) return;
        // A late active span is unrelated. The provider carried this exact identity from execution start.
        logger.logRecordBuilder().setContext(Context.root().with(Span.wrap(span)))
                .setSeverity(Severity.INFO).setSeverityText("INFO").setBody("TeaQL SQL execution")
                .setAllAttributes(attributes(event.attributes())).emit();
    }

    @Override
    public void flush() {
        flush.run();
    }

    @Override
    public void shutdown() {
        shutdown.run();
    }

    private static Attributes attributes(Map<String, Object> values) {
        AttributesBuilder builder = Attributes.builder();
        if (values != null) values.forEach((key, value) -> setAttribute(builder, key, value));
        return builder.build();
    }

    private static void setAttribute(AttributesBuilder builder, String key, Object value) {
        if (value instanceof String string) {
            builder.put(key, string);
            return;
        }
        if (value instanceof Long number) {
            builder.put(key, number);
            return;
        }
        if (value instanceof Integer number) {
            builder.put(key, number.longValue());
            return;
        }
        if (value instanceof Double number) {
            builder.put(key, number);
            return;
        }
        if (value instanceof Float number) {
            builder.put(key, number.doubleValue());
            return;
        }
        if (value instanceof Boolean bool) {
            builder.put(key, bool);
            return;
        }
        if (value instanceof Number number) builder.put(key, number.doubleValue());
    }

    private static void setAttribute(Span span, String key, Object value) {
        if (value instanceof String string) {
            span.setAttribute(key, string);
            return;
        }
        if (value instanceof Long number) {
            span.setAttribute(key, number);
            return;
        }
        if (value instanceof Integer number) {
            span.setAttribute(key, number.longValue());
            return;
        }
        if (value instanceof Double number) {
            span.setAttribute(key, number);
            return;
        }
        if (value instanceof Float number) {
            span.setAttribute(key, number.doubleValue());
            return;
        }
        if (value instanceof Boolean bool) {
            span.setAttribute(key, bool);
            return;
        }
        if (value instanceof Number number) span.setAttribute(key, number.doubleValue());
    }

    private static void applyCompletion(Span span, Map<String, Object> completion) {
        if (completion == null) return;
        completion.forEach((key, value) -> {
            if ("teaql.result.cardinality".equals(key)
                    || "teaql.cache.result".equals(key)
                    || "teaql.http.outcome".equals(key)
                    || "teaql.http.attempts".equals(key)
                    || "teaql.http.elapsed_ms".equals(key)) {
                setAttribute(span, key, value);
            }
        });
    }
}

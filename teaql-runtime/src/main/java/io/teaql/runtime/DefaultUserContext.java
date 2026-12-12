package io.teaql.runtime;

import io.teaql.core.*;
import io.teaql.core.utils.OptNullBasicTypeFromObjectGetter;
import io.teaql.core.meta.EntityDescriptor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.Function;
import io.teaql.core.businessid.BusinessClock;
import io.teaql.core.businessid.BusinessIdProfileFactory;
import io.teaql.core.businessid.BusinessIdKeyProvider;
import io.teaql.core.businessid.BusinessIdSchemaContributor;
import io.teaql.core.businessid.BusinessIdService;
import io.teaql.runtime.businessid.DefaultBusinessIdProfileFactory;
import io.teaql.runtime.businessid.SystemBusinessClock;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.RoundTripReferenceCodec;

public class DefaultUserContext implements UserContext, OptNullBasicTypeFromObjectGetter<String>, Cloneable {

    private final TeaQLRuntime runtime;
    private final RuntimeLogger runtimeLogger;
    private Map<String, Object> storage = new ConcurrentHashMap<>();
    private List<TraceNode> traceChain = new ArrayList<>();
    private ContextTransaction transaction;

    public DefaultUserContext(TeaQLRuntime runtime) {
        this.runtime = runtime;
        this.runtimeLogger = runtime == null ? RuntimeLogger.defaultLogger() : runtime.getLogger();
        // Prepare immutable classpath resources during composition, not during error rendering.
        io.teaql.core.i18n.CheckerMessageCatalog.builtin();
        io.teaql.core.checker.CheckerPresentation.Model.empty();
        io.teaql.core.i18n.I18nCatalog.builtin();
    }

    public TeaQLRuntime getRuntime() {
        return runtime;
    }

    /** Trusted bootstrap installation; never bind a provider from request data. */
    public DefaultUserContext withSecretProvider(io.teaql.core.secret.SecretProvider provider) {
        if (provider == null) throw new IllegalArgumentException("provider must not be null");
        putAttribute(io.teaql.core.secret.SecretProvider.class.getName(), provider);
        return this;
    }

    @Override
    public <T> T transaction(Function<UserContext, T> work) {
        return runtime.transaction(this, java.util.Objects.requireNonNull(work));
    }

    ContextTransaction contextTransaction() {
        return transaction;
    }

    DefaultUserContext transactionView(ContextTransaction scope) {
        try {
            var view = (DefaultUserContext) super.clone();
            view.storage = new ConcurrentHashMap<>(storage);
            view.traceChain = new ArrayList<>(traceChain);
            view.transaction = scope;
            return view;
        } catch (CloneNotSupportedException failure) {
            throw new AssertionError(failure);
        }
    }

    @Override
    public io.teaql.core.checker.CheckerPresentation.Model checkerPresentationModel() {
        Object explicit = getAttribute(TEAQL_CHECKER_PRESENTATION_MODEL);
        if (explicit instanceof io.teaql.core.checker.CheckerPresentation.Model model) return model;
        return runtime == null ? io.teaql.core.checker.CheckerPresentation.Model.empty() : runtime.getCheckerPresentationModel();
    }

    @Override
    public <T extends Entity> T internalExecuteForOne(SearchRequest searchRequest) {
        SmartList<T> list = internalExecuteForList(searchRequest);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public <T extends Entity> SmartList<T> internalExecuteForList(SearchRequest searchRequest) {
        return runtime.internalExecuteForList(this, searchRequest);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Entity> Stream<T> internalExecuteForStream(SearchRequest searchRequest) {
        return internalExecuteForStream(searchRequest, 200);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Entity> Stream<T> internalExecuteForStream(SearchRequest searchRequest, int batchSize) {
        return runtime.internalExecuteForStream(this, searchRequest);
    }

    @Override
    public <T extends Entity> AggregationResult internalAggregation(SearchRequest request) {
        return runtime.aggregation(this, request);
    }

    @Override
    public <T extends Entity> T executeForOne(ExecutableRequest<T> request) {
        SmartList<T> list = runtime.executeForList(this, request.request());
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public <T extends Entity> SmartList<T> executeForList(ExecutableRequest<T> request) {
        return runtime.executeForList(this, request.request());
    }

    @Override
    public <T extends Entity> Stream<T> executeForStream(ExecutableRequest<T> request) {
        return runtime.executeForStream(this, request.request());
    }

    @Override
    public <T extends Entity> Stream<T> executeForStream(ExecutableRequest<T> request, int enhanceBatchSize) {
        return runtime.executeForStream(this, request.request());
    }

    @Override
    public <T extends Entity> AggregationResult aggregation(ExecutableRequest<T> request) {
        return internalAggregation(request.request());
    }

    @Override
    public void saveGraph(Object items) {
        runtime.saveGraph(this, items);
    }

    @Override
    public void saveGraph(Entity entity) {
        runtime.saveGraph(this, entity);
    }

    @Override
    public void putAttribute(String key, Object value) {
        var checker = io.teaql.core.checker.internal.CheckerInvocation.current(this);
        if (checker != null && io.teaql.core.checker.internal.CheckerInvocation.isScopedAttribute(key)) {
            checker.attribute(key, value);
            return;
        }
        if (value == null) {
            storage.remove(key);
        } else {
            storage.put(key, value);
        }
    }

    @Override
    public Object getAttribute(String key) {
        var checker = io.teaql.core.checker.internal.CheckerInvocation.current(this);
        if (checker != null && io.teaql.core.checker.internal.CheckerInvocation.isScopedAttribute(key)) {
            return checker.attribute(key);
        }
        return storage.get(key);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getAttribute(String key, Class<T> clazz) {
        Object val = getAttribute(key);
        if (clazz != null && clazz.isInstance(val)) {
            return (T) val;
        }
        return null;
    }

    @Override
    public Object extension(String name) {
        return getObj(name);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T capability(Class<T> capabilityType) {
        if (capabilityType == null) {
            return null;
        }
        if (capabilityType == ObjectReferenceCodec.class) {
            return runtime == null ? null : capabilityType.cast(runtime.getObjectReferenceCodec());
        }
        Object value = getObj(capabilityType.getName());
        if (value == null && capabilityType == RuntimeTelemetry.class) {
            value = runtime == null ? RuntimeTelemetry.NOOP : runtime.getTelemetry();
        }
        if (value == null && capabilityType == RuntimeLogger.class) value = runtimeLogger;
        if (value == null && capabilityType == SchemaExecutor.class) {
            value = runtime.getSchemaExecutor();
            if (value == null) {
                value = runtime.getRegistry().resolve("default");
            }
        }
        if (value == null && capabilityType == io.teaql.core.meta.EntityMetaFactory.class) {
            value = runtime == null ? null : runtime.getMetadata();
        }
        if (value == null && capabilityType == GeneratedSchemaBootstrap.class) {
            value = runtime.getGeneratedSchemaBootstrap();
        }
        if (value == null && capabilityType == InternalIdGenerationService.class) {
            value = runtime.getIdGenerationService();
        }
        if (value == null && capabilityType == BusinessClock.class) {
            value = runtime.getBusinessClock();
        }
        if (value == null && capabilityType == BusinessIdProfileFactory.class) {
            value = new DefaultBusinessIdProfileFactory();
        }
        if (value == null && capabilityType == BusinessIdService.class) {
            value = runtime.getBusinessIdService();
        }
        if (value == null && capabilityType == BusinessIdSchemaContributor.class) {
            value = runtime.getBusinessIdSchemaContributor();
        }
        if (value == null && capabilityType == CommittedEventSchemaContributor.class) {
            value = runtime.getCommittedEventSchemaContributor();
        }
        if (value == null && capabilityType == BusinessIdKeyProvider.class) {
            value = runtime.getBusinessIdKeyProvider();
        }
        if (value == null && capabilityType == RoundTripReferenceCodec.class) {
            value = runtime.getRoundTripReferenceCodec();
        }
        if (value == null && capabilityType == io.teaql.core.storage.ObjectStorageObserver.class) {
            value = new RuntimeObjectStorageObserver(operationTelemetry());
        }
        if (value == null && capabilityType == io.teaql.core.http.HttpPropagation.class) {
            RuntimeTelemetry telemetry = runtime == null ? RuntimeTelemetry.NOOP : runtime.getTelemetry();
            value = (io.teaql.core.http.HttpPropagation)
                    carrier -> RuntimeTelemetry.injectSafely(telemetry, carrier);
        }
        if (value == null && capabilityType == io.teaql.core.http.HttpObservation.class) {
            value = new RuntimeHttpObservation(operationTelemetry());
        }
        if (value == null) {
            return null;
        }
        if (!capabilityType.isInstance(value)) {
            return null;
        }
        return (T) value;
    }

    @Override
    public void putToLocalCache(String key, Object value, int timeToLiveInSeconds) {
        observeCache("local.put", "put", () -> {
            UserContext.super.putToLocalCache(key, value, timeToLiveInSeconds);
            return null;
        }, ignored -> "stored");
    }

    @Override
    public <T> T getFromLocalCache(String key, Class<T> clazz) {
        return observeCache("local.get", "get",
                () -> UserContext.super.getFromLocalCache(key, clazz),
                value -> value == null ? "miss" : "hit");
    }

    @Override
    public void removeFromLocalCache(String key) {
        observeCache("local.remove", "remove", () -> {
            UserContext.super.removeFromLocalCache(key);
            return null;
        }, ignored -> "removed");
    }

    @Override
    public void putToRemoteCache(String key, Object value, int timeToLiveInSeconds) {
        observeCache("remote.put", "put", () -> {
            UserContext.super.putToRemoteCache(key, value, timeToLiveInSeconds);
            return null;
        }, ignored -> "stored");
    }

    @Override
    public <T> T getFromRemoteCache(String key, Class<T> clazz) {
        return observeCache("remote.get", "get",
                () -> UserContext.super.getFromRemoteCache(key, clazz),
                value -> value == null ? "miss" : "hit");
    }

    @Override
    public void removeFromRemoteCache(String key) {
        observeCache("remote.remove", "remove", () -> {
            UserContext.super.removeFromRemoteCache(key);
            return null;
        }, ignored -> "removed");
    }

    private RuntimeTelemetry operationTelemetry() {
        return runtime == null ? new RuntimeLoggingTelemetry(RuntimeTelemetry.NOOP, runtimeLogger) : runtime.getOperationTelemetry();
    }

    private <T> T observeCache(String name, String operation, Supplier<T> work,
            java.util.function.Function<T, String> result) {
        RuntimeTelemetry.Scope scope = RuntimeTelemetry.startSafely(operationTelemetry(),
                new RuntimeTelemetry.Operation("cache", name,
                        Map.of("teaql.cache.operation", operation)));
        try {
            T value = work.get();
            scope.success(Map.of("teaql.cache.result", result.apply(value)));
            return value;
        } catch (RuntimeException | Error error) {
            scope.failure(error);
            throw error;
        }
    }

    @Override
    public void pushTrace(String comment) {
        traceChain.add(new TraceNode(comment));
    }

    @Override
    public void pushTrace(TraceKind kind, String name, String value) {
        traceChain.add(new TraceNode(kind, name, value));
    }

    @Override
    public void popTrace() {
        if (!traceChain.isEmpty()) {
            traceChain.remove(traceChain.size() - 1);
        }
    }

    @Override
    public List<TraceNode> getTraceChain() {
        return Collections.unmodifiableList(new ArrayList<>(traceChain));
    }

    @Override
    public boolean isExecutionLoggingEnabled() {
        return runtime == null || runtime.isExecutionLoggingEnabled();
    }

    @Override
    public boolean isQueryExecutionLoggingEnabled() {
        return runtime == null || runtime.isQueryExecutionLoggingEnabled();
    }

    @Override
    public boolean isMutationExecutionLoggingEnabled() {
        return runtime == null || runtime.isMutationExecutionLoggingEnabled();
    }

    @Override
    public boolean requiresSensitiveSqlLogData() {
        return runtime != null && runtime.requiresSensitiveSqlLogData();
    }

    @Override
    public void recordExecutionMetadata(io.teaql.core.ExecutionMetadata metadata) {
        if (metadata.getTraceChain() == null || metadata.getTraceChain().isEmpty()) {
            metadata.setTraceChain(getTraceChain());
        }
        var canonical = io.teaql.core.SqlTracePath.canonical(
                metadata.getTraceChain(), metadata.getBackend(), sqlOperation(metadata));
        if (canonical.comment() != null) metadata.setComment(canonical.comment());
        if (canonical.purpose() != null) metadata.setPurpose(canonical.purpose());
        if (canonical.auditReason() != null) metadata.setAuditReason(canonical.auditReason());
        metadata.setTraceChain(canonical.path());
        if (runtime != null) {
            runtime.recordExecutionMetadata(this, metadata);
        }
    }

    @Override
    public io.teaql.core.SqlStatementObservation startSqlStatement(String backend, io.teaql.core.DataServiceOperation operation) {
        return runtime == null ? io.teaql.core.SqlStatementObservation.NOOP : runtime.startSqlStatement(backend, operation);
    }

    private static String sqlOperation(io.teaql.core.ExecutionMetadata metadata) {
        if (metadata.getStatementOperation() != null) return metadata.getStatementOperation();
        String sql = metadata.getParameterizedQuery();
        if (sql != null) {
            String normalized = sql.stripLeading();
            while (normalized.startsWith("/*")) {
                int end = normalized.indexOf("*/");
                if (end < 0) break;
                normalized = normalized.substring(end + 2).stripLeading();
            }
            int boundary = normalized.indexOf(' ');
            String keyword = (boundary < 0 ? normalized : normalized.substring(0, boundary))
                    .replaceAll("[^A-Za-z]", "").toLowerCase(java.util.Locale.ROOT);
            if (!keyword.isEmpty()) return keyword;
        }
        return metadata.getOperation() == null
                ? "sql"
                : metadata.getOperation().name().toLowerCase(java.util.Locale.ROOT);
    }

    @SuppressWarnings("unchecked")
    @Override
    public final <T> T evaluate(String expression, Object... args) {
        // Built-in: "now" comes from the context-owned business clock.
        if ("now".equalsIgnoreCase(expression)) {
            Object captured = io.teaql.core.checker.internal.CheckerInvocation.attribute(
                    this, io.teaql.core.checker.Checker.TEAQL_FIX_TIME);
            return (T) (captured != null ? captured : businessTime());
        }
        // Delegate to subclass or extension for application-defined expressions.
        return evaluateExpression(expression, args);
    }

    /**
     * Extension point for application-defined expression evaluation.
     * Override in a subclass of {@link DefaultUserContext} to handle
     * custom expressions without modifying framework code.
     *
     * <p>Return {@code null} when the expression is not recognised.
     *
     * @param expression the expression name
     * @param args       optional arguments
     * @param <T>        the expected return type
     * @return the evaluated value, or {@code null} if unrecognised
     */
    @SuppressWarnings("unchecked")
    protected <T> T evaluateExpression(String expression, Object... args) {
        return null;
    }
}

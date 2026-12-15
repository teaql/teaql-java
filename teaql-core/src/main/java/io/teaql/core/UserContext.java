package io.teaql.core;

import java.util.stream.Stream;
import java.util.function.Function;
import io.teaql.core.utils.OptNullBasicTypeFromObjectGetter;
import java.util.List;
import io.teaql.data.dynamic.DynamicFieldsFacade;
import io.teaql.core.checker.CheckResult;
import io.teaql.core.checker.FixEvidence;
import io.teaql.core.checker.internal.CheckerInvocation;
import io.teaql.core.i18n.I18nCatalog;
import io.teaql.core.i18n.Locale;
import io.teaql.core.businessid.BusinessClock;
import io.teaql.core.businessid.BusinessIdSchemaContributor;
import io.teaql.core.businessid.BusinessIdService;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.core.reference.ObjectReferenceIdentity;
import io.teaql.core.reference.ResolvedRoundTripReference;
import io.teaql.core.reference.ReferenceDocumentScope;
import io.teaql.core.reference.RoundTripReferenceCodec;
import io.teaql.core.reference.RoundTripReferenceErrorCode;
import io.teaql.core.reference.RoundTripReferenceException;
import io.teaql.core.reference.TrustedReferencePrincipal;
import java.time.Duration;

public interface UserContext extends OptNullBasicTypeFromObjectGetter<String> {

    /** Execute the callback with a UserContext bound to one database transaction. */
    default <T> T transaction(Function<UserContext, T> work) {
        throw new UnsupportedOperationException("This UserContext does not support transactions");
    }

    String TEAQL_LOCALE = "teaql.locale";
    String TEAQL_I18N_CATALOG = "teaql.i18n.catalog";
    String TEAQL_CHECKER_MESSAGES = "teaql.checker.messages";
    String TEAQL_CHECKER_PRESENTATION_MODEL = "teaql.checker.presentation.model";
    String TEAQL_CHECKER_MESSAGE_RENDERER = "teaql.checker.message.renderer";
    String TEAQL_ACTIVE_ROOT = "teaql.active.root";
    String TEAQL_FIX_EVIDENCE_CURRENT = "teaql.fix.evidence.current";
    String TEAQL_FIX_EVIDENCE_LAST = "teaql.fix.evidence.last";
    String TEAQL_TRUSTED_REFERENCE_PRINCIPAL = TrustedReferencePrincipal.class.getName();

    default void beginFixEvidence() {
        if (CheckerInvocation.current(this) == null) CheckerInvocation.forgetLastEvidence(this);
        CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_CURRENT, new java.util.ArrayList<FixEvidence>());
    }

    @SuppressWarnings("unchecked")
    default void recordFixEvidence(FixEvidence evidence) {
        List<FixEvidence> current = (List<FixEvidence>) CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_CURRENT);
        if (current == null) {
            current = new java.util.ArrayList<>();
            CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_CURRENT, current);
        }
        current.add(evidence);
    }

    @SuppressWarnings("unchecked")
    default void finishFixEvidence() {
        List<FixEvidence> current = (List<FixEvidence>) CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_CURRENT);
        CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_LAST, current == null ? List.of() : List.copyOf(current));
        CheckerInvocation.attribute(this, TEAQL_FIX_EVIDENCE_CURRENT, null);
    }

    /**
     * Diagnostic receipt of the last completed synchronous check on this
     * execution thread. It is not shared across threads or asynchronous tasks.
     * Explicit begin/finish sessions retain their existing Context contract.
     */
    @SuppressWarnings("unchecked")
    default List<FixEvidence> lastFixEvidence() {
        List<FixEvidence> completed = CheckerInvocation.lastEvidence(this);
        if (completed != null) return completed;
        List<FixEvidence> evidence = (List<FixEvidence>) getAttribute(TEAQL_FIX_EVIDENCE_LAST);
        return evidence == null ? List.of() : evidence;
    }

    default void ensureSchema() {
        SchemaExecutor schema = capability(SchemaExecutor.class);
        if (schema == null) {
            throw new TeaQLRuntimeException("Schema capability is not configured in this UserContext");
        }
        schema.ensureSchema(this, SchemaExecutor.Invocation.contextOwned());
        BusinessIdSchemaContributor businessIdSchema =
                capability(BusinessIdSchemaContributor.class);
        if (businessIdSchema != null) {
            businessIdSchema.ensureSchema(this);
        }
        CommittedEventSchemaContributor committedEvents =
                capability(CommittedEventSchemaContributor.class);
        if (committedEvents != null) {
            committedEvents.ensureSchema(this, SchemaExecutor.Invocation.contextOwned());
        }
        GeneratedSchemaBootstrap bootstrap = capability(GeneratedSchemaBootstrap.class);
        if (bootstrap != null) {
            Object previousActor = getAttribute(GeneratedSchemaBootstrap.AUDIT_ACTOR_ATTRIBUTE);
            Object previousCategory = getAttribute(GeneratedSchemaBootstrap.AUDIT_CATEGORY_ATTRIBUTE);
            putAttribute(GeneratedSchemaBootstrap.AUDIT_ACTOR_ATTRIBUTE, GeneratedSchemaBootstrap.AUDIT_ACTOR);
            putAttribute(GeneratedSchemaBootstrap.AUDIT_CATEGORY_ATTRIBUTE, GeneratedSchemaBootstrap.AUDIT_CATEGORY);
            try {
                bootstrap.ensure(this);
            } finally {
                putAttribute(GeneratedSchemaBootstrap.AUDIT_ACTOR_ATTRIBUTE, previousActor);
                putAttribute(GeneratedSchemaBootstrap.AUDIT_CATEGORY_ATTRIBUTE, previousCategory);
            }
        }
    }

    default UserContext withActiveRoot(ContextEntityRef root) {
        if (root == null) throw new IllegalArgumentException("root must not be null");
        putAttribute(TEAQL_ACTIVE_ROOT, root);
        return this;
    }

    default ContextEntityRef activeRoot() {
        return getAttribute(TEAQL_ACTIVE_ROOT, ContextEntityRef.class);
    }

    default ContextEntityRef requireActiveRoot(String expectedType) {
        ContextEntityRef root = activeRoot();
        if (root == null) {
            throw new ContextRootException(ContextRootException.Reason.MISSING, expectedType, null);
        }
        if (!root.entityType().equals(expectedType)) {
            throw new ContextRootException(ContextRootException.Reason.TYPE_MISMATCH, expectedType, root);
        }
        if (root.id() <= 0) {
            throw new ContextRootException(ContextRootException.Reason.INVALID_ID, expectedType, root);
        }
        return root;
    }

    default void verifyActiveRoot(String expectedType, Long suppliedId) {
        ContextEntityRef root = requireActiveRoot(expectedType);
        if (suppliedId != null && !root.id().equals(suppliedId)) {
            throw new ContextRootException(ContextRootException.Reason.VALUE_MISMATCH, expectedType, root);
        }
    }

    default Locale locale() {
        Locale locale = getAttribute(TEAQL_LOCALE, Locale.class);
        return locale == null ? Locale.ENGLISH : locale;
    }

    default UserContext setLocaleCode(String code) {
        Locale locale = Locale.fromCode(code);
        putAttribute(TEAQL_LOCALE, locale);
        return this;
    }

    default UserContext setLanguageCode(String code) {
        return setLocaleCode(code);
    }

    default UserContext installI18nCatalog(I18nCatalog catalog) {
        if (catalog == null) throw new IllegalArgumentException("catalog must not be null");
        putAttribute(TEAQL_I18N_CATALOG, catalog);
        return this;
    }

    default I18nCatalog i18nCatalog() {
        I18nCatalog catalog = getAttribute(TEAQL_I18N_CATALOG, I18nCatalog.class);
        return catalog == null ? I18nCatalog.builtin() : catalog;
    }

    /** Trusted composition only; never hydrate these resources from query or mutation JSON. */
    default UserContext installCheckerMessageCatalog(io.teaql.core.i18n.CheckerMessageCatalog catalog) {
        putAttribute(TEAQL_CHECKER_MESSAGES, java.util.Objects.requireNonNull(catalog, "catalog"));
        return this;
    }

    default io.teaql.core.i18n.CheckerMessageCatalog checkerMessageCatalog() {
        Object value = getAttribute(TEAQL_CHECKER_MESSAGES);
        return value instanceof io.teaql.core.i18n.CheckerMessageCatalog catalog ? catalog
                : io.teaql.core.i18n.CheckerMessageCatalog.builtin();
    }

    default UserContext installCheckerPresentationModel(io.teaql.core.checker.CheckerPresentation.Model model) {
        putAttribute(TEAQL_CHECKER_PRESENTATION_MODEL, java.util.Objects.requireNonNull(model, "model"));
        return this;
    }

    default io.teaql.core.checker.CheckerPresentation.Model checkerPresentationModel() {
        Object value = getAttribute(TEAQL_CHECKER_PRESENTATION_MODEL);
        return value instanceof io.teaql.core.checker.CheckerPresentation.Model model ? model
                : io.teaql.core.checker.CheckerPresentation.Model.empty();
    }

    default UserContext installCheckerMessageRenderer(io.teaql.core.checker.CheckerMessageRenderer renderer) {
        putAttribute(TEAQL_CHECKER_MESSAGE_RENDERER, java.util.Objects.requireNonNull(renderer, "renderer"));
        return this;
    }

    default io.teaql.core.checker.CheckerMessageRenderer checkerMessageRenderer() {
        Object value = getAttribute(TEAQL_CHECKER_MESSAGE_RENDERER);
        return value instanceof io.teaql.core.checker.CheckerMessageRenderer renderer ? renderer
                : io.teaql.core.checker.CheckerMessageRenderer.STANDARD;
    }

    /** Value-free quality diagnostics; application adapters may collect these fixed framework codes. */
    default void checkerMessageWarning(String code) {
        System.getLogger("io.teaql.core.checker.messages").log(System.Logger.Level.WARNING, code);
    }

    default CheckResult translateCheckResult(CheckResult result) {
        io.teaql.core.checker.internal.CheckerDiagnostics.translate(this, List.of(result));
        return result;
    }

    default List<CheckResult> translateCheckResults(List<CheckResult> results) {
        io.teaql.core.checker.internal.CheckerDiagnostics.translateBatch(this, results);
        return results;
    }

    /**
     * Applies trusted, context-owned defaults to a newly generated entity.
     * Business input must not supply tenant, actor, policy, provider, or audit
     * infrastructure values directly.
     * The default path reserves a real ID through this Context's ID service;
     * abandoning the object may leave a gap, but does not persist the object.
     */
    default <T extends Entity> T initializeEntity(String entityName, T entity) {
        return NewEntityLifecycle.initialize(this, entityName, entity);
    }

    void pushTrace(String comment);

    default void pushTrace(TraceKind kind, String name, String value) {
        pushTrace(value);
    }

    List<TraceNode> getTraceChain();

    void popTrace();

    /**
     * Whether providers should construct and record execution-log metadata.
     * Logging is enabled by default; benchmark and other explicitly quiet
     * runtimes may disable it before the provider allocates debug payloads.
     */
    default boolean isExecutionLoggingEnabled() {
        return true;
    }

    default boolean isQueryExecutionLoggingEnabled() {
        return isExecutionLoggingEnabled();
    }

    default boolean isMutationExecutionLoggingEnabled() {
        return isExecutionLoggingEnabled();
    }

    /** Custom contexts must explicitly opt in before providers render sensitive SQL. */
    default boolean requiresSensitiveSqlLogData() {
        return false;
    }

    void recordExecutionMetadata(ExecutionMetadata metadata);

    @FrameworkInternal("SQL provider observation only")
    default SqlStatementObservation startSqlStatement(String backend, DataServiceOperation operation) {
        return SqlStatementObservation.NOOP;
    }

    // Business-facing API
    <T extends Entity> T executeForOne(ExecutableRequest<T> request);

    <T extends Entity> SmartList<T> executeForList(ExecutableRequest<T> request);

    <T extends Entity> Stream<T> executeForStream(ExecutableRequest<T> request);

    <T extends Entity> Stream<T> executeForStream(ExecutableRequest<T> request, int enhanceBatchSize);

    <T extends Entity> AggregationResult aggregation(ExecutableRequest<T> request);

    // Internal framework API (do not use in business logic)
    <T extends Entity> SmartList<T> internalExecuteForList(SearchRequest searchRequest);
    <T extends Entity> T internalExecuteForOne(SearchRequest searchRequest);
    <T extends Entity> Stream<T> internalExecuteForStream(SearchRequest searchRequest);
    <T extends Entity> Stream<T> internalExecuteForStream(SearchRequest searchRequest, int enhanceBatchSize);
    <T extends Entity> AggregationResult internalAggregation(SearchRequest request);

    default Object extension(String name) {
        return null;
    }

    /** Low-level binary object operations, with explicit execution intent. */
    default io.teaql.core.storage.ObjectStorage objectStorage(String comment) {
        return io.teaql.core.storage.ObjectStorage.forContext(this, comment);
    }

    /** Executes only a named HTTP service installed at trusted startup. */
    default io.teaql.core.http.HttpRequestService httpRequests() {
        io.teaql.core.http.HttpRequestService service =
                capability(io.teaql.core.http.HttpRequestService.class);
        if (service == null) {
            throw new io.teaql.core.http.HttpRequestFailure(
                    io.teaql.core.http.HttpRequestFailure.Code.PROFILE_NOT_CONFIGURED);
        }
        return service;
    }

    /** Resolves only a startup-bound alias with an explicit execution comment. */
    default io.teaql.core.secret.SecretValue resolveSecret(
            io.teaql.core.secret.SecretReference reference, String comment) {
        if (reference == null || comment == null || comment.isBlank()) {
            throw new io.teaql.core.secret.SecretFailure(
                    io.teaql.core.secret.SecretFailure.Code.INVALID_INPUT);
        }
        io.teaql.core.secret.SecretProvider provider =
                capability(io.teaql.core.secret.SecretProvider.class);
        if (provider == null) {
            throw new io.teaql.core.secret.SecretFailure(
                    io.teaql.core.secret.SecretFailure.Code.PROVIDER_NOT_CONFIGURED);
        }
        try {
            io.teaql.core.secret.SecretValue value = provider.resolve(this, reference);
            if (value == null) {
                throw new io.teaql.core.secret.SecretFailure(
                        io.teaql.core.secret.SecretFailure.Code.UNAVAILABLE);
            }
            return value;
        } catch (io.teaql.core.secret.SecretFailure safe) {
            throw safe;
        } catch (RuntimeException unsafe) {
            throw new io.teaql.core.secret.SecretFailure(
                    io.teaql.core.secret.SecretFailure.Code.UNAVAILABLE);
        }
    }

    default <T> T capability(Class<T> capabilityType) {
        return null;
    }

    default BusinessIdService businessIds() {
        BusinessIdService service = capability(BusinessIdService.class);
        if (service == null) {
            throw new TeaQLRuntimeException("BusinessIdService capability is not registered");
        }
        return service;
    }

    default java.time.LocalDate businessDate() {
        BusinessClock clock = capability(BusinessClock.class);
        if (clock == null) {
            throw new TeaQLRuntimeException("BusinessClock capability is not registered");
        }
        return clock.businessDate(this);
    }

    private ObjectReferenceCodec objectReferences() {
        ObjectReferenceCodec codec = capability(ObjectReferenceCodec.class);
        if (codec == null) {
            throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_UNAVAILABLE);
        }
        return codec;
    }

    default String protectObjectReference(String objectType, ObjectReferenceIdentity identity) {
        try {
            String reference = objectReferences().protect(this, objectType, identity);
            if (reference != null && !reference.isEmpty()) return reference;
        } catch (ObjectReferenceException typed) {
            throw typed;
        } catch (RuntimeException failure) {
            // Third-party codecs may include identity data in their error message.
        }
        throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_PROTECT_FAILED);
    }

    default ObjectReferenceIdentity restoreObjectReference(String secureDocRef, String expectedObjectType) {
        try {
            ObjectReferenceIdentity identity = objectReferences().restore(this, secureDocRef, expectedObjectType);
            if (identity != null) return identity;
        } catch (ObjectReferenceException typed) {
            throw typed;
        } catch (RuntimeException failure) {
            // Return a safe category rather than exposing implementation diagnostics.
        }
        throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_RESTORE_FAILED);
    }

    default RoundTripReferenceCodec roundTripReferences() {
        RoundTripReferenceCodec codec = capability(RoundTripReferenceCodec.class);
        if (codec == null) {
            throw new RoundTripReferenceException(
                    RoundTripReferenceErrorCode.PROVIDER_NOT_CONFIGURED,
                    "RoundTripReferenceCodec capability is not registered");
        }
        return codec;
    }

    default UserContext withTrustedReferencePrincipal(TrustedReferencePrincipal principal) {
        if (principal == null) throw new IllegalArgumentException("principal must not be null");
        putAttribute(TEAQL_TRUSTED_REFERENCE_PRINCIPAL, principal);
        return this;
    }

    default TrustedReferencePrincipal trustedReferencePrincipal() {
        TrustedReferencePrincipal principal = getAttribute(
                TEAQL_TRUSTED_REFERENCE_PRINCIPAL, TrustedReferencePrincipal.class);
        if (principal == null) {
            throw new RoundTripReferenceException(
                    RoundTripReferenceErrorCode.CONTEXT_BINDING_REQUIRED,
                    "Trusted reference principal is not installed in this UserContext");
        }
        return principal;
    }

    default Object referenceFor(
            Entity entity, ReferenceDocumentScope scope, Duration lifetime) {
        return roundTripReferences().serialize(
                this, trustedReferencePrincipal(), scope, entity, lifetime);
    }

    default ResolvedRoundTripReference resolveReference(
            Object reference, ReferenceDocumentScope scope, String expectedEntityType) {
        return roundTripReferences().deserialize(
                this, trustedReferencePrincipal(), scope, reference, expectedEntityType);
    }

    /**
     * Returns the domain-visible time for this operation. Operational clocks
     * used for timeouts, durations and logging are intentionally separate.
     */
    default java.time.LocalDateTime businessTime() {
        BusinessClock clock = capability(BusinessClock.class);
        if (clock == null) {
            throw new TeaQLRuntimeException("BusinessClock capability is not registered");
        }
        return clock.businessDateTime(this);
    }

    /**
     * Returns the Dynamic Fields facade for reading/writing dynamic field values.
     * The facade is resolved via {@link #capability(Class)} and must be registered
     * by the runtime before use.
     *
     * @throws TeaQLRuntimeException if DynamicFieldsFacade is not registered
     */
    default DynamicFieldsFacade dynamicFields() {
        DynamicFieldsFacade facade = capability(DynamicFieldsFacade.class);
        if (facade == null) {
            throw new TeaQLRuntimeException("DynamicFieldsFacade not registered. "
                + "Ensure a dynamic fields provider is configured in the runtime.");
        }
        return facade.withContext(this);
    }

    /**
     * Generates a business string ID (like an order number) based on the entity and property descriptors.
     * Legacy compatibility path. New applications should use {@link #businessIds()}
     * with a model-derived BusinessIdDefinition and a context-owned allocator.
     */
    @Deprecated
    default String generateBusinessId(Entity entity, io.teaql.core.meta.EntityDescriptor entityDesc, io.teaql.core.meta.PropertyDescriptor propertyDesc) {
        BusinessIdGenerator generator = capability(BusinessIdGenerator.class);
        if (generator == null) {
            throw new TeaQLRuntimeException("BusinessIdGenerator capability is not registered in this runtime.");
        }
        return generator.generateBusinessId(this, entity, entityDesc, propertyDesc);
    }

    void saveGraph(Object items);

    void saveGraph(Entity entity);

    @Override
    default Object getObj(String key, Object defaultValue) {
        Object val = getAttribute(key);
        return val != null ? val : defaultValue;
    }

    <T> T evaluate(String expression, Object... args);

    // ==========================================
    // Context Attribute (上下文级属性)
    // ==========================================
    default void putAttribute(String key, Object value) {}
    default <T> T getAttribute(String key, Class<T> clazz) { return null; }
    default Object getAttribute(String key) { return null; }

    // ==========================================
    // Remote Cache (分布式级，跨节点共享)
    // ==========================================
    default void putToRemoteCache(String key, Object value) {
        putToRemoteCache(key, value, 0);
    }
    default void putToRemoteCache(String key, Object value, int timeToLiveInSeconds) {
        io.teaql.core.spi.RemoteCacheProvider provider = capability(io.teaql.core.spi.RemoteCacheProvider.class);
        if (provider != null) {
            try {
                io.teaql.core.utils.RemoteCache<String, Object> cache = provider.getCache("default");
                if (cache != null) {
                    putWithExpiry(timeToLiveInSeconds, cache, key, value);
                }
            } catch (Exception e) {}
        }
    }

    private void putWithExpiry(
            int timeToLiveInSeconds,
            io.teaql.core.utils.RemoteCache<String, Object> cache,
            String key,
            Object value) {
        if (timeToLiveInSeconds > 0) {
            cache.put(key, value, timeToLiveInSeconds * 1000L);
            return;
        }
        cache.put(key, value);
    }
    default <T> T getFromRemoteCache(String key, Class<T> clazz) {
        io.teaql.core.spi.RemoteCacheProvider provider = capability(io.teaql.core.spi.RemoteCacheProvider.class);
        if (provider != null) {
            try {
                io.teaql.core.utils.RemoteCache<String, Object> cache = provider.getCache("default");
                if (cache != null) {
                    Object val = cache.get(key);
                    if (clazz.isInstance(val)) return clazz.cast(val);
                }
            } catch (Exception e) {}
        }
        return null;
    }
    default void removeFromRemoteCache(String key) {
        io.teaql.core.spi.RemoteCacheProvider provider = capability(io.teaql.core.spi.RemoteCacheProvider.class);
        if (provider != null) {
            try {
                io.teaql.core.utils.RemoteCache<String, Object> cache = provider.getCache("default");
                if (cache != null) cache.remove(key);
            } catch (Exception e) {}
        }
    }

    // ==========================================
    // Remote Lock (分布式锁)
    // ==========================================
    default boolean tryRemoteLock(String key, long timeoutMillis, long expireMillis) {
        io.teaql.core.spi.RemoteLockProvider provider = capability(io.teaql.core.spi.RemoteLockProvider.class);
        if (provider != null) {
            try {
                io.teaql.core.utils.RemoteLock lock = provider.getLock("default");
                if (lock != null) return lock.tryLock(key, timeoutMillis, expireMillis);
            } catch (Exception e) {}
        }
        return true;
    }
    default void unlockRemote(String key) {
        io.teaql.core.spi.RemoteLockProvider provider = capability(io.teaql.core.spi.RemoteLockProvider.class);
        if (provider != null) {
            try {
                io.teaql.core.utils.RemoteLock lock = provider.getLock("default");
                if (lock != null) lock.unlock(key);
            } catch (Exception e) {}
        }
    }

    // ==========================================
    // Local Cache (本地缓存)
    // ==========================================
    default void putToLocalCache(String key, Object value) {
        putToLocalCache(key, value, 0);
    }
    default void putToLocalCache(String key, Object value, int timeToLiveInSeconds) {
        io.teaql.core.spi.LocalCacheProvider provider = capability(io.teaql.core.spi.LocalCacheProvider.class);
        if (provider == null) provider = io.teaql.core.spi.DefaultLocalCacheProvider.INSTANCE;
        try {
            io.teaql.core.utils.Cache<String, Object> cache = provider.getCache("default");
            putWithExpiry(timeToLiveInSeconds, cache, key, value);
        } catch (Exception e) {
            throw new io.teaql.core.spi.CacheException("Local cache put failed", e);
        }
    }

    private void putWithExpiry(
            int timeToLiveInSeconds,
            io.teaql.core.utils.Cache<String, Object> cache,
            String key,
            Object value) {
        if (timeToLiveInSeconds > 0) {
            cache.put(key, value, timeToLiveInSeconds * 1000L);
            return;
        }
        cache.put(key, value);
    }
    default <T> T getFromLocalCache(String key, Class<T> clazz) {
        io.teaql.core.spi.LocalCacheProvider provider = capability(io.teaql.core.spi.LocalCacheProvider.class);
        if (provider == null) provider = io.teaql.core.spi.DefaultLocalCacheProvider.INSTANCE;
        try {
            Object value = provider.<String, Object>getCache("default").get(key);
            return clazz.isInstance(value) ? clazz.cast(value) : null;
        } catch (Exception e) {
            throw new io.teaql.core.spi.CacheException("Local cache get failed", e);
        }
    }
    default void removeFromLocalCache(String key) {
        io.teaql.core.spi.LocalCacheProvider provider = capability(io.teaql.core.spi.LocalCacheProvider.class);
        if (provider == null) provider = io.teaql.core.spi.DefaultLocalCacheProvider.INSTANCE;
        try {
            provider.<String, Object>getCache("default").remove(key);
        } catch (Exception e) {
            throw new io.teaql.core.spi.CacheException("Local cache remove failed", e);
        }
    }

    // ==========================================
    // Local Lock (本地锁)
    // ==========================================
    default boolean tryLocalLock(String key, long timeoutMillis, long expireMillis) {
        io.teaql.core.spi.LocalLockProvider provider = capability(io.teaql.core.spi.LocalLockProvider.class);
        if (provider == null) provider = io.teaql.core.spi.DefaultLocalLockProvider.INSTANCE;
        return provider.tryLock("default", key, this, timeoutMillis, expireMillis);
    }
    default void unlockLocal(String key) {
        io.teaql.core.spi.LocalLockProvider provider = capability(io.teaql.core.spi.LocalLockProvider.class);
        if (provider == null) provider = io.teaql.core.spi.DefaultLocalLockProvider.INSTANCE;
        provider.unlock("default", key, this);
    }
}

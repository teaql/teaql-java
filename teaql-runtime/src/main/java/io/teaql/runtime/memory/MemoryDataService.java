package io.teaql.runtime.memory;

import io.teaql.core.*;
import io.teaql.runtime.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class MemoryDataService implements DataServiceExecutor, QueryExecutor, MutationExecutor {

    private final String name;
    private final DataServiceCapabilities capabilities;
    private final Map<String, TypeStorage> database = new ConcurrentHashMap<>();
    private final int maxEntriesPerType;

    private static class TypeStorage {
        final ReadWriteLock lock = new ReentrantReadWriteLock();
        final Map<Long, Entity> data;

        TypeStorage(int maxEntries) {
            this.data = new LinkedHashMap<Long, Entity>(16, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<Long, Entity> eldest) {
                    return size() > maxEntries;
                }
            };
        }
    }

    public MemoryDataService(String name) {
        this(name, 10000); // Default capacity of 10000 per type
    }

    public MemoryDataService(String name, int maxEntriesPerType) {
        this.name = name;
        this.maxEntriesPerType = maxEntriesPerType;
        this.capabilities = new DataServiceCapabilities();
        this.capabilities.setQuery(true);
        this.capabilities.setMutation(true);
        this.capabilities.setAggregation(true);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public DataServiceCapabilities capabilities() {
        return capabilities;
    }

    @Override
    public QueryResult query(UserContext context, QueryRequest request) {
        if (!(request instanceof DefaultQueryRequest)) {
            throw new TeaQLRuntimeException("Unsupported QueryRequest in MemoryDataService");
        }
        SearchRequest<?> searchRequest = ((DefaultQueryRequest) request).getSearchRequest();
        return new MemoryQueries(context, this::rows).execute(searchRequest);
    }

    /** Snapshot membership under the lock; nested requests never execute while it is held. */
    private List<Entity> rows(String typeName) {
        TypeStorage storage = database.computeIfAbsent(typeName, k -> new TypeStorage(maxEntriesPerType));
        storage.lock.readLock().lock();
        try {
            return new ArrayList<>(storage.data.values());
        } finally {
            storage.lock.readLock().unlock();
        }
    }

    @Override
    public MutationResult mutate(UserContext context, PersistenceMutation request) {
        if (!(request instanceof EntityPersistenceMutation)) {
            throw new TeaQLRuntimeException("Unsupported PersistenceMutation in MemoryDataService");
        }
        EntityPersistenceMutation mutation = (EntityPersistenceMutation) request;
        Entity entity = mutation.getEntity();
        var kind = mutation.getAction() == EntityPersistenceMutation.Action.DELETE ? MutationOperationKind.DELETE
                : entity.newItem() ? MutationOperationKind.CREATE
                : entity.recoverItem() ? MutationOperationKind.RECOVER : MutationOperationKind.UPDATE;
        // Validate before publishing a row into storage or changing its state.
        long nextVersion = MutationVersions.next(kind, entity.getVersion());
        String typeName = entity.typeName();
        TypeStorage storage = database.computeIfAbsent(typeName, k -> new TypeStorage(maxEntriesPerType));

        storage.lock.writeLock().lock();
        try {
            applyMutation(mutation, entity, storage, nextVersion);
        } finally {
            storage.lock.writeLock().unlock();
        }

        return new DefaultMutationResult(entity);
    }

    private void applyMutation(
            EntityPersistenceMutation mutation,
            Entity entity,
            TypeStorage storage,
            long nextVersion) {
        if (mutation.getAction() == EntityPersistenceMutation.Action.SAVE) {
            if (entity.getId() == null) {
                throw new TeaQLRuntimeException("Entity ID must be allocated before save");
            }
            storage.data.put(entity.getId(), entity);
            ((BaseEntity) entity).__internalSet("version", nextVersion);
            if (entity instanceof BaseEntity) {
                ((BaseEntity) entity).gotoNextStatus(EntityAction.PERSIST);
            }
            return;
        }
        if (mutation.getAction() == EntityPersistenceMutation.Action.DELETE) {
        storage.data.remove(entity.getId());
        ((BaseEntity) entity).__internalSet("version", nextVersion);
        if (entity instanceof BaseEntity) {
         ((BaseEntity) entity).gotoNextStatus(EntityAction.PERSIST);
        }
        }
    }

    public void clear() {
        for (TypeStorage storage : database.values()) {
            storage.lock.writeLock().lock();
            try {
                storage.data.clear();
            } finally {
                storage.lock.writeLock().unlock();
            }
        }
        database.clear();
    }
}

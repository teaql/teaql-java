package io.teaql.jackson;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.deser.DefaultDeserializationContext;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.deser.Deserializers;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Collections;

import io.teaql.core.BaseEntity;
import io.teaql.core.FieldLayout;
import io.teaql.core.SmartList;
import io.teaql.core.UserContext;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;

public class TeaQLModule extends SimpleModule {
    public static final TeaQLModule INSTANCE = new TeaQLModule();
    private final Map<Class<?>, String> modelNames = new HashMap<>();
    private final Set<ObjectMapper> checkedWriters = Collections.newSetFromMap(new WeakHashMap<>());
    private final Set<ObjectMapper> checkedReaders = Collections.newSetFromMap(new WeakHashMap<>());
    private EntityMetaFactory model;
    private ObjectReferenceErrorCode referenceConfigError;
    private boolean contextBound;

    public TeaQLModule() {
        super("TeaQL");
        addSerializer(BaseEntity.class, new BaseEntityJsonSerializer());
        addDeserializer(BaseEntity.class, new BaseEntityJsonDeserializer());
        addSerializer(SmartList.class, new SmartListAsListSerializer(SmartList.class));
    }

    /** Bind typed readers to this context's installed model, never process-global metadata. */
    public TeaQLModule(UserContext context) {
        this();
        contextBound = true;
        model = EntityMetaFactory.requireFrom(context);
        var owners = new java.util.HashSet<String>();
        for (var descriptor : model.allEntityDescriptors()) {
            Class<?> type = descriptor.getTargetType();
            if (type != null && BaseEntity.class.isAssignableFrom(type) && type != BaseEntity.class) {
                String name = descriptor.getKsmlType();
                if (name == null || name.isEmpty() || !owners.add(name))
                    referenceConfigError = ObjectReferenceErrorCode.REFERENCE_CONFIGURATION;
                var layout = FieldLayout.forType(type);
                if (layout.canonicalJsonField("_secureDocRef") != null)
                    referenceConfigError = ObjectReferenceErrorCode.REFERENCE_FIELD_COLLISION;
                if (modelNames.putIfAbsent(type, name) != null) throw new IllegalArgumentException("Duplicate model entity class: " + type.getName());
                registerTyped(type, new TypedEntityJsonDeserializer(descriptor));
            }
        }
    }

    boolean owns(EntityMetaFactory factory) { return contextBound && model == factory; }
    String modelName(Class<?> target) { return modelNames.get(target); }

    /** Check once per configured mapper, including models reachable through nested DTOs or lists. */
    synchronized void requireReferenceAdapters(ObjectMapper mapper, boolean read) {
        if (referenceConfigError != null) throw new ObjectReferenceException(referenceConfigError);
        var checked = read ? checkedReaders : checkedWriters;
        if (checked.contains(mapper)) return;
        try {
            verifyHandlers(read, mapper);
        } catch (JsonMappingException error) {
            throw ProtectedEntityJson.unavailable();
        }
        checked.add(mapper);
    }

    private void verifyHandlers(boolean read, ObjectMapper mapper) throws JsonMappingException {
        if (read) {
            var context = ((DefaultDeserializationContext) mapper.getDeserializationContext())
                    .createDummyInstance(mapper.getDeserializationConfig());
            for (Class<?> type : modelNames.keySet()) {
                Object reader = context.findRootValueDeserializer(mapper.constructType(type));
                if (!(reader instanceof TypedEntityJsonDeserializer)) throw ProtectedEntityJson.unavailable();
            }
            return;
        }
        var provider = mapper.getSerializerProviderInstance();
        for (Class<?> type : modelNames.keySet()) {
            if (!BaseEntityJsonSerializer.class.equals(provider.findValueSerializer(type).getClass()))
                throw ProtectedEntityJson.unavailable();
        }
    }

    @SuppressWarnings("unchecked")
    private void registerTyped(Class<?> type, TypedEntityJsonDeserializer reader) {
        addDeserializer((Class<BaseEntity>) type, reader);
    }

    // A context-bound module must not be ignored after the serialization-only singleton.
    @Override public Object getTypeId() { return contextBound ? this : super.getTypeId(); }

    @Override public void setupModule(SetupContext setup) {
        super.setupModule(setup);
        if (!contextBound) return;
        setup.addDeserializers(new Deserializers.Base() {
            @Override public com.fasterxml.jackson.databind.JsonDeserializer<?> findBeanDeserializer(
                    com.fasterxml.jackson.databind.JavaType type,
                    com.fasterxml.jackson.databind.DeserializationConfig config,
                    com.fasterxml.jackson.databind.BeanDescription description) {
                Class<?> target = type.getRawClass();
                if (target == BaseEntity.class || !BaseEntity.class.isAssignableFrom(target) || modelNames.containsKey(target)) return null;
                return new com.fasterxml.jackson.databind.JsonDeserializer<BaseEntity>() {
                    @Override public BaseEntity deserialize(com.fasterxml.jackson.core.JsonParser parser,
                            com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
                        return context.reportInputMismatch(target, "Entity type is not installed in this context's model");
                    }
                };
            }
        });
    }
}

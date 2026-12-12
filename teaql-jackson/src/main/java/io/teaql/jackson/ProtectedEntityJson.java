package io.teaql.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.ObjectWriter;
import io.teaql.core.UserContext;
import io.teaql.core.checker.ObjectLocation;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;
import java.util.ServiceLoader;
import java.util.function.Function;

/** Typed, invocation-scoped protected object bindings for Jackson. */
public final class ProtectedEntityJson {
    private ProtectedEntityJson() {}

    public static ObjectWriter writer(ObjectMapper mapper, UserContext context, JavaType rootType) {
        var binding = binding(mapper, context, rootType, null);
        return mapper.writerFor(rootType).withAttribute(Binding.class, binding);
    }

    public static ObjectReader reader(ObjectMapper mapper, UserContext context, JavaType targetType,
                                      Function<ObjectLocation, ReferenceInputMode> inputMode) {
        if (inputMode == null) throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
        var binding = binding(mapper, context, targetType, inputMode);
        return mapper.readerFor(targetType).withAttribute(Binding.class, binding);
    }

    private static Binding binding(ObjectMapper mapper, UserContext context, JavaType type,
                                   Function<ObjectLocation, ReferenceInputMode> modeAt) {
        if (mapper == null || type == null || context == null || context.capability(ObjectReferenceCodec.class) == null)
            throw unavailable();
        var model = context.capability(EntityMetaFactory.class);
        var module = mapper.getRegisteredModuleIds().stream().filter(TeaQLModule.class::isInstance)
                .map(TeaQLModule.class::cast).reduce((first, last) -> last).orElseThrow(ProtectedEntityJson::unavailable);
        if (!module.owns(model)) throw unavailable();
        module.requireReferenceAdapters(mapper, modeAt != null);
        var policy = ServiceLoader.load(ObjectReferenceJsonProvider.class).findFirst()
                .orElseThrow(ProtectedEntityJson::unavailable);
        return new Binding(context, module, policy, modeAt);
    }

    static ObjectReferenceException unavailable() {
        return new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_UNAVAILABLE);
    }

    record Binding(UserContext context, TeaQLModule module, ObjectReferenceJsonProvider policy,
                   Function<ObjectLocation, ReferenceInputMode> modeAt) {
        String modelType(Class<?> type) {
            String name = module.modelName(type);
            if (name == null) throw unavailable();
            return name;
        }
    }

    // For nested model fields read from a detached JsonNode, retain the original DTO/list ancestry.
    static final Object LOCATION = new Object();

    static ObjectLocation location(JsonStreamContext stream, ObjectLocation prefix) {
        if (stream == null || stream.inRoot()) return prefix == null ? new ObjectLocation(null) : prefix;
        ObjectLocation parent = location(stream.getParent(), prefix);
        if (stream.inArray()) return parent.element(stream.getCurrentIndex());
        return stream.getCurrentName() == null ? parent : parent.member(stream.getCurrentName());
    }

    static JsonMappingException mappingFailure(ObjectReferenceException cause) {
        // A source-less exception cannot include the raw token or identity from the input source.
        return JsonMappingException.from((JsonParser) null, cause.getCode().name(), cause);
    }
}

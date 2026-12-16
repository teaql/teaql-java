package io.teaql.core.meta;

import java.util.LinkedHashMap;
import java.util.Map;

/** Model identities for committed facts, independent of Java class and SQL names. */
public final class CommittedModelNames {
    /** Written by the generator from the parsed KSML entity name, not a casing conversion. */
    public static final String ENTITY_NAME_ATTRIBUTE = "teaql.ksml.entity";

    private CommittedModelNames() { }

    public static String entity(EntityDescriptor descriptor) {
        // Preserve existing handwritten/older metadata behavior. It does not
        // acquire canonical-name interoperability merely by installing a runtime.
        String value = descriptor.getAdditionalInfo().containsKey(ENTITY_NAME_ATTRIBUTE)
                ? descriptor.getAdditionalInfo().get(ENTITY_NAME_ATTRIBUTE) : descriptor.getType();
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Committed entity has no model identity");
        }
        return value;
    }

    public static Map<String, EntityDescriptor> index(EntityMetaFactory metadata) {
        Map<String, EntityDescriptor> result = new LinkedHashMap<>();
        for (EntityDescriptor descriptor : metadata.allEntityDescriptors()) {
            if (result.putIfAbsent(entity(descriptor), descriptor) != null) {
                throw new IllegalArgumentException("Ambiguous committed model identity");
            }
        }
        return Map.copyOf(result);
    }
}

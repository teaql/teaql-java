package io.teaql.objectreference;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.teaql.core.BaseEntity;
import io.teaql.core.FieldLayout;
import io.teaql.core.UserContext;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.core.reference.ObjectReferenceIdentity;
import io.teaql.jackson.ObjectReferenceJsonProvider;
import io.teaql.jackson.ReferenceInputMode;
import java.io.IOException;
import java.util.HashSet;
import static io.teaql.core.reference.ObjectReferenceErrorCode.*;

/** Maps only the identity of an installed, typed model object. */
public final class ObjectReferenceJsonMapping implements ObjectReferenceJsonProvider {
    private static final String REFERENCE = "_secureDocRef";
    private static final System.Logger LOG = System.getLogger(ObjectReferenceJsonMapping.class.getName());

    @Override public void writeIdentity(UserContext context, String modelType, BaseEntity entity, JsonGenerator output)
            throws IOException {
        FieldLayout layout = entity.__internalLoadState().layout();
        for (String additional : entity.getAdditionalInfo().keySet()) {
            String canonical = layout.canonicalJsonField(additional);
            if (REFERENCE.equals(additional) || isIdentity(canonical) && !isIdentity(additional))
                throw new ObjectReferenceException(REFERENCE_FIELD_COLLISION);
        }
        if (entity.newItem()) return;
        if (!entity.isPropertyLoaded("id") || !entity.isPropertyLoaded("version")
                || entity.getId() == null || entity.getVersion() == null) {
            LOG.log(System.Logger.Level.WARNING, "Incomplete object identity for KSML type {0}", modelType);
            return;
        }
        ObjectReferenceIdentity identity = entity instanceof ObjectReferenceIdentity extended
                ? extended : ObjectReferenceIdentities.of(entity.getId(), entity.getVersion());
        String ref = context.protectObjectReference(modelType, identity);
        output.writeStringField(REFERENCE, ref);
    }

    @Override public boolean restoreIdentity(UserContext context, String modelType, FieldLayout layout,
                                             ObjectNode input, ReferenceInputMode mode) {
        var seen = new HashSet<String>(2);
        var fields = input.fieldNames();
        while (fields.hasNext()) {
            String canonical = layout.canonicalJsonField(fields.next());
            if (isIdentity(canonical) && !seen.add(canonical))
                throw new ObjectReferenceException(REFERENCE_DUPLICATE_MEMBER);
        }
        if (!seen.isEmpty()) throw new ObjectReferenceException(REFERENCE_RAW_IDENTITY);
        if (mode == null) throw new ObjectReferenceException(REFERENCE_INPUT_MODE);
        var token = input.remove(REFERENCE);
        if (token == null) {
            if (mode == ReferenceInputMode.EXISTING_ONLY) throw new ObjectReferenceException(REFERENCE_REQUIRED);
            return false;
        }
        if (!token.isTextual() || token.textValue().isEmpty()) throw new ObjectReferenceException(REFERENCE_INVALID);
        if (mode == ReferenceInputMode.CREATE_ONLY) throw new ObjectReferenceException(REFERENCE_INPUT_MODE);
        var identity = context.restoreObjectReference(token.textValue(), modelType);
        // The model Long wire form is decimal text so every signed 64-bit identity survives hydration.
        input.put("id", Long.toString(identity.id()));
        input.put("version", Long.toString(identity.version()));
        return true;
    }

    private static boolean isIdentity(String field) {
        return "id".equals(field) || "version".equals(field);
    }
}

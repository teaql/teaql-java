package io.teaql.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.teaql.core.BaseEntity;
import io.teaql.core.FieldLayout;
import io.teaql.core.UserContext;
import java.io.IOException;

/** Object-boundary hooks implemented by the optional object-reference module. */
public interface ObjectReferenceJsonProvider {
    void writeIdentity(UserContext context, String modelType, BaseEntity entity, JsonGenerator output)
            throws IOException;

    /** Replace a verified transport identity with the two native wire members, before hydration. */
    boolean restoreIdentity(UserContext context, String modelType, FieldLayout layout,
                            ObjectNode input, ReferenceInputMode mode);
}

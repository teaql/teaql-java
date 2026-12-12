package io.teaql.objectreference;

import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceCodecFactory;

public final class EnvironmentObjectReferenceCodecFactory implements ObjectReferenceCodecFactory {
    @Override
    public ObjectReferenceCodec create() {
        return new EnvironmentAesGcmObjectReferenceCodec();
    }
}

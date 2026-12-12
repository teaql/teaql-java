package io.teaql.objectreference;

import io.teaql.core.reference.ObjectReferenceIdentity;

public final class ObjectReferenceIdentities {
    private ObjectReferenceIdentities() {}

    public static ObjectReferenceIdentity of(long id, long version) {
        return new Identity(id, version);
    }

    private record Identity(long id, long version) implements ObjectReferenceIdentity {
        @Override
        public String toString() {
            return "ObjectReferenceIdentity[redacted]";
        }
    }
}

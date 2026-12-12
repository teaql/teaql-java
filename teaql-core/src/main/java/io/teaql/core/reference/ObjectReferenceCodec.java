package io.teaql.core.reference;

import io.teaql.core.UserContext;

/** A single thread-safe codec shared by the contexts of a runtime. */
public interface ObjectReferenceCodec {
    String protect(UserContext context, String objectType, ObjectReferenceIdentity identity)
            throws ObjectReferenceException;

    ObjectReferenceIdentity restore(UserContext context, String secureDocRef, String expectedObjectType)
            throws ObjectReferenceException;
}

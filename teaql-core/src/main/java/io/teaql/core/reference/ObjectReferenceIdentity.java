package io.teaql.core.reference;

/** Read-only identity of a KSML object. Implementations may carry additional verified data. */
public interface ObjectReferenceIdentity {
    long id();
    long version();
}

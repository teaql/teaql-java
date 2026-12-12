package io.teaql.core.reference;

/** Sanitized failure which can safely cross the mapping boundary. */
public final class ObjectReferenceException extends RuntimeException {
    private final ObjectReferenceErrorCode code;

    public ObjectReferenceException(ObjectReferenceErrorCode code) {
        super(code.name());
        this.code = code;
    }

    public ObjectReferenceErrorCode getCode() {
        return code;
    }
}

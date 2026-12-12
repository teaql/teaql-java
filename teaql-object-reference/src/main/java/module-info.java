module io.teaql.object.reference {
    requires io.teaql.core;
    requires io.teaql.jackson;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;

    exports io.teaql.objectreference;
    provides io.teaql.jackson.ObjectReferenceJsonProvider
            with io.teaql.objectreference.ObjectReferenceJsonMapping;
    provides io.teaql.core.reference.ObjectReferenceCodecFactory
            with io.teaql.objectreference.EnvironmentObjectReferenceCodecFactory;
}

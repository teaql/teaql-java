module io.teaql.jackson {
    requires io.teaql.core;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;

    uses io.teaql.jackson.ObjectReferenceJsonProvider;

    exports io.teaql.jackson;
}

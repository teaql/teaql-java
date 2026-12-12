package io.teaql.runtime;

import static org.junit.Assert.*;

import io.teaql.core.UserContext;
import io.teaql.core.meta.SimpleEntityMetaFactory;
import io.teaql.core.reference.*;
import org.junit.Test;

public class ObjectReferenceCapabilityTest {
    private static TeaQLRuntime.Builder runtime() {
        return TeaQLRuntime.builder().metadata(new SimpleEntityMetaFactory());
    }

    private record ExtendedIdentity(long id, long version, String extra) implements ObjectReferenceIdentity {}

    private static final class RecordingCodec implements ObjectReferenceCodec {
        private UserContext current;
        private ObjectReferenceIdentity protectedIdentity;

        @Override
        public String protect(UserContext context, String type, ObjectReferenceIdentity identity) {
            current = context;
            protectedIdentity = identity;
            return "custom:" + type;
        }

        @Override
        public ObjectReferenceIdentity restore(UserContext context, String reference, String type) {
            current = context;
            return protectedIdentity;
        }
    }

    @Test
    public void customCodecIsRuntimeOwnedAndReceivesTheCurrentCallerAndExactIdentity() {
        RecordingCodec codec = new RecordingCodec();
        for (TeaQLRuntime.Builder builder : new TeaQLRuntime.Builder[] {
                runtime().objectReferenceCodec(codec),
                runtime().objectReferenceCodec(codec).enableObjectReferences(),
                runtime().enableObjectReferences().objectReferenceCodec(codec)}) {
            try (TeaQLRuntime configured = builder.build()) {
                DefaultUserContext writer = new DefaultUserContext(configured);
                DefaultUserContext reader = new DefaultUserContext(configured);
                reader.putAttribute(ObjectReferenceCodec.class.getName(), new RecordingCodec());
                assertSame(codec, reader.capability(ObjectReferenceCodec.class));
                ObjectReferenceIdentity identity = new ExtendedIdentity(-1, 0, "extra");
                assertEquals("custom:school", writer.protectObjectReference("school", identity));
                assertSame(writer, codec.current);
                assertSame(identity, codec.protectedIdentity);
                assertSame(identity, reader.restoreObjectReference("custom:school", "school"));
                assertSame(reader, codec.current);
                DefaultUserContext transactionView = reader.transactionView(null);
                assertSame(codec, transactionView.capability(ObjectReferenceCodec.class));
                assertSame(identity, transactionView.restoreObjectReference("custom:school", "school"));
                assertSame(transactionView, codec.current);
            }
        }
    }

    @Test
    public void codecErrorsPreserveStableCategoriesOnly() {
        ObjectReferenceException expected = new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_INVALID);
        ObjectReferenceCodec failing = new ObjectReferenceCodec() {
            @Override public String protect(UserContext context, String type, ObjectReferenceIdentity identity) {
                throw new IllegalStateException("private implementation detail");
            }
            @Override public ObjectReferenceIdentity restore(UserContext context, String token, String type) {
                throw expected;
            }
        };
        try (TeaQLRuntime configured = runtime().objectReferenceCodec(failing).build()) {
            DefaultUserContext ctx = new DefaultUserContext(configured);
            ObjectReferenceException protectFailure = assertThrows(ObjectReferenceException.class,
                    () -> ctx.protectObjectReference("school", new ExtendedIdentity(1, 2, "extra")));
            assertEquals(ObjectReferenceErrorCode.REFERENCE_PROTECT_FAILED, protectFailure.getCode());
            assertNull(protectFailure.getCause());
            assertSame(expected, assertThrows(ObjectReferenceException.class,
                    () -> ctx.restoreObjectReference("custom", "school")));
        }
    }

    @Test
    public void ordinaryRuntimeRunsWithoutOptionalArtifactAndRejectsCapabilityInjection() {
        try (TeaQLRuntime plain = runtime().build()) {
            DefaultUserContext ctx = new DefaultUserContext(plain);
            ctx.putAttribute(ObjectReferenceCodec.class.getName(), new RecordingCodec());
            assertNull(ctx.capability(ObjectReferenceCodec.class));
            assertEquals(ObjectReferenceErrorCode.REFERENCE_UNAVAILABLE, assertThrows(
                    ObjectReferenceException.class, () -> ctx.restoreObjectReference("x", "school")).getCode());
        }
        // This module's dependency graph deliberately excludes the provider artifact.
        assertEquals(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION, assertThrows(
                ObjectReferenceException.class, () -> runtime().enableObjectReferences().build()).getCode());
        assertThrows(NullPointerException.class, () -> runtime().objectReferenceCodec(null));
    }
}

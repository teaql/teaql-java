package io.teaql.objectreference;

import io.teaql.core.meta.SimpleEntityMetaFactory;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.runtime.DefaultUserContext;
import io.teaql.runtime.TeaQLRuntime;
import org.junit.Test;
import static org.junit.Assert.*;

public class DefaultObjectReferenceAssemblyTest {
    @Test
    public void serviceLoaderBuildsOneDefaultCodecPerRuntime() {
        TeaQLRuntime.Builder builder = TeaQLRuntime.builder()
                .metadata(new SimpleEntityMetaFactory()).enableObjectReferences();
        try (TeaQLRuntime a = builder.build(); TeaQLRuntime b = builder.build()) {
            DefaultUserContext first = new DefaultUserContext(a);
            DefaultUserContext second = new DefaultUserContext(a);
            DefaultUserContext otherRuntime = new DefaultUserContext(b);
            ObjectReferenceCodec codec = first.capability(ObjectReferenceCodec.class);
            assertTrue(codec instanceof EnvironmentAesGcmObjectReferenceCodec);
            assertSame(codec, second.capability(ObjectReferenceCodec.class));
            assertNotSame(codec, otherRuntime.capability(ObjectReferenceCodec.class));
            String token = first.protectObjectReference("school", ObjectReferenceIdentities.of(1, -1));
            assertEquals(-1, otherRuntime.restoreObjectReference(token, "school").version());
        }
    }
}

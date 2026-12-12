package io.teaql.objectreference;

import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.core.reference.ObjectReferenceIdentity;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import org.junit.Test;
import static org.junit.Assert.*;

public class EnvironmentAesGcmObjectReferenceCodecTest {
    // Public test vector only.
    private static final String KEY = "AAECAwQFBgcICQoLDA0ODxAREhMUFRYXGBkaGxwdHh8=";
    private static final String TOKEN = "tsr1.8PHy8_T19vf4-fr76QZDAHw60nTgCAhlcbWdSWjcDqGnUXUWqz3eO19VtUE";

    private static SecureRandom vectorRandom() {
        return new SecureRandom() {
            @Override public void nextBytes(byte[] bytes) {
                byte[] fixed = HexFormat.of().parseHex("f0f1f2f3f4f5f6f7f8f9fafb");
                assertEquals(fixed.length, bytes.length);
                System.arraycopy(fixed, 0, bytes, 0, bytes.length);
            }
        };
    }

    @Test
    public void bothDirectionsMatchThePortableVector() {
        ObjectReferenceCodec codec = new EnvironmentAesGcmObjectReferenceCodec(KEY, vectorRandom());
        assertEquals(TOKEN, codec.protect(null, "order_item", ObjectReferenceIdentities.of(Long.MIN_VALUE, Long.MAX_VALUE)));
        ObjectReferenceIdentity restored = codec.restore(null, TOKEN, "order_item");
        assertEquals(Long.MIN_VALUE, restored.id());
        assertEquals(Long.MAX_VALUE, restored.version());
    }

    @Test
    public void sameKeySupportsRepeatedRestoreAndIndependentContexts() {
        ObjectReferenceCodec first = new EnvironmentAesGcmObjectReferenceCodec(KEY, new SecureRandom());
        ObjectReferenceCodec second = new EnvironmentAesGcmObjectReferenceCodec(KEY, new SecureRandom());
        String type = "入学申请";
        ObjectReferenceIdentity id = ObjectReferenceIdentities.of(0, -12);
        String ref = first.protect(null, type, id);
        assertNotEquals(ref, first.protect(null, type, id));
        for (int attempt = 0; attempt < 2; attempt++) {
            assertEquals(0, second.restore(null, ref, type).id());
            assertEquals(-12, second.restore(null, ref, type).version());
        }
    }

    @Test
    public void objectTypeUsesExactUtf8BytesAndRejectsUnpairedSurrogates() {
        ObjectReferenceCodec codec = new EnvironmentAesGcmObjectReferenceCodec(KEY, new SecureRandom());
        String composed = "caf\u00e9";
        String decomposed = "cafe\u0301";
        ObjectReferenceIdentity identity = ObjectReferenceIdentities.of(12, 0);
        String ref = codec.protect(null, composed, identity);
        assertEquals(12, codec.restore(null, ref, composed).id());
        assertInvalid(codec, ref, decomposed);
        for (String type : new String[] {null, "", String.valueOf((char) 0xD800)}) {
            assertEquals(ObjectReferenceErrorCode.REFERENCE_PROTECT_FAILED, assertThrows(
                    ObjectReferenceException.class, () -> codec.protect(null, type, identity)).getCode());
        }
    }

    @Test
    public void keyMustBeCanonicalStandardBase64ForExactly32Bytes() {
        for (String bad : new String[] {null, "", KEY.trim() + " ", KEY.substring(0, 43),
                KEY.replace("8=", "9="), KEY.substring(0, 42) + "_=", "x".repeat(44), "0123456789abcdef"}) {
            assertEquals(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION, assertThrows(ObjectReferenceException.class,
                    () -> new EnvironmentAesGcmObjectReferenceCodec(bad, new SecureRandom())).getCode());
        }
    }

    @Test
    public void rejectsTamperingOtherKeysTypesAndNonCanonicalEncodings() {
        ObjectReferenceCodec valid = new EnvironmentAesGcmObjectReferenceCodec(KEY, new SecureRandom());
        ObjectReferenceCodec other = new EnvironmentAesGcmObjectReferenceCodec(
                Base64.getEncoder().encodeToString(new byte[32]), new SecureRandom());
        assertInvalid(other, TOKEN, "order_item");
        assertInvalid(valid, TOKEN, "OrderItem");
        assertInvalid(valid, TOKEN, "");
        assertInvalid(valid, TOKEN, String.valueOf((char) 0xD800));
        for (String invalid : new String[] {null, "", TOKEN + "=", TOKEN.substring(1),
                TOKEN.substring(0, 63) + "F", TOKEN.replace('_', '/'), TOKEN.replace('-', '+'),
                TOKEN.replace("tsr1.", "tqr1."), TOKEN.replace("tsr1.", "tqd1."),
                TOKEN.substring(0, 20) + "." + TOKEN.substring(21)}) {
            assertInvalid(valid, invalid, "order_item");
        }
        for (int index : new int[] {0, 12, 28}) {
            byte[] data = Base64.getUrlDecoder().decode(TOKEN.substring(5));
            data[index] ^= 1;
            assertInvalid(valid, "tsr1." + Base64.getUrlEncoder().withoutPadding().encodeToString(data), "order_item");
        }
    }

    @Test
    public void failingRandomSourceFailsProtectionWithoutReturningAReference() {
        ObjectReferenceCodec codec = new EnvironmentAesGcmObjectReferenceCodec(KEY, new SecureRandom() {
            @Override public void nextBytes(byte[] bytes) {
                throw new IllegalStateException("simulated failure");
            }
        });
        ObjectReferenceException failure = assertThrows(ObjectReferenceException.class,
                () -> codec.protect(null, "order_item", ObjectReferenceIdentities.of(1, 0)));
        assertEquals(ObjectReferenceErrorCode.REFERENCE_PROTECT_FAILED, failure.getCode());
        assertEquals(failure.getCode().name(), failure.getMessage());
    }

    private static void assertInvalid(ObjectReferenceCodec codec, String token, String type) {
        ObjectReferenceException failure = assertThrows(ObjectReferenceException.class,
                () -> codec.restore(null, token, type));
        assertEquals(ObjectReferenceErrorCode.REFERENCE_INVALID, failure.getCode());
        assertEquals(failure.getCode().name(), failure.getMessage());
    }
}

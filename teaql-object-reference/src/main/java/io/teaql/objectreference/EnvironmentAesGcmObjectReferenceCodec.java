package io.teaql.objectreference;

import io.teaql.core.UserContext;
import io.teaql.core.reference.ObjectReferenceCodec;
import io.teaql.core.reference.ObjectReferenceErrorCode;
import io.teaql.core.reference.ObjectReferenceException;
import io.teaql.core.reference.ObjectReferenceIdentity;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/** Portable tsr1 codec with one deployment key and independently generated 96-bit nonces. */
public final class EnvironmentAesGcmObjectReferenceCodec implements ObjectReferenceCodec {
    private static final String KEY_VARIABLE = "TEAQL_SECURE_DOC_REF_KEY";
    private static final String PREFIX = "tsr1.";
    private static final byte[] AAD_DOMAIN = "teaql.secure-doc-ref.tsr1\0".getBytes(StandardCharsets.US_ASCII);
    private static final int NONCE_BYTES = 12;
    private static final int IDENTITY_BYTES = 16;
    private static final int ENVELOPE_BYTES = NONCE_BYTES + IDENTITY_BYTES + 16;
    private static final Base64.Encoder TRANSPORT = Base64.getUrlEncoder().withoutPadding();
    private final SecretKeySpec key;
    private final SecureRandom random;

    public EnvironmentAesGcmObjectReferenceCodec() {
        this(System.getenv(KEY_VARIABLE), new SecureRandom());
    }

    EnvironmentAesGcmObjectReferenceCodec(String encodedKey, SecureRandom random) {
        if (encodedKey == null || encodedKey.length() != 44) throw configurationError();
        byte[] rawKey;
        try {
            rawKey = Base64.getDecoder().decode(encodedKey);
        } catch (IllegalArgumentException invalidBase64) {
            throw configurationError();
        }
        try {
            if (rawKey.length != 32 || !Base64.getEncoder().encodeToString(rawKey).equals(encodedKey)) {
                throw configurationError();
            }
            key = new SecretKeySpec(rawKey, "AES");
        } finally {
            Arrays.fill(rawKey, (byte) 0);
        }
        this.random = random;
    }

    @Override
    public String protect(UserContext context, String objectType, ObjectReferenceIdentity identity) {
        try {
            byte[] nonce = new byte[NONCE_BYTES];
            random.nextBytes(nonce);
            Cipher cipher = cipher(Cipher.ENCRYPT_MODE, nonce, objectType);
            byte[] plaintext = ByteBuffer.allocate(IDENTITY_BYTES)
                    .putLong(identity.id()).putLong(identity.version()).array();
            try {
                byte[] envelope = ByteBuffer.allocate(ENVELOPE_BYTES)
                        .put(nonce).put(cipher.doFinal(plaintext)).array();
                return PREFIX + TRANSPORT.encodeToString(envelope);
            } finally {
                Arrays.fill(plaintext, (byte) 0);
            }
        } catch (GeneralSecurityException | CharacterCodingException | RuntimeException failure) {
            throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_PROTECT_FAILED);
        }
    }

    @Override
    public ObjectReferenceIdentity restore(UserContext context, String secureDocRef, String expectedObjectType) {
        try {
            if (secureDocRef == null || secureDocRef.length() != 64 || !secureDocRef.startsWith(PREFIX)) {
                throw invalidReference();
            }
            String encoded = secureDocRef.substring(PREFIX.length());
            byte[] envelope = Base64.getUrlDecoder().decode(encoded);
            if (envelope.length != ENVELOPE_BYTES || !TRANSPORT.encodeToString(envelope).equals(encoded)) {
                throw invalidReference();
            }
            Cipher cipher = cipher(Cipher.DECRYPT_MODE, Arrays.copyOf(envelope, NONCE_BYTES), expectedObjectType);
            byte[] plaintext = cipher.doFinal(envelope, NONCE_BYTES, ENVELOPE_BYTES - NONCE_BYTES);
            try {
                ByteBuffer pair = ByteBuffer.wrap(plaintext);
                return ObjectReferenceIdentities.of(pair.getLong(), pair.getLong());
            } finally {
                Arrays.fill(plaintext, (byte) 0);
            }
        } catch (GeneralSecurityException | CharacterCodingException | IllegalArgumentException failure) {
            throw invalidReference();
        } catch (ProviderException failure) {
            throw new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_RESTORE_FAILED);
        }
    }

    private Cipher cipher(int mode, byte[] nonce, String type)
            throws GeneralSecurityException, CharacterCodingException {
        if (type == null || type.isEmpty()) throw new IllegalArgumentException("Object type is required");
        ByteBuffer encodedType = StandardCharsets.UTF_8.newEncoder().encode(CharBuffer.wrap(type));
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, key, new GCMParameterSpec(128, nonce));
        cipher.updateAAD(AAD_DOMAIN);
        cipher.updateAAD(encodedType);
        return cipher;
    }

    private static ObjectReferenceException invalidReference() {
        return new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_INVALID);
    }

    private static ObjectReferenceException configurationError() {
        return new ObjectReferenceException(ObjectReferenceErrorCode.REFERENCE_CONFIGURATION);
    }
}

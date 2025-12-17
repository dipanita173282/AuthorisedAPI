package com.jcboe.otpreauthorization.utilities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AESTest {

    private static final String SALT = "1234567890123456"; // must match key length (16 bytes for AES-128)
    private static final String PLAINTEXT = "HelloWorld123";

    @Test
    void testEncryptDecryptString_success() {
        String encrypted = AES.encrypt(PLAINTEXT, SALT);
        assertNotNull(encrypted, "Encryption should not return null");

        String decrypted = AES.decryptToString(encrypted, SALT);
        assertNotNull(decrypted, "Decryption should not return null");
        assertEquals(PLAINTEXT, decrypted, "Decrypted text should match the original");
    }

    @Test
    void testEncryptDecryptLong_success() {
        Long original = 9876543210L;
        String encrypted = AES.encrypt(original.toString(), SALT);
        assertNotNull(encrypted, "Encryption should not return null");

        Long decrypted = AES.decrypt(encrypted, SALT);
        assertNotNull(decrypted, "Decryption should not return null");
        assertEquals(original, decrypted, "Decrypted long should match the original");
    }

    @Test
    void testDecrypt_invalidCipherText() {
        String invalidCipher = "invalidText";
        String result = AES.decryptToString(invalidCipher, SALT);
        assertNull(result, "Decryption should return null for invalid cipher text");

        Long longResult = AES.decrypt(invalidCipher, SALT);
        assertNull(longResult, "Decryption should return null for invalid cipher text");
    }

    @Test
    void testEncrypt_nullPlainText() {
        String result = AES.encrypt(null, SALT);
        assertNull(result, "Encryption should return null for null input");
    }

    @Test
    void testDecrypt_nullInput() {
        String result = AES.decryptToString(null, SALT);
        assertNull(result, "Decryption should return null for null input");

        Long longResult = AES.decrypt(null, SALT);
        assertNull(longResult, "Decryption should return null for null input");
    }
}

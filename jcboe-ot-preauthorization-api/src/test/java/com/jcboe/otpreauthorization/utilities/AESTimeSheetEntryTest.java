package com.jcboe.otpreauthorization.utilities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AESTimeSheetEntryTest {

    private static final String SALT = "1234567890123456"; // 16 bytes for AES-128
    private static final String PLAINTEXT = "TimesheetEntry123";

    @Test
    void testEncryptDecrypt_success() {
        String encrypted = AESTimeSheetEntry.encrypt(PLAINTEXT, SALT);
        assertNotNull(encrypted, "Encryption should not return null");

        String decrypted = AESTimeSheetEntry.decrypt(encrypted, SALT);
        assertNotNull(decrypted, "Decryption should not return null");
        assertEquals(PLAINTEXT, decrypted, "Decrypted value should match original plaintext");
    }

    @Test
    void testDecrypt_invalidCipherText() {
        String invalidCipher = "invalidText";
        String result = AESTimeSheetEntry.decrypt(invalidCipher, SALT);
        assertNull(result, "Decryption should return null for invalid cipher text");
    }

    @Test
    void testEncrypt_nullInput() {
        String result = AESTimeSheetEntry.encrypt(null, SALT);
        assertNull(result, "Encryption should return null for null input");
    }

    @Test
    void testDecrypt_nullInput() {
        String result = AESTimeSheetEntry.decrypt(null, SALT);
        assertNull(result, "Decryption should return null for null input");
    }

    @Test
    void testEncryptDecrypt_withDifferentSalt() {
        String encrypted = AESTimeSheetEntry.encrypt(PLAINTEXT, SALT);
        String wrongSalt = "wrongSalt1234567"; // same length
        String decryptedWithWrongSalt = AESTimeSheetEntry.decrypt(encrypted, wrongSalt);
        assertNull(decryptedWithWrongSalt, "Decryption with wrong salt should return null");
    }
}

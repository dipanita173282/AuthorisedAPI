/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.utilities;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * 
 * Date: 26-May-2023
 * Class: AES.java
 * Purpose: AES class use for encrypt decrypt a text.
 *
 */

public class AESTimeSheetEntry {

	private static final Logger logger = LogManager.getLogger(AESTimeSheetEntry.class);

	private AESTimeSheetEntry() {
	}

	private static final String ALGO = "AES";
	private static String algoTemp = StringUtils.substringBefore(ALGO, "/");

	/*
	 * 
	 * Date: 26-May-2023 Method: generateKey Purpose: generateKey method use for
	 * generate key using AES algorithm
	 *
	 */
	private static Key generateKey(String salt) {

		byte[] keyValue = salt.getBytes();

		return new SecretKeySpec(keyValue, ALGO);
	}

	/*
	 * Date: 26-May-2023 Method: generateKey Purpose: generateKey method use for
	 * generates secret key.
	 * 
	 */

	public static String decrypt(String cipherText, String salt) {
		try {
			Key key = generateKey(salt);
			Cipher cipher = Cipher.getInstance(algoTemp);
			cipher.init(Cipher.DECRYPT_MODE, key);
			byte[] plainText = cipher.doFinal(Base64.getDecoder().decode(cipherText));
			return new String(plainText);

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException e) {
			logger.error("An error occurred: {} ", e.getMessage());
			return null;
		}

	}

	/*
	 * Date: 01-July-2023 Method: encrypt Purpose: encrypt method use for encrypt a
	 * value.
	 * 
	 */
	public static String encrypt(String plainText, String salt) {
		try {
			Key key = generateKey(salt);
			Cipher c = Cipher.getInstance(algoTemp);
			c.init(Cipher.ENCRYPT_MODE, key);
			byte[] encVal = c.doFinal(plainText.getBytes());
			return Base64.getEncoder().encodeToString(encVal);

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException e) {
			logger.error("An error occurred: {} ", e.getMessage());
			return null;
		}
	}

}

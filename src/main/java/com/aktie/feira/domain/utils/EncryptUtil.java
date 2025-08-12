package com.aktie.feira.domain.utils;

import java.nio.charset.StandardCharsets;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author WSpagnol
 */
public class EncryptUtil {

    public static String textEncrypt(final String key, final String plainText) {

        if (StringUtil.isNullOrEmpty(plainText)) {
            return null;
        }

        try {
            var aesKey = new SecretKeySpec(key.getBytes(), "AES");
            var cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, aesKey);

            var encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

            return java.util.Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String textDecrypt(final String key, final String cipherText) {

        if (StringUtil.isNullOrEmpty(cipherText)) {
            return null;
        }

        try {
            var aesKey = new SecretKeySpec(key.getBytes(), "AES");
            var cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, aesKey);

            var decordedValue = java.util.Base64.getDecoder().decode(cipherText);
            var decValue = cipher.doFinal(decordedValue);

            return new String(decValue, StandardCharsets.UTF_8);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}

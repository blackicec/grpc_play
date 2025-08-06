package com.data.harmonizer.components;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class SecurityComponent {
    public String decrypt(String encryptedText) {
        try {
            SecretKeySpec keySpec =  new SecretKeySpec("[B@45254ac123597".getBytes(StandardCharsets.UTF_8), "AES");
            IvParameterSpec iv = this.getIVSecureRandom("AES");

            // 1. Create IvParameterSpec
            IvParameterSpec ivSpec = new IvParameterSpec(iv.getIV());

            // 2. Initialize Cipher for decryption
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding"); // Or AES/GCM/NoPadding
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

            // 3. Decode the encrypted string (assuming Base64) and decrypt
            byte[] decodedEncryptedBytes = Base64.getDecoder().decode(encryptedText);
            //byte[] decryptedBytes = cipher.doFinal(decodedEncryptedBytes);
            //byte[] actualDecryptedBytes = Arrays.copyOfRange(decryptedBytes, ivSpec.getIV().length - 2, decryptedBytes.length);

            // 4. Convert decrypted bytes to string
            //return new String(actualDecryptedBytes, StandardCharsets.UTF_8);
            return new String(decodedEncryptedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {

        }

        return null;
    }

    private IvParameterSpec getIVSecureRandom(String algorithm) throws NoSuchAlgorithmException, NoSuchPaddingException {
        SecureRandom random = SecureRandom.getInstanceStrong();
        byte[] iv = new byte[Cipher.getInstance(algorithm).getBlockSize()];
        random.nextBytes(iv);
        return new IvParameterSpec(iv);
    }
}

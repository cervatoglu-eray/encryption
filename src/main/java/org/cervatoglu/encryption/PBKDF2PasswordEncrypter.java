package org.cervatoglu.encryption;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

public class PBKDF2PasswordEncrypter extends PasswordEncrypter {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Override
    public String encrypt(String password) throws PasswordEncryptionException {
        byte[] salt = new byte[16];

        SECURE_RANDOM.nextBytes(salt);

        return encrypt(password, salt);
    }

    private String encrypt(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 128);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");

            byte[] passwordEncoded = factory.generateSecret(spec).getEncoded();

            return Base64.getEncoder().encodeToString(salt).concat(":").concat(Base64.getEncoder().encodeToString(passwordEncoded));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new PasswordEncryptionException(e);
        }
    }
}

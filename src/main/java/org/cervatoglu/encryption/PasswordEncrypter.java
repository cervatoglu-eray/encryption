package org.cervatoglu.encryption;

public abstract class PasswordEncrypter {

    public static PasswordEncrypter getInstance(PasswordEncryptionStrategy strategy) {
        return switch (strategy) {
            case PBKDF2 -> new PBKDF2PasswordEncrypter();
            case BCRYPT -> new BCryptPasswordEncrypter();
            case SCRYPT -> new SCryptPasswordEncrypter();
        };
    }

    public abstract String encrypt(String password) throws PasswordEncryptionException;
}

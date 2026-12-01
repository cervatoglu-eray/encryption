package org.cervatoglu.encryption;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptPasswordEncrypter extends PasswordEncrypter {
    @Override
    public String encrypt(String password) throws PasswordEncryptionException {
        return new BCryptPasswordEncoder().encode(password);
    }
}

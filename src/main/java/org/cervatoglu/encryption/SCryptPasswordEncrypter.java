package org.cervatoglu.encryption;

import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;

public class SCryptPasswordEncrypter extends PasswordEncrypter {
    @Override
    public String encrypt(String password) throws PasswordEncryptionException {
        return new SCryptPasswordEncoder(65536, 8, 1, 32, 16).encode(password);
    }
}

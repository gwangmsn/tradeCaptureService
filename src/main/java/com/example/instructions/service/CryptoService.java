package com.example.instructions.service;



import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CryptoService {
    @Value("${jasypt.encryptor.password}")
    private String encryptionKey;
    StringEncryptor encryptor;

    public StringEncryptor stringEncryptor() {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(encryptionKey); // Load key from properties
        encryptor.setAlgorithm("PBEWithMD5AndDES"); // You can choose a stronger algorith

        return encryptor;
    }


    public String encrypt(String plainText) {
        if (plainText == null) return null;
        return stringEncryptor().encrypt(plainText);
    }

    public String decrypt(String encryptedText) {
        if (encryptedText == null) return null;
        return stringEncryptor().decrypt(encryptedText);
    }
}


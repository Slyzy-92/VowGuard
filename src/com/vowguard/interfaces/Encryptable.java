package com.vowguard.interfaces;

public interface Encryptable {
    String encrypt(String plainText, String key);
    String decrypt(String cipherText, String key);
}
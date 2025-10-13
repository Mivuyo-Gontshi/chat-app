package com.chatapp;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String passwordHash;
    private String cellphone;
    private String firstName;
    private String lastName;

    public User(String username, String plainPassword, String cellphone, String firstName, String lastName) {
        this.username = username;
        this.passwordHash = hashPassword(plainPassword);
        this.cellphone = cellphone;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getCellphone() { return cellphone; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not supported", e);
        }
    }

    public boolean checkPassword(String plainPassword) {
        return passwordHash.equals(hashPassword(plainPassword));
    }
}
package com.chatapp;

public class User {
    private String username;
    private String password;
    private String cellphone;
    private String firstName;
    private String lastName;

    public User(String username, String password, String cellphone, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellphone = cellphone;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellphone() { return cellphone; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
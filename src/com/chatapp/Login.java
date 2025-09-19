package com.chatapp;

import java.util.regex.Pattern;

public class Login {
    private User registeredUser;
    
    private static final String CELL_PHONE_REGEX = "^\\+27[0-9]{9}$";
    
    public boolean checkUserName(String username) {
        return username != null && 
               username.length() <= 5 && 
               username.contains("_");
    }
    
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            if (Character.isDigit(c)) hasNumber = true;
            if (!Character.isLetterOrDigit(c)) hasSpecialChar = true;
        }
        
        return hasCapital && hasNumber && hasSpecialChar;
    }
    
    public boolean checkCellPhoneNumber(String cellphone) {
        return Pattern.matches(CELL_PHONE_REGEX, cellphone);
    }
    
    public String registerUser(String username, String password, String cellphone, 
                              String firstName, String lastName) {
        StringBuilder message = new StringBuilder();
        
        if (!checkUserName(username)) {
            message.append("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.\n");
        } else {
            message.append("Username successfully captured.\n");
        }
        
        if (!checkPasswordComplexity(password)) {
            message.append("Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.\n");
        } else {
            message.append("Password successfully captured.\n");
        }
        
        if (!checkCellPhoneNumber(cellphone)) {
            message.append("Cell phone number incorrectly formatted or does not contain international code.\n");
        } else {
            message.append("Cell phone number successfully added.\n");
        }
        
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellphone)) {
            registeredUser = new User(username, password, cellphone, firstName, lastName);
            message.append("User registered successfully!");
        }
        
        return message.toString();
    }
    
    public boolean loginUser(String username, String password) {
        return registeredUser != null && 
               registeredUser.getUsername().equals(username) && 
               registeredUser.getPassword().equals(password);
    }
    
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn && registeredUser != null) {
            return "Welcome " + registeredUser.getFirstName() + " " + registeredUser.getLastName() + " It is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    public User getRegisteredUser() {
        return registeredUser;
    }
}
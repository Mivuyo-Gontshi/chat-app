package com.chatapp;

import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class Login implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String CELL_PHONE_REGEX = "^\\+27[0-9]{9}$";
    private List<User> users;
    private transient User currentUser;

    public Login() {
        users = loadUsers();
    }

    public boolean checkUserName(String username) {
        return username != null && username.length() <= 5 && username.contains("_");
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasCapital = false, hasNumber = false, hasSpecialChar = false;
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

    public synchronized String registerUser(String username, String password, String cellphone, String firstName, String lastName) {
        StringBuilder message = new StringBuilder();
        if (!checkUserName(username)) {
            message.append("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.\n");
        } else if (findUserByUsername(username) != null) {
            message.append("Username already registered.\n");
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
        } else if (findUserByCellphone(cellphone) != null) {
            message.append("Cell phone number already registered.\n");
        } else {
            message.append("Cell phone number successfully added.\n");
        }
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellphone)
            && findUserByUsername(username) == null && findUserByCellphone(cellphone) == null) {
            User newUser = new User(username, password, cellphone, firstName, lastName);
            users.add(newUser);
            saveUsers();
            message.append("User registered successfully!");
        }
        return message.toString();
    }

    public synchronized boolean loginUser(String username, String password) {
        User user = findUserByUsername(username);
        if (user != null && user.checkPassword(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn && currentUser != null) {
            return "Welcome " + currentUser.getFirstName() + " " + currentUser.getLastName() + " It is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public List<User> getUsers() {
        return users;
    }

    private User findUserByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) return u;
        }
        return null;
    }

    private User findUserByCellphone(String cellphone) {
        for (User u : users) {
            if (u.getCellphone().equals(cellphone)) return u;
        }
        return null;
    }

    private void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private List<User> loadUsers() {
        File file = new File("users.dat");
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
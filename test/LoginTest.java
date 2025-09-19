package com.chatapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    @Test
    public void testRegisterUserSuccess() {
        Login login = new Login();
        String result = login.registerUser("Test_", "Password1!", "+27123456789", "", "");
        assertTrue(result.toLowerCase().contains("success"));
    }

    @Test
    public void testRegisterUserDuplicate() {
        Login login = new Login();
        login.registerUser("Test_", "Password1!", "+27123456789", "", "");
        String result = login.registerUser("Test_", "Password1!", "+27123456789", "", "");
        assertTrue(result.toLowerCase().contains("already registered") || result.toLowerCase().contains("exists") || result.toLowerCase().contains("taken"));
    }

    @Test
    public void testLoginUserSuccess() {
        Login login = new Login();
        login.registerUser("Test_", "Password1!", "+27123456789", "", "");
        boolean isLoggedIn = login.loginUser("Test_", "Password1!");
        assertTrue(isLoggedIn);
    }

    @Test
    public void testLoginUserNotRegistered() {
        Login login = new Login();
        boolean isLoggedIn = login.loginUser("Unknown_", "Password1!");
        assertFalse(isLoggedIn);
    }
}

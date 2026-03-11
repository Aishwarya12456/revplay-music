package com.main;

import com.service.AuthService;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertNotNull;


public class LoginTest {

    @Test
    public void testLogin() {
        AuthService auth = new AuthService();
        assertNotNull(auth.login("Aishwarya@gmail.com", "1234"));
    }
}

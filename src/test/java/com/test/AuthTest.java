package com.test;


import com.service.AuthService;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertFalse;

public class AuthTest {

    @Test
    public void testRegister(){

        AuthService s=new AuthService();
        assertFalse(s.register("","",""));
    }
}

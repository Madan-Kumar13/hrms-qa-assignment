package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest
        extends BaseTest {

    @Test(priority = 1)

    public void verifyLogin(){

        login();

        System.out.println(
                "Login Successful"
        );

    }

}
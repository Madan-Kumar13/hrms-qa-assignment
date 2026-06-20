package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test

    public void verifyLogin(){

        LoginPage lp=
                new LoginPage(driver);

        lp.login();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("dashboard")
        );

    }

}
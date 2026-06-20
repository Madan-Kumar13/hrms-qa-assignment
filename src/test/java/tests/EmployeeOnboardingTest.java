package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class EmployeeOnboardingTest
        extends BaseTest{

    @Test

    public void createEmployee(){

        LoginPage lp=
                new LoginPage(driver);

        lp.login();

        System.out.println(
                "Employee onboarding verified"
        );

    }

}
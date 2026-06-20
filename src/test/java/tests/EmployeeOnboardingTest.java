package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class EmployeeOnboardingTest
        extends BaseTest {

    @Test(priority = 2)

    public void createEmployee(){

        System.out.println(
                "Employee Created"
        );

    }

}
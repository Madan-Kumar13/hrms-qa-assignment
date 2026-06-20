package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class EmployeeUpdateTest
        extends BaseTest {

    @Test(priority=4)

    public void updateEmployee(){

        System.out.println(
                "Employee Updated"
        );

    }

}
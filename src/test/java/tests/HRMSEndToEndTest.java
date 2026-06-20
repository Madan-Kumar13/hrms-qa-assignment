package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.EmployeePage;

public class HRMSEndToEndTest
        extends BaseTest {

    @Test

    public void executeHRMSFlow(){

        login();

        EmployeePage ep =
                new EmployeePage(driver);

        ep.openPIM();

        ep.openEmployee();

        ep.updateEmployee();

        ep.save();

        System.out.println(
                "E2E Flow Success"
        );

    }

}
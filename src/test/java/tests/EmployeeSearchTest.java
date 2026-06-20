package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class EmployeeSearchTest
        extends BaseTest {

    @Test(priority=3)

    public void searchEmployee(){

        driver.findElement(
                By.xpath(
                        "//span[text()='PIM']"
                )
        ).click();

        System.out.println(
                "Search Complete"
        );

    }

}
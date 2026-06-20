package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class LogoutTest
        extends BaseTest {

    @Test(priority=5)

    public void logout(){

        driver.findElement(
                By.className(
                        "oxd-userdropdown-tab"
                )
        ).click();

        driver.findElement(
                By.xpath(
                        "//a[text()='Logout']"
                )
        ).click();

        System.out.println(
                "Logout Success");

    }

}
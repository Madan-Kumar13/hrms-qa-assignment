package pages;

import org.openqa.selenium.*;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){

        this.driver=driver;

    }

    By username=
            By.name("username");

    By password=
            By.name("password");

    By login=
            By.xpath("//button");

    public void login(){

        driver.findElement(username)
                .sendKeys("Admin");

        driver.findElement(password)
                .sendKeys("admin123");

        driver.findElement(login)
                .click();

    }

}
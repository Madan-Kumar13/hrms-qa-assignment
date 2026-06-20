package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import pages.LoginPage;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeSuite

    public void setup() {

        if(driver == null) {

            driver =
                    new ChromeDriver();

            driver.manage()
                    .window()
                    .maximize();

            driver.manage()
                    .timeouts()
                    .implicitlyWait(
                            Duration.ofSeconds(10)
                    );

            driver.get(
                    "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
            );
        }

    }

    public void login() {

        LoginPage lp =
                new LoginPage(driver);

        lp.login(
                "Admin",
                "admin123"
        );

    }

    @AfterSuite

    public void closeBrowser() {

        if(driver!=null) {

            driver.quit();

        }

    }

}
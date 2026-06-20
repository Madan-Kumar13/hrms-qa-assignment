package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EmployeePage {

    WebDriver driver;

    WebDriverWait wait;

    public EmployeePage(WebDriver driver) {

        this.driver = driver;

        wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15)
                );
    }

    By pim =
            By.xpath("//span[text()='PIM']");

    By employeeRow =
            By.xpath("(//div[@role='row'])[2]");

    By employeeId =
            By.xpath("(//input[contains(@class,'oxd-input')])[2]");

    By save =
            By.xpath("//button[@type='submit']");

    public void openPIM() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(pim)
        ).click();

    }

    public void openEmployee() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(employeeRow)
        ).click();

    }

    public void updateEmployee() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                employeeId
                        )
        );

        driver.findElement(
                employeeId
        ).clear();

        driver.findElement(
                employeeId
        ).sendKeys(
                "EMP101"
        );

    }

    public void save() {

        By loader =
                By.className("oxd-form-loader");

        try {

            wait.until(
                    ExpectedConditions
                            .invisibilityOfElementLocated(
                                    loader
                            )
            );

        } catch (Exception e) {

            System.out.println(
                    "Loader not found"
            );

        }

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(
                                save
                        )
        );

        driver.findElement(
                save
        ).click();

    }

}
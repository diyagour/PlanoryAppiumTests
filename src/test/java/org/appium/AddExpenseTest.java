package org.appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddExpenseTest extends BaseTest {

    @Test
    public void addExpense() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement fab = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.id("com.example.planory:id/fabAdd")
                )
        );

        fab.click();

        // Add expense details
        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.id("etAmount")
                )
        ).sendKeys("500");

        driver.findElement(AppiumBy.id("etCategory")).sendKeys("Food");
        driver.findElement(AppiumBy.id("etNote")).sendKeys("Lunch");

        driver.findElement(AppiumBy.id("btnSaveExpense")).click();

        Assert.assertTrue(
                driver.getPageSource().contains("Food"),
                "Expense not added"
        );
        System.out.println("Test Passed");
    }
}

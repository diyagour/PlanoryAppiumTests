package org.appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NotificationTest extends BaseTest {

    @Test
    public void verifyBudgetNotification() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 🔹 STEP 1: Always go to Home tab first (IMPORTANT)
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"com.example.planory:id/navigation_bar_item_icon_view\").instance(0)"
                )
        ).click();

        // 🔹 STEP 2: Wait for FAB to be visible
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.example.planory:id/fabAdd")
                )
        );

        // 🔹 STEP 3: Add high expense
        driver.findElement(AppiumBy.id("com.example.planory:id/fabAdd")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.example.planory:id/etAmount")
        ));

        driver.findElement(AppiumBy.id("com.example.planory:id/etAmount"))
                .sendKeys("100000");

        driver.findElement(AppiumBy.id("com.example.planory:id/etCategory"))
                .sendKeys("Test");

        driver.findElement(AppiumBy.id("com.example.planory:id/btnSaveExpense"))
                .click();

        // 🔹 STEP 4: Wait for WorkManager to trigger
        try { Thread.sleep(4000); } catch (Exception ignored) {}

        // 🔹 STEP 5: Open notification shade
        driver.openNotifications();

        // 🔹 STEP 6: Wait for notification text
        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[contains(@text,'Budget')]")
                )
        );

        boolean notificationFound = driver.findElement(
                By.xpath("//*[contains(@text,'Budget')]")
        ).isDisplayed();

        Assert.assertTrue(notificationFound, "Budget notification not found");
        // Close notification shade
        driver.navigate().back();

        try { Thread.sleep(2000); } catch (Exception ignored) {}
        System.out.println("Test Passed");
    }
}

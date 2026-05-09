package org.appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ExportPdfTest extends BaseTest {

    @Test
    public void verifyPdfExport() throws InterruptedException {

        Thread.sleep(3000);

        // Navigate to Stats tab (bottom navigation - 2nd icon)
        driver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView[@resource-id='com.example.planory:id/navigation_bar_item_icon_view'])[2]")
        ).click();

        Thread.sleep(2000);

        // Click Export icon in toolbar
        driver.findElement(
                AppiumBy.id("com.example.planory:id/action_export")
        ).click();

        // Use Explicit Wait for Toast
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(@text,'PDF saved')]")
        ));

        Assert.assertTrue(true, "PDF Exported Successfully");

        System.out.println("Export PDF Test Passed");
    }
}

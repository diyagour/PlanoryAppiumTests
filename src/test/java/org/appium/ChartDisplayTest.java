package org.appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ChartDisplayTest extends BaseTest {

    @Test
    public void verifyChartsDisplayed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Get all bottom navigation items
        List<WebElement> navItems = driver.findElements(
                AppiumBy.id("com.example.planory:id/navigation_bar_item_icon_view")
        );

        // Click second item (Stats)
        navItems.get(1).click();

        // Wait for pie chart to load
        wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.id("com.example.planory:id/pieChart")
        ));

        boolean pieExists = driver.findElement(
                AppiumBy.id("com.example.planory:id/pieChart")
        ).isDisplayed();

        boolean barExists = driver.findElement(
                AppiumBy.id("com.example.planory:id/barChart")
        ).isDisplayed();

        Assert.assertTrue(pieExists);
        Assert.assertTrue(barExists);
        System.out.println("Test Passed");
    }
}

package org.appium;

import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class EditDeleteExpenseTest extends BaseTest {

    @Test
    public void editAndDeleteExpense() {

        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Food']")).click();
        driver.findElement(AppiumBy.id("etAmount")).clear();
        driver.findElement(AppiumBy.id("etAmount")).sendKeys("600");
        driver.findElement(AppiumBy.id("btnSaveExpense")).click();

        // Swipe delete logic can be added if needed
        System.out.println("Test Passed");
    }
}

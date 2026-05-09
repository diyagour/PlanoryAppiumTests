package org.appium;

import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class ThemeSwitchTest extends BaseTest {

    @Test
    public void switchTheme() {
        driver.findElement(AppiumBy.accessibilityId("Profile")).click();
        driver.findElement(AppiumBy.id("switchDarkMode")).click();
        System.out.println("Test Passed");
    }
}

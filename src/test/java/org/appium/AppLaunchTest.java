package org.appium;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AppLaunchTest extends BaseTest {

    @Test
    public void verifyAppLaunch() {
        // Just verify driver session exists
        Assert.assertNotNull(driver, "Driver not initialized");
        System.out.println("Test Passed");
    }
}

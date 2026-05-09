package org.appium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BudgetRecommendationTest extends BaseTest {

    @Test
    public void verifyBudgetRecommendation() throws InterruptedException {

        // Wait for Analytics to load
        Thread.sleep(3000);

        boolean recommendationVisible = driver.getPageSource().contains("You spent")
                || driver.getPageSource().contains("total spending")
                || driver.getPageSource().contains("Good job");

        Assert.assertTrue(recommendationVisible, "Recommendation not shown");

        System.out.println("Test Passed");
    }
}

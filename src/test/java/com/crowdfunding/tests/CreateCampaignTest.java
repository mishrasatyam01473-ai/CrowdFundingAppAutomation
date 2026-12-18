package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateCampaignTest extends BaseTest {

    @Test(priority = 1)
    public void verifyCreateCampaignPendingApprovalFlow() {
        // TC04: Create a new campaign and verify Pending Admin Approval confirmation
        signInTestUser("qa.creator@example.com", "test1234");

        driver.get(BASE_URL + "/create-programme");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='title']")))
                .sendKeys("Clean Water Initiative " + System.currentTimeMillis());
        driver.findElement(By.cssSelector("textarea[name='description']"))
                .sendKeys("Automated QA test campaign to provide clean drinking water filters.");
        driver.findElement(By.cssSelector("input[name='goal']")).sendKeys("50000");

        WebElement creatorInput = driver.findElement(By.cssSelector("input[name='creator']"));
        if (creatorInput.getAttribute("value") == null || creatorInput.getAttribute("value").isBlank()) {
            creatorInput.sendKeys("QA Creator");
        }

        driver.findElement(By.cssSelector("input[name='image']"))
                .sendKeys("https://example.com/campaign-banner.jpg");
        driver.findElement(By.cssSelector("button.create-button")).click();

        WebElement successBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".success-message")));
        Assert.assertTrue(
                successBox.getText().contains("Pending Admin Approval"),
                "Expected Pending Admin Approval banner, got: " + successBox.getText()
        );
    }
}

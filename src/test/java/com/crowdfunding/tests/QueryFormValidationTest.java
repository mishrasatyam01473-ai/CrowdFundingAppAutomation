package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class QueryFormValidationTest extends BaseTest {

    @Test(priority = 1)
    public void verifyQueryFormInvalidEmailAndValidSubmission() {
        // TC05: Validate invalid email rejection and successful query submission with tracking ID
        signInTestUser("qa.query@example.com", "test1234");

        driver.get(BASE_URL + "/query-form");
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("query-name")));
        nameInput.sendKeys("QA Supporter");

        WebElement emailInput = driver.findElement(By.id("query-email"));
        emailInput.sendKeys("invalid-email");
        driver.findElement(By.cssSelector("textarea[name='message']"))
                .sendKeys("Testing support query email validation.");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement errorBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".form-error-banner")));
        Assert.assertTrue(
                errorBanner.getText().contains("Please enter a valid email address."),
                "Expected invalid email error, got: " + errorBanner.getText()
        );

        // Fix email and submit valid query
        emailInput.clear();
        emailInput.sendKeys("qa.query@example.com");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement successHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".success-heading")));
        Assert.assertEquals(successHeading.getText().trim(), "Query Submitted Successfully!");
        WebElement ticketId = driver.findElement(By.cssSelector(".ticket-id"));
        Assert.assertFalse(ticketId.getText().isBlank(), "Query tracking ID should be generated");
    }
}

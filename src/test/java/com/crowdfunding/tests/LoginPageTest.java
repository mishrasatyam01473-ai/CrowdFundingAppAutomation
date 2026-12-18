package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyUnauthenticatedRedirectAndEmptyLoginValidation() {
        // TC01: Unauthenticated root access redirects to /user-login and validates empty submit
        wait.until(ExpectedConditions.urlContains("/user-login"));
        Assert.assertEquals(driver.getTitle(), "crowd-funding-app", "Unexpected page title");

        WebElement signInTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signin-tab-btn")));
        WebElement signUpTab = driver.findElement(By.id("signup-tab-btn"));
        Assert.assertTrue(signInTab.isDisplayed(), "Sign In tab should be visible");
        Assert.assertTrue(signUpTab.isDisplayed(), "Sign Up tab should be visible");

        // Submit with empty email & passcode
        driver.findElement(By.id("auth-submit-btn")).click();
        WebElement errorBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message")));
        Assert.assertTrue(
                errorBanner.getText().contains("Please fill in all required fields."),
                "Expected empty-fields validation error, got: " + errorBanner.getText()
        );
    }
}

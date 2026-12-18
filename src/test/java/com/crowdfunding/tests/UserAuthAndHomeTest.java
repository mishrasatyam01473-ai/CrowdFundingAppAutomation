package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAuthAndHomeTest extends BaseTest {

    @Test(priority = 1)
    public void verifyUserSignUpAndHomeSections() {
        // TC02: Register a new user via Sign Up tab, verify dashboard redirect & home page sections
        String uniqueEmail = "qa.user." + System.currentTimeMillis() + "@example.com";

        wait.until(ExpectedConditions.elementToBeClickable(By.id("signup-tab-btn"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("QA Tester");
        driver.findElement(By.id("mailid")).sendKeys(uniqueEmail);
        driver.findElement(By.id("passcode")).sendKeys("test1234");
        driver.findElement(By.id("confirmPasscode")).sendKeys("test1234");
        driver.findElement(By.id("auth-submit-btn")).click();

        wait.until(ExpectedConditions.urlContains("/dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "User should land on /dashboard after signup");

        // Navigate to Home (/) and verify Hero, Featured Projects, and About sections
        driver.get(BASE_URL + "/");
        WebElement heroTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-title")));
        Assert.assertEquals(heroTitle.getText().trim(), "Fund the Future.");

        WebElement featuredSection = driver.findElement(By.id("featured-projects"));
        WebElement aboutSection = driver.findElement(By.id("about"));
        Assert.assertTrue(featuredSection.isDisplayed(), "Featured Projects section should be visible");
        Assert.assertTrue(aboutSection.isDisplayed(), "About section should be visible");
    }
}

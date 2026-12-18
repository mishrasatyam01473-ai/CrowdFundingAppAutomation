package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminPortalTest extends BaseTest {

    @Test(priority = 1)
    public void verifyAdminInvalidAndValidLoginFlow() {
        // TC06: Verify invalid admin login error and valid admin dashboard access
        driver.get(BASE_URL + "/admin-login");

        WebElement userIdInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("admin-portal-userid")));
        WebElement passcodeInput = driver.findElement(By.id("admin-portal-passcode"));

        // Invalid credentials check
        userIdInput.sendKeys("WRONG_ADMIN");
        passcodeInput.sendKeys("WRONG_PASS");
        driver.findElement(By.id("admin-submit-btn")).click();

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message")));
        Assert.assertTrue(
                errorMsg.getText().contains("Invalid Admin User ID or Password."),
                "Expected invalid admin credentials alert, got: " + errorMsg.getText()
        );

        // Valid admin credentials check
        userIdInput.clear();
        userIdInput.sendKeys("ADMIN");
        passcodeInput.clear();
        passcodeInput.sendKeys("ADMIN");
        driver.findElement(By.id("admin-submit-btn")).click();

        wait.until(ExpectedConditions.urlContains("/admin"));
        WebElement adminTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".admin-title")));
        Assert.assertEquals(adminTitle.getText().trim(), "Admin Dashboard");
        Assert.assertTrue(driver.findElement(By.cssSelector(".admin-stats-grid")).isDisplayed());
    }
}

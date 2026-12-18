package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class CampaignDiscoveryTest extends BaseTest {

    @Test(priority = 1)
    public void verifyFeaturedCampaignsAndDonateNavigation() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(BASE_URL + "/user-login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mailid")));
        emailInput.clear();
        emailInput.sendKeys("qa.discovery@example.com");
        driver.findElement(By.id("passcode")).sendKeys("test1234");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        driver.get(BASE_URL + "/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("featured-projects")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-state")));

        List<WebElement> cards = driver.findElements(By.cssSelector(".campaign-card"));
        if (!cards.isEmpty()) {
            WebElement firstCard = cards.get(0);
            String title = firstCard.findElement(By.cssSelector(".campaign-title")).getText();
            Assert.assertFalse(title.isBlank(), "Campaign card title should not be blank");
            Assert.assertTrue(firstCard.findElement(By.cssSelector(".campaign-progress-bar-fill")).isDisplayed());

            firstCard.findElement(By.cssSelector(".btn-donate-card")).click();
            wait.until(ExpectedConditions.urlContains("/donate"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/donate"), "Clicking Donate Now should open /donate");
        } else {
            WebElement emptyMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".no-campaigns-msg")));
            Assert.assertTrue(emptyMsg.isDisplayed(), "Empty state should be displayed when no active campaigns exist");
        }
    }
}

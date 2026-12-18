package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = System.getProperty("app.url", "https://crowd-funding-app-demo.vercel.app");

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        driver.get(BASE_URL);
    }

    /**
     * Authenticates a test user through the Sign In UI (which auto-registers new emails).
     */
    protected void signInTestUser(String email, String passcode) {
        driver.get(BASE_URL + "/user-login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mailid")));
        emailInput.clear();
        emailInput.sendKeys(email);

        WebElement passcodeInput = driver.findElement(By.id("passcode"));
        passcodeInput.clear();
        passcodeInput.sendKeys(passcode);

        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

package com.automationexercise.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class SignupTest extends BaseTest {

    @Test
    public void fullSignupAndRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1️⃣ Click Signup / Login
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Signup / Login"))).click();

        // 2️⃣ Enter Name & Email (Signup)
        driver.findElement(By.name("name")).sendKeys("ritesh");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("vipschavan25@gmail.com");

        driver.findElement(By.xpath("//button[contains(text(),'Signup')]")).click();

        // 3️⃣ Wait until Registration form is fully loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1")));

        // Scroll to Title
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.id("id_gender1")));

        // 4️⃣ Fill Registration Form
        driver.findElement(By.id("id_gender1")).click(); // Mr.
        driver.findElement(By.id("password")).sendKeys("vips1272");

        Select day = new Select(driver.findElement(By.id("days")));
        day.selectByValue("10");
        Select month = new Select(driver.findElement(By.id("months")));
        month.selectByValue("5");
        Select year = new Select(driver.findElement(By.id("years")));
        year.selectByValue("1995");

        driver.findElement(By.id("newsletter")).click();
        driver.findElement(By.id("optin")).click();

        // 5️⃣ Fill Address Details
        driver.findElement(By.id("first_name")).sendKeys("Ritesh");
        driver.findElement(By.id("last_name")).sendKeys("Chavan");
        driver.findElement(By.id("company")).sendKeys("MyCompany");
        driver.findElement(By.id("address1")).sendKeys("123 Main Street");
        driver.findElement(By.id("address2")).sendKeys("Near Park");
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("India");
        driver.findElement(By.id("state")).sendKeys("Maharashtra");
        driver.findElement(By.id("city")).sendKeys("Mumbai");
        driver.findElement(By.id("zipcode")).sendKeys("400001");
        driver.findElement(By.id("mobile_number")).sendKeys("9876543210");

        // 6️⃣ Scroll to Create Account button & Click
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")));
        driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")).click();

        // 7️⃣ Verify Account Created
        String successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Account Created')]"))).getText();
        Assert.assertTrue(successMsg.contains("Account Created"), "Account creation failed!");

        // 8️⃣ Click Continue
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Continue')]"))).click();

        // 9️⃣ Verify Logged in as user
        String loggedInText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]"))).getText();
        Assert.assertTrue(loggedInText.contains("ritesh"), "User not logged in!");
    }
}

package com.automationexercise.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void successfulLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Signup / Login"))).click();

        driver.findElement(By.name("email")).sendKeys("vipschavan25@gmail.com");
        driver.findElement(By.name("password")).sendKeys("vips1272");

        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        String loggedInText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Logged in as')]"))).getText();

        Assert.assertTrue(loggedInText.contains("Logged in as"), "Login failed!");
    }
}

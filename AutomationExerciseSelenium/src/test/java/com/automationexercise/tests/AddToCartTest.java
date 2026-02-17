package com.automationexercise.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login first
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Signup / Login"))).click();
        driver.findElement(By.name("email")).sendKeys("vipschavan25@gmail.com");
        driver.findElement(By.name("password")).sendKeys("vips1272");
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Home")));

        // Scroll to product
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");

        // 	 dd first product to cart
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[text()='Add to cart'])[1]"))).click();

        // Continue Shopping
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue Shopping']"))).click();

        // Go to Cart
        driver.findElement(By.linkText("Cart")).click();

        // Verify product in cart
        String cartItem = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[@class='cart_description']/h4/a"))).getText();

        Assert.assertTrue(cartItem.length() > 0, "Cart is empty!");
    }
}

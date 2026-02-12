package com.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleSearchTest {

    @Test
    public void searchBirds() throws InterruptedException {

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Maximize window
        driver.manage().window().maximize();

        // Find search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Enter text
        searchBox.sendKeys("birds");

        // Press Enter
        searchBox.submit();

        // Wait 3 seconds (for demo purpose only)
        Thread.sleep(3000);

        // Close browser
        driver.quit();
    }
}

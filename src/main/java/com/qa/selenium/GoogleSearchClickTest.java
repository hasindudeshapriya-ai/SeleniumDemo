/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 *
 * @author hasin
 */
public class GoogleSearchClickTest {
     public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Find search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Type search text
        searchBox.sendKeys("Selenium WebDriver");

        // Press Enter (simulate click search)
        searchBox.sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        // Validate title changed
        String title = driver.getTitle();

        if(title.contains("Selenium")) {
            System.out.println("Search Test PASSED");
        } else {
            System.out.println("Search Test FAILED");
        }

        driver.quit();
    }
    
}

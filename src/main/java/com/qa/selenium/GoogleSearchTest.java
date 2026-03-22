/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 *
 * @author hasin
 */
public class GoogleSearchTest {


    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // 1. Open Google
        driver.get("https://www.google.com");

        // 2. Find search box using locator (name)
        WebElement searchBox = driver.findElement(By.name("q"));

        // 3. Type text into search box
        searchBox.sendKeys("QA Automation Sri Lanka");

        Thread.sleep(2000); // wait just to see typing

        // 4. Validate title contains word "Google"
        String title = driver.getTitle();
        if(title.contains("Google")) {
            System.out.println("Assertion PASSED");
        } else {
            System.out.println("Assertion FAILED");
        }

        driver.quit();
    }    
    
}

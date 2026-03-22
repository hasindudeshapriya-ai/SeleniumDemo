/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.qa.utils.ScreenshotUtils;

public class BaseTest {

    protected WebDriver driver;

    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
    }

    public void tearDown(String testName, boolean failed) {

        if (failed && driver != null) {
            System.out.println("📸 Capturing screenshot...");
            ScreenshotUtils.capture(driver, testName);
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
    


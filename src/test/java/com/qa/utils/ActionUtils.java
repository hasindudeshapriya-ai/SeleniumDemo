/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
/**
 *
 * @author hasin
 */
public class ActionUtils {
     WebDriver driver;
    Actions actions;

    public ActionUtils(WebDriver driver) {
        this.driver = driver;
        actions = new Actions(driver);
    }

    // Hover action
    public void hover(WebElement element) {
        actions.moveToElement(element).perform();
    }


    public void pressEnter(WebElement element) {
        element.sendKeys(org.openqa.selenium.Keys.ENTER);
    }
    
}

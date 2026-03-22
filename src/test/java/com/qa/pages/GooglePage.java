/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.qa.utils.WaitUtils;
import com.qa.utils.ActionUtils;

/**
 *
 * @author hasin
 */
public class GooglePage extends BasePage {   

    public GooglePage(WebDriver driver) {
    super(driver);
}
    
    By searchBox = By.name("q");

    public void search(String text) {

    WebElement box = wait.waitForClickable(searchBox);
    box.sendKeys(text);

    action.pressEnter(box);
    }
}
    


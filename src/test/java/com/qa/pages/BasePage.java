/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.pages;

import org.openqa.selenium.WebDriver;
import com.qa.utils.WaitUtils;
import com.qa.utils.ActionUtils;

/**
 *
 * @author hasin
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WaitUtils wait;
    protected ActionUtils action;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
        action = new ActionUtils(driver);
    }
    
}

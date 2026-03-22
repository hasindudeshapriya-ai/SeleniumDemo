/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.qa.base.BaseTest;
import com.qa.pages.GooglePage;
import org.junit.jupiter.api.extension.ExtendWith;

/**
 *
 * @author hasin
 */
public class GooglePOMTest extends BaseTest {
    
@Test
public void testGoogleSearch() {

    boolean failed = false;

    try {
        setup();

        GooglePage google = new GooglePage(driver);
        google.search("Selenium POM");

        String title = driver.getTitle();

       
        assertTrue(title.contains("Google"));

     } catch (Throwable e) {
        failed = true;  
        throw e;
    } finally {
        tearDown("GooglePOMTest", failed);
    }
  }  

}   


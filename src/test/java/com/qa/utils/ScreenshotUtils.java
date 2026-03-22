/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qa.utils;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtils {

    public static void capture(WebDriver driver, String testName) {

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        try {

            // ✅ Create folder if not exists
            File folder = new File("screenshots");
            if(!folder.exists()){
                folder.mkdir();
            }

            FileUtils.copyFile(src,
                new File(folder + "/" + testName + ".png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

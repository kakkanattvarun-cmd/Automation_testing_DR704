
package org.dr704.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {

    public static String captureScreenshot(
            WebDriver driver) {

        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BASE64);
    }
}

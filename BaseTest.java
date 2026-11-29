
package org.dr704.tests;

import org.dr704.base.DriverFactory;
import org.dr704.utils.Reader;
import org.dr704.listeners.TestListener;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.getDriver();

        driver.get(Reader.BASE_URL);
    }

    public WebDriver getDriver() {

        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {

        try {

            Thread.sleep(5000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        } finally {

            DriverFactory.quitDriver();

            driver = null;
        }
    }
}

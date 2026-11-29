
package org.dr704.stepdefinitions;

import org.dr704.base.DriverFactory;
import org.dr704.utils.Reader;
import org.dr704.utils.Screenshot;
import org.dr704.utils.ExtentManager;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class Hooks {

    WebDriver driver;

    ExtentTest test;

    @Before
    public void setup(Scenario scenario) {

        test = ExtentManager.getReport()
                .createTest(scenario.getName());

        test.info("Scenario execution started");

        driver = DriverFactory.getDriver();

        driver.get(Reader.BASE_URL);
    }

    @After
    public void teardown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                test.fail("Scenario failed");

                if (driver != null) {

                    String screenshot = Screenshot
                            .captureScreenshot(driver);

                    test.fail(
                        "Failure Screenshot",
                        MediaEntityBuilder
                            .createScreenCaptureFromBase64String(
                                screenshot)
                            .build()
                    );

                    scenario.attach(
                        java.util.Base64.getDecoder()
                            .decode(screenshot),
                        "image/png",
                        "Failure Screenshot"
                    );
                }

            } else if (scenario.getStatus()
                    == io.cucumber.java.Status.PASSED) {

                test.pass("Scenario passed successfully");

            } else {

                test.skip(scenario.getStatus().toString());
            }

        } catch (Exception e) {

            if (test != null) {

                test.warning(
                        "Screenshot or reporting error");
            }

        } finally {

            ExtentManager.flushReport();

            try {

                Thread.sleep(5000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            } finally {

                DriverFactory.quitDriver();
            }
        }
    }
}

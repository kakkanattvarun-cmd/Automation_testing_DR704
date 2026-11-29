
package org.dr704.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LaunchTest extends BaseTest {

    @Test
    public void openAutomationExercise() {

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("automationexercise.com"),
                "Website was not opened successfully"
        );

        System.out.println("Website opened successfully!");
    }
}

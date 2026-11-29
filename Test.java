
package org.dr704.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",

    glue = "org.dr704.stepdefinitions",

    tags = "@regression",

    plugin = {
        "pretty",
        "html:target/regression-cucumber-report.html",
        "json:target/regression-cucumber-report.json"
    },

    monochrome = true,

    dryRun = false
)

public class Test
        extends AbstractTestNGCucumberTests {

}

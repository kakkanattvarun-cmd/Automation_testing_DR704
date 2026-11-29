
package org.dr704.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",

    glue = "org.dr704.stepdefinitions",

    tags = "@smoke",

    plugin = {
        "pretty",
        "html:target/smoke-cucumber-report.html",
        "json:target/smoke-cucumber-report.json"
    },

    monochrome = true,

    dryRun = false
)

public class SmokeRunner
        extends AbstractTestNGCucumberTests {

}

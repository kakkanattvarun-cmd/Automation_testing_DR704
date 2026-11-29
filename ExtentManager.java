
package org.dr704.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                new ExtentSparkReporter(
                    "target/reports/ExtentReport.html");

            spark.config().setDocumentTitle(
                    "DR704 Automation Report");

            spark.config().setReportName(
                    "Automation Exercise Test Report");

            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Project", "DR704 Automation Project");

            extent.setSystemInfo("Browser", "Chrome");

            extent.setSystemInfo("Tester", "Automation Tester");

            extent.setSystemInfo(
                    "Framework", "Selenium, TestNG, Cucumber");

            extent.setSystemInfo("OS",
                    System.getProperty("os.name"));
        }

        return extent;
    }

    public static synchronized void flushReport() {

        if (extent != null) {

            extent.flush();
        }
    }
}

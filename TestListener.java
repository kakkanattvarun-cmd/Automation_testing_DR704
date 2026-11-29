
package org.dr704.listeners;

import org.dr704.utils.ExtentManager;
import org.dr704.utils.Screenshot;
import org.dr704.tests.BaseTest;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestContext;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class TestListener implements ITestListener , IInvokedMethodListener {
	
	@Override
	public void afterInvocation(
	        IInvokedMethod method, ITestResult result) {

	    if (method.isTestMethod()
	            && result.getStatus() == ITestResult.FAILURE
	            && result.getInstance() instanceof BaseTest) {

	        BaseTest base = (BaseTest) result.getInstance();

	        attachFailureScreenshot(result, base.getDriver());
	    }
	}
	
	public static void attachFailureScreenshot(
	        ITestResult result, WebDriver driver) {

	    if (driver == null) {
	        return;
	    }

	    try {

	        String screenshot =
	                Screenshot.captureScreenshot(driver);

	        result.setAttribute("failureScreenshot", screenshot);

	    } catch (Exception e) {

	        System.out.println("Screenshot capture failed");
	    }
	}

    private static ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        // Cucumber scenarios are reported using Hooks
        if (!(result.getInstance() instanceof BaseTest)) {
            return;
        }

        String testName = result.getMethod()
                .getMethodName();

        Object[] parameters = result.getParameters();

        // Include Excel case ID in report
        if (parameters.length > 0) {

            testName = testName + " - " + parameters[0];
        }

        test.set(ExtentManager.getReport()
                .createTest(testName));

        test.get().info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        if (test.get() != null) {

            test.get().pass("Test passed successfully");

            test.remove();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        if (test.get() == null) {
            return;
        }

        test.get().fail(result.getThrowable());

        Object screenshot = result.getAttribute("failureScreenshot");

        if (screenshot != null) {

            test.get().fail(
                "Failure Screenshot",
                MediaEntityBuilder
                    .createScreenCaptureFromBase64String(
                        screenshot.toString())
                    .build()
            );
        }

        test.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        if (!(result.getInstance() instanceof BaseTest)) {
            return;
        }

        if (test.get() == null) {

            test.set(ExtentManager.getReport()
                .createTest(result.getMethod()
                    .getMethodName()));
        }

        test.get().skip("Test skipped");

        test.remove();
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.flushReport();
    }
}

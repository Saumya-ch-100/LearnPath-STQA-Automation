package com.learnpath.stqa.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.utils.ExtentManager;
import com.learnpath.stqa.utils.LoggerUtil;
import com.learnpath.stqa.utils.ScreenshotUtil;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener integrating ExtentReports HTML reporting and automatic screenshot capture.
 */
public class ExtentTestListener implements ITestListener {
    private static final ExtentReports EXTENT = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();
    private static final Logger LOG = LoggerUtil.getLogger(ExtentTestListener.class);

    public static ExtentTest getTest() {
        return TEST.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        String title = result.getMethod().getMethodName()
                + (description != null && !description.isBlank() ? " - " + description : "");
        ExtentTest extentTest = EXTENT.createTest(title);
        TEST.set(extentTest);
        LOG.info("=== START TEST: {} ===", title);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        WebDriver driver = BaseTest.getDriver();
        String path = ScreenshotUtil.capture(driver, "PASS_" + result.getMethod().getMethodName());
        if (path != null) {
            TEST.get().pass("Test Passed", MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        } else {
            TEST.get().log(Status.PASS, "Test Passed");
        }
        LOG.info("=== PASS TEST: {} ===", result.getMethod().getMethodName());
        TEST.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = BaseTest.getDriver();
        String path = ScreenshotUtil.capture(driver, "FAIL_" + result.getMethod().getMethodName());
        if (path != null) {
            TEST.get().fail(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        } else {
            TEST.get().fail(result.getThrowable());
        }
        LOG.error("=== FAIL TEST: {} ===", result.getMethod().getMethodName(), result.getThrowable());
        TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().skip("Test Skipped: " + result.getThrowable());
        LOG.warn("=== SKIP TEST: {} ===", result.getMethod().getMethodName());
        TEST.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
        LOG.info("Flushed ExtentReport to reports/ExtentReport.html");
    }
}

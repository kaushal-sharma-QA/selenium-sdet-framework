package com.sdet.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.sdet.utils.extentReportManager;
import com.sdet.utils.screenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class extentReportListeners implements ITestListener
{
    private static ThreadLocal<ExtentTest> extendtest = new ThreadLocal<>();
    private ExtentReports extent = extentReportManager.getInstance();

    @Override // when test method starts
    public void onTestStart(ITestResult result)
    {
        String testname = result.getMethod().getMethodName();
        String classname = result.getTestClass().getTestName();

        ExtentTest test = extent.createTest(testname,"class name : "+classname);
        extendtest.set(test);
        test.info("Test Started : "+testname);
        System.out.println(" Resports : Test Started - "+ testname);
    }
    @Override // when test method pass
    public void onTestSuccess(ITestResult result) {
        extendtest.get().pass("✅ Test PASSED: " + result.getMethod().getMethodName());
        System.out.println("📋 Report: Test passed — " + result.getMethod().getMethodName());
    }
    @Override // when test method fails
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        extendtest.get().fail("❌ Test FAILED: " + testName);
        extendtest.get().fail(result.getThrowable()); // logs the exception

        // Get driver from test instance to take screenshot
        try {
            Object testInstance = result.getInstance();

            // Get driver via reflection — works for any class
            // that has a WebDriver field named "driver"
            java.lang.reflect.Field driverField =
                    testInstance.getClass()
                            .getSuperclass()
                            .getDeclaredField("driver");
            driverField.setAccessible(true);WebDriver driver = (WebDriver) driverField.get(testInstance);

            if (driver != null) {
                // Capture Base64 screenshot — embedded in HTML
                String base64Screenshot =
                        screenshotUtils.captureBase64Screenshot(driver);

                if (base64Screenshot != null) {
                    extendtest.get().fail("Screenshot on failure:", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                    System.out.println("📸 Screenshot embedded in report");
                }

                // Also save as file
                screenshotUtils.captureScreenshot(driver, testName);
            }

        } catch (Exception e) {
            extendtest.get()
                    .warning("Could not capture screenshot: "
                            + e.getMessage());
            System.out.println("⚠️ Screenshot capture error: "
                    + e.getMessage());
        }

        System.out.println("📋 Report: Test failed — " + testName);
    }
    @Override // when test method skipped
    public void onTestSkipped(ITestResult result) {
        extendtest.get().skip("⏭️ Test SKIPPED: " + result.getMethod().getMethodName());
        System.out.println("📋 Report: Test skipped — " + result.getMethod().getMethodName());
    }

    @Override // when all test passed
    public void onFinish(ITestContext context) {
        extentReportManager.flush();
        System.out.println("📋 Report: Suite finished — HTML written");
    }

    // ---- Optional — log test description ----
    @Override
    public void onTestFailedButWithinSuccessPercentage(
            ITestResult result) {
        extendtest.get()
                .info("Test failed but within success percentage");
    }

    // Helper — get ExtentTest for current thread
    public static ExtentTest getExtentTest() {
        return extendtest.get();
    }

}

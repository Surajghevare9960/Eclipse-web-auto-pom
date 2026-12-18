package utilities;

import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseTest test) {
            ScreenshotUtils.capture(test.getDriver(), result.getMethod().getMethodName());
        }
        System.err.println("FAILED: " + result.getName() + " - " + result.getThrowable());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED: " + result.getName());
    }
}

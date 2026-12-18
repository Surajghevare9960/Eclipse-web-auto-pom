package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public final class AssertionUtils {
    private AssertionUtils() { }

    public static void assertVisible(WebDriver driver, By locator, String message) {
        Assert.assertTrue(new WaitUtils(driver).visible(locator).isDisplayed(), message);
    }

    public static void assertTextContains(String actual, String expected, String message) {
        Assert.assertTrue(actual != null && actual.contains(expected), message + " (expected to contain: " + expected + ")");
    }
}

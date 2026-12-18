package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utilities.ConfigReader;
import utilities.DriverFactory;
import utilities.TestDataUtils;

public abstract class BaseTest {
    @BeforeSuite(alwaysRun = true)
    public void prepareTestData() { TestDataUtils.ensureWorkbookSheets(); }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.createDriver();
        DriverFactory.getDriver().get(ConfigReader.get("app.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { DriverFactory.quitDriver(); }

    public WebDriver getDriver() { return DriverFactory.currentDriver(); }
}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.TestDataUtils;
import utilities.ReusableMethods;

public class LoginTest extends BaseTest {
	
    @Test(dataProvider = "loginData", dataProviderClass = TestDataUtils.class, groups = {"smoke", "login"}, priority = 1)
    public void loginWithValidCredentials(String username, String password) {
        new ReusableMethods(getDriver()).login(username, password);
        Assert.assertTrue(new DashboardPage(getDriver()).isDisplayed(), "Dashboard did not appear after login");
    }
    @Test
    public void loginWithConfiguredCredentials() {
        new ReusableMethods(getDriver()).login();
    }
}
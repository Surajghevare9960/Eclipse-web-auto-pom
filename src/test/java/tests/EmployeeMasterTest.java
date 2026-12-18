package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeeMasterPage;
import utilities.ReusableMethods;

public class EmployeeMasterTest extends BaseTest {
    @Test(groups = {"employee"}, priority = 3)
    public void verifyEmployeeMasterSearchFilters() {
        new ReusableMethods(getDriver()).login();
        EmployeeMasterPage page = new DashboardPage(getDriver()).openEmployeeMaster();
        Assert.assertTrue(page.isDisplayed(), "Employee Records section was not displayed");

        page.selectAllSearchByOptions();
        page.clickClear();
        page.selectBranch("Himmatnagar");
        page.clickCurrentEmployee();
        page.clickGo();
        Assert.assertTrue(page.isDisplayed(), "Employee Master page was lost after current-employee search");
        page.clickLeftEmployee();
        page.clickGo();
        Assert.assertTrue(page.isDisplayed(), "Employee Master page was lost after left-employee search");
        page.clickAllEmployee();
        page.clickGo();
        page.enterSearchFor("Rambalak");
        page.clickGo();
        Assert.assertTrue(page.isDisplayed(), "Employee Master page was lost after text search");
        page.clickClear();
    }
}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeeMasterPage;
import utilities.ReusableMethods;

public class EmployeeNavigationTest extends BaseTest {
    @Test(groups = {"smoke", "employee"}, priority = 2)
    public void openEmployeeMasterFromDashboard() {
        new ReusableMethods(getDriver()).login();
        EmployeeMasterPage employeeMaster = new DashboardPage(getDriver()).openEmployeeMaster();
        Assert.assertTrue(employeeMaster.isDisplayed(), "Employee Records section was not displayed");
    }
}
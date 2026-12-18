package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.EmployeeMasterPage;
import utilities.TestDataUtils;
import utilities.ReusableMethods;

public class AddEmployeeTest extends BaseTest {
    @Test(groups = {"smoke", "employee"}, priority = 4)
    public void addButtonOpensEmployeeForm() {
        new ReusableMethods(getDriver()).login();
        EmployeeMasterPage master = new DashboardPage(getDriver()).openEmployeeMaster();
        AddEmployeePage form = master.clickAdd();
        Assert.assertTrue(form.isDisplayed(), "Add Employee form was not displayed");
    }

    @Test(dataProvider = "employeeData", dataProviderClass = TestDataUtils.class, groups = {"employee"}, priority = 5)
    public void clearEmployeeForm(String initial, String firstName, String branch, String grade,
                                  String joiningDate, String shift, String designation, String department) {
        AddEmployeePage form = openAddEmployeeForm();
        fill(form, initial, firstName, branch, grade, joiningDate, shift, designation, department);
        form.clickClear();
        Assert.assertTrue(form.isDisplayed(), "Add Employee form was not displayed after clearing");
        Assert.assertTrue(form.isFirstNameCleared(), "First Name field was not cleared");
    }

    @Test(dataProvider = "employeeData", dataProviderClass = TestDataUtils.class, groups = {"employee", "write"}, priority = 6)
    public void saveEmployeeAndReturnToMaster(String initial, String firstName, String branch, String grade,
                                               String joiningDate, String shift, String designation, String department) {
        AddEmployeePage form = openAddEmployeeForm();
        fill(form, initial, firstName, branch, grade, joiningDate, shift, designation, department);
        form.clickSave();
        form.clickPopupOk();
        form.clickBack();
        Assert.assertTrue(new EmployeeMasterPage(getDriver()).isDisplayed(), "Did not return to Employee Master");
    }

    private AddEmployeePage openAddEmployeeForm() {
        new ReusableMethods(getDriver()).login();
        return new DashboardPage(getDriver()).openEmployeeMaster().clickAdd();
    }

    private void fill(AddEmployeePage form, String initial, String firstName, String branch, String grade,
                      String joiningDate, String shift, String designation, String department) {
        form.selectInitial(initial);
        form.enterFirstName(firstName + System.currentTimeMillis() % 10000);
        form.selectBranch(branch);
        form.selectGrade(grade);
        form.selectJoiningDate(joiningDate);
        form.selectShift(shift);
        form.selectDesignation(designation);
        form.selectDepartment(department);
    }
}
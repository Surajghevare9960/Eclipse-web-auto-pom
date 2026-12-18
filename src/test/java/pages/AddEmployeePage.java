package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import base.BasePage;

public class AddEmployeePage extends BasePage {
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlinitial']")
    private WebElement initial;
    @FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder2$txtF_Name']")
    private WebElement firstName;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlBranch']")
    private WebElement branch;
    @FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder2$txtalphacode']")
    private WebElement employeeCode;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlGrade']")
    private WebElement grade;
    @FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder2$wucdatejoining']")
    private WebElement dateOfJoining;
    @FindBy(css = "select.ui-datepicker-month")
    private WebElement calendarMonth;
    @FindBy(css = "select.ui-datepicker-year")
    private WebElement calendarYear;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlshift']")
    private WebElement shift;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddldesig']")
    private WebElement designation;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlJdept']")
    private WebElement department;
    @FindBy(xpath = "//input[@value='Save']")
    private WebElement saveButton;
    @FindBy(xpath = "//input[@value='Clear']")
    private WebElement clearButton;
    @FindBy(xpath = "//input[@value='Rejoin']")
    private WebElement rejoinButton;
    @FindBy(xpath = "//input[@value='Back']")
    private WebElement backButton;
    @FindBy(css = "button.swal2-confirm")
    private WebElement popupOkButton;

    public AddEmployeePage(WebDriver driver) { super(driver); }

    private void waitForProgress() {
        waits.invisible(By.id("ctl00_ContentPlaceHolder2_pnlProgress_DropShadow"));
        waits.invisible(By.id("ctl00_ContentPlaceHolder2_pnlProgress"));
        waits.invisible(By.id("ctl00_ContentPlaceHolder2_mpeProgress_backgroundElement"));
    }

    private void enterText(WebElement element, String value) {
        waitForProgress();
        waits.visible(element).clear();
        if (value != null) element.sendKeys(value);
    }

    private void selectDropdown(WebElement element, String value) {
        waitForProgress();
        new Select(waits.visible(element)).selectByVisibleText(value);
        waitForProgress();
    }

    public void selectInitial(String value) { selectDropdown(initial, value); }
    public void enterFirstName(String value) { enterText(firstName, value); }
    public void selectBranch(String value) { selectDropdown(branch, value); }
    public void enterEmployeeCode(String value) { enterText(employeeCode, value); }
    public void selectGrade(String value) { selectDropdown(grade, value); }

    public void selectJoiningDate(String date) {
        LocalDate selectedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        waitForProgress();
        waits.clickable(dateOfJoining).click();
        new Select(waits.visible(calendarMonth)).selectByValue(String.valueOf(selectedDate.getMonthValue() - 1));
        new Select(waits.visible(calendarYear)).selectByValue(String.valueOf(selectedDate.getYear()));
        By dayLocator = By.xpath("//div[contains(@class,'ui-datepicker')]//td[not(contains(@class,'ui-datepicker-other-month'))]/a[normalize-space()='" + selectedDate.getDayOfMonth() + "']");
        waits.clickable(dayLocator).click();
        waitForProgress();
    }

    public void selectShift(String value) { selectDropdown(shift, value); }
    public void selectDesignation(String value) { selectDropdown(designation, value); }
    public void selectDepartment(String value) { selectDropdown(department, value); }
    public String getFirstName() { return waits.visible(firstName).getAttribute("value"); }

    public boolean isDisplayed() { return waits.visible(firstName).isDisplayed(); }
    public boolean isFirstNameCleared() {
        String value = waits.visible(firstName).getAttribute("value");
        return isBlank(value);
    }

    public boolean areEmployeeDetailsCleared() {
        return isBlank(initial.getAttribute("value"))
                && isBlank(getFirstName())
                && isBlank(branch.getAttribute("value"))
                && isBlank(employeeCode.getAttribute("value"))
                && isBlank(grade.getAttribute("value"))
                && isBlank(dateOfJoining.getAttribute("value"))
                && isBlank(shift.getAttribute("value"))
                && isBlank(designation.getAttribute("value"))
                && isBlank(department.getAttribute("value"));
    }

    private boolean isBlank(String value) { return value == null || value.trim().isEmpty(); }
    public void clickSave() { waitForProgress(); waits.clickable(saveButton).click(); }
    public void clickClear() { waitForProgress(); waits.clickable(clearButton).click(); }
    public void clickRejoin() { waitForProgress(); waits.clickable(rejoinButton).click(); }
    public void clickPopupOk() { waits.clickable(popupOkButton).click(); }
    public void clickBack() { waitForProgress(); waits.clickable(backButton).click(); }
}
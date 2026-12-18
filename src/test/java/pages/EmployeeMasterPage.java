package pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import base.BasePage;

public class EmployeeMasterPage extends BasePage {
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlsearch']")
    private WebElement searchBy;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlSearchbranch']")
    private WebElement searchByBranch;
    @FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder2$txtEmpCodeName']")
    private WebElement employeeCodeName;
    @FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder2$txtsearch']")
    private WebElement searchFor;
    @FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder2$ddlSearchSubBranch']")
    private WebElement searchBySubBranch;
    @FindBy(xpath = "(//input[@type='radio'])[1]")
    private WebElement currentEmployee;
    @FindBy(xpath = "(//input[@type='radio'])[2]")
    private WebElement leftEmployee;
    @FindBy(xpath = "(//input[@type='radio'])[3]")
    private WebElement allEmployee;
    @FindBy(xpath = "//input[@value='Go']")
    private WebElement goButton;
    @FindBy(xpath = "//input[@value='Clear']")
    private WebElement clearButton;
    @FindBy(xpath = "//input[@value='Add']")
    private WebElement addButton;
    @FindBy(xpath = "//td[normalize-space()='Employee Records']")
    private WebElement employeeRecords;
    private static final By LOADING_OVERLAY = By.id("ctl00_ContentPlaceHolder2_mpeProgress_backgroundElement");

    public EmployeeMasterPage(WebDriver driver) { super(driver); }

    public void waitUntilLoaded() {
        waitForLoading();
        waits.visible(employeeRecords);
    }

    public boolean isDisplayed() { return waits.visible(employeeRecords).isDisplayed(); }

    private void waitForLoading() {
        waits.invisible(LOADING_OVERLAY);
    }

    public void selectAllSearchByOptions() {
        waitForLoading();
        List<String> options = new ArrayList<>();
        for (WebElement option : new Select(waits.visible(searchBy)).getOptions()) {
            String text = option.getText().trim();
            if (!text.isEmpty() && !text.equals("--Select--")) options.add(text);
        }
        for (String option : options) {
            waitForLoading();
            new Select(waits.visible(searchBy)).selectByVisibleText(option);
            waitForLoading();
        }
    }

    public void selectBranch(String value) {
        waitForLoading();
        new Select(waits.visible(searchByBranch)).selectByVisibleText(value);
        waitForLoading();
    }

    public void enterEmployeeCodeName(String value) { type(employeeCodeName, value); }
    public void enterSearchFor(String value) { type(searchFor, value); }

    public void selectSubBranch(String value) {
        waitForLoading();
        new Select(waits.visible(searchBySubBranch)).selectByVisibleText(value);
        waitForLoading();
    }

    public void clickCurrentEmployee() { click(currentEmployee); }

    public void clickLeftEmployee() { click(leftEmployee); }
    public void clickAllEmployee() { click(allEmployee); }

    public void clickGo() {
        waitForLoading();
        waits.clickable(goButton).click();
        waitForLoading();
    }

    public void clickClear() {
        waitForLoading();
        waits.clickable(clearButton).click();
        waitForLoading();
    }

    public AddEmployeePage clickAdd() {
        waitForLoading();
        waits.clickable(addButton).click();
        return new AddEmployeePage(driver);
    }
}
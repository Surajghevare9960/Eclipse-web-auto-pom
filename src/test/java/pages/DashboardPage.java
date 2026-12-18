package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import base.BasePage;

public class DashboardPage extends BasePage {
    @FindBy(xpath = "//*[normalize-space()='Employee']")
    private WebElement employeeMenu;

    @FindBy(xpath = "//a[contains(normalize-space(.),'Employee Master')]")
    private WebElement employeeMasterLink;

    public DashboardPage(WebDriver driver) { super(driver); }

    public boolean isDisplayed() { return waits.visible(employeeMenu).isDisplayed(); }

    public EmployeeMasterPage openEmployeeMaster() {
        WebElement menu = waits.visible(employeeMenu);
        new Actions(driver).moveToElement(menu).perform();
        waits.clickable(employeeMasterLink).click();
        EmployeeMasterPage page = new EmployeeMasterPage(driver);
        page.waitUntilLoaded();
        return page;
    }
}

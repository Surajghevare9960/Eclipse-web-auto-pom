package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.ReusableMethods;
import utilities.WaitUtils;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils waits;
    protected final ReusableMethods actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
        this.actions = new ReusableMethods(driver);
        PageFactory.initElements(driver, this);
    }

    protected WebElement visible(By locator) { return waits.visible(locator); }
    protected WebElement clickable(By locator) { return waits.clickable(locator); }
    protected WebElement visible(WebElement element) { return waits.visible(element); }
    protected WebElement clickable(WebElement element) { return waits.clickable(element); }
    protected void click(By locator) { actions.click(locator); }
    protected void click(WebElement element) { waits.clickable(element).click(); }
    protected void type(By locator, String value) { actions.type(locator, value); }
    protected void type(WebElement element, String value) {
        waits.visible(element).clear();
        if (value != null) element.sendKeys(value);
    }
}
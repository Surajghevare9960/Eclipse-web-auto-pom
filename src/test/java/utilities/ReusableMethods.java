package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pages.LoginPage;
import static utilities.ConfigReader.get;

public class ReusableMethods {
    private final WebDriver driver;
    private final WaitUtils waits;

    public ReusableMethods(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
    }

    public void click(By locator) { waits.clickable(locator).click(); }

    public void type(By locator, String value) {
        WebElement element = waits.visible(locator);
        element.clear();
        if (value != null) element.sendKeys(value);
    }

    public void selectByVisibleText(By locator, String value) {
        new Select(waits.visible(locator)).selectByVisibleText(value);
    }

    public void scrollIntoView(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public void login(String username, String password) {
        new LoginPage(driver).login(username, password);
    }

    public void login() {
        login(get("login.username", "admin@sandip"),
              get("login.password", "admin"));
    }
}
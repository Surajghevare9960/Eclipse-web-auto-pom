package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import base.BasePage;

public class LoginPage extends BasePage {
    @FindBy(id = "txtusename")
    private WebElement userName;

    @FindBy(id = "txtpassword")
    private WebElement password;

    @FindBy(id = "btnlogin")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) { super(driver); }

    public void login(String username, String userPassword) {
        waits.visible(userName).clear();
        userName.sendKeys(username);
        waits.visible(password).clear();
        password.sendKeys(userPassword);
        waits.clickable(loginButton).click();
    }
}

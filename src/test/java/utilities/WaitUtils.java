package utilities;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this(driver, ConfigReader.getInt("explicit.wait.seconds", 30));
    }

    public WaitUtils(WebDriver driver, int timeoutSeconds) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement visible(By locator) { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); }
    public WebElement visible(WebElement element) { return wait.until(ExpectedConditions.visibilityOf(element)); }
    public WebElement clickable(By locator) { return wait.until(ExpectedConditions.elementToBeClickable(locator)); }
    public WebElement clickable(WebElement element) { return wait.until(ExpectedConditions.elementToBeClickable(element)); }
    public boolean invisible(By locator) { return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)); }
    public void until(java.util.function.Function<? super WebDriver, ?> condition) { wait.until(condition); }
    public WebDriverWait raw() { return wait; }
}

package utilities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtils {
    private ScreenshotUtils() { }

    public static Path capture(WebDriver driver, String name) {
        if (driver == null || !(driver instanceof TakesScreenshot)) return null;
        try {
            Path directory = Path.of("target", "screenshots");
            Files.createDirectories(directory);
            String safeName = name.replaceAll("[^A-Za-z0-9._-]", "_");
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            Path destination = directory.resolve(safeName + "_" + timestamp + ".png");
            Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(), destination);
            return destination;
        } catch (IOException | RuntimeException e) {
            System.err.println("Unable to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}

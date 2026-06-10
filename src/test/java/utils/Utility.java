package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Utility {

    public static void takeScreenshot(WebDriver driver) throws IOException {
        TakesScreenshot ts=(TakesScreenshot) driver;
        File src=ts.getScreenshotAs(OutputType.FILE);
        Files.createDirectories(Path.of("screenshots"));
        Path des=Path.of("screenshots/first.png");

        Files.copy(src.toPath(),des);
    }
}

package utils;

import core.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    public static WebDriverWait getWait(){
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(5));
    }

    public static WebElement waitForClickability(By locator){
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForVisibility(By locator){
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}

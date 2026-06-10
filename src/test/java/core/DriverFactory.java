package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driver=new ThreadLocal<>();

    public static void initDriver(String browser){
        switch (browser.toLowerCase()){
            case "chrome":driver.set(new ChromeDriver());
            break;

            case "firefox": driver.set(new FirefoxDriver());
            break;

            default:driver.set(new ChromeDriver());
        }
    }

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void quitDriver(){
        driver.get().quit();
        driver.remove();
    }
}

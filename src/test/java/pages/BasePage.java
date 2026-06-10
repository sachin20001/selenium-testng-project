package pages;

import core.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class BasePage {

    public WebDriver getDriver(){
        return DriverFactory.getDriver();
    }


    public void scrollIntoView(WebElement element)
    {
        ((JavascriptExecutor)getDriver()).executeScript("argument[0].scrollIntoView(true)");
    }

    public void waitForPageLoad(){
        WebDriverWait wait=new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(wd->
                ((JavascriptExecutor)wd)
                        .executeScript("return document.readyState")
                        .equals("complete"));
    }

    public void click(By locator){
        WaitUtils.waitForClickability(locator).click();
    }

    public void type(By locator,String value){
        WaitUtils.waitForVisibility(locator).sendKeys(value);
    }
}

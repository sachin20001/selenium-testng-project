package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage extends BasePage {

    public void navigate(){
        getDriver().get("https://www.saucedemo.com/");
    }

    public void login(String username,String password){
        type(By.id("user-name"),username);
        type(By.id("password"),password);
        click(By.id("login-button"));
    }

    public void printNameOfAllProducts(){
        waitForPageLoad();

        List<WebElement> items=getDriver().findElements(By.cssSelector(".inventory_item"));

        for(WebElement item:items)
        {
            String name=item.findElement(By.cssSelector(".inventory_item_name ")).getText();
            System.out.println(name);
        }
    }
}

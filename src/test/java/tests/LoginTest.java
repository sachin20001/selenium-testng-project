package tests;

import base.BaseTest;
import core.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Utility;

import java.io.IOException;

public class LoginTest extends BaseTest {

   @Test()
    public void testA() throws IOException {
       LoginPage loginPage=new LoginPage();
       loginPage.navigate();
       loginPage.login("standard_user","secret_sauce");
       loginPage.printNameOfAllProducts();
    }

}

package base;

import core.DriverFactory;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeClass
    public void setup(){
        System.out.println("Setup before class");
    }

    @BeforeMethod
    @Parameters("browser")
    public void SetupMethod(String browser){
        DriverFactory.initDriver(browser);

        System.out.println("Driver started on:"+Thread.currentThread().getId());

    }

    @AfterMethod
    public void afterMethod(){
        DriverFactory.quitDriver();
    }

    @AfterClass
    public void tearDown(){
        System.out.println("Clean up after class");
    }
}

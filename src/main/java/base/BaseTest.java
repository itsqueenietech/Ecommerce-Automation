package base;

import utils.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setup() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get("https://automationexercise.com");
    }

    @AfterMethod
    public void tearDown() {
       // DriverFactory.quitDriver();
    }
}

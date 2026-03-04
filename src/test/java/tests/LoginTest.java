package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.clickLogin();
        loginPage.login("itsqueenie.tech@gmail.com", "queenlilly");

        System.out.println(
        	    DriverFactory.getDriver().getPageSource()
        	);
        Assert.assertTrue(loginPage.isUserLoggedIn());
    }
}

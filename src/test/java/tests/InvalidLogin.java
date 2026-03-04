package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.DriverFactory;

public class InvalidLogin extends BaseTest {
	@Test
	public void verifyInvalidLogin() {

	    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

	    loginPage.clickLogin();
	    loginPage.login("wrong@test.com", "wrongpass");

	    Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

}

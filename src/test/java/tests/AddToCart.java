package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.HomePage;
import utils.DriverFactory;

public class AddToCart {

	@Test
	public void verifyAddToCart() {

	    HomePage homePage = new HomePage(DriverFactory.getDriver());
	    CartPage cartPage = new CartPage(DriverFactory.getDriver());

	    homePage.addFirstProductToCart();
	    homePage.clickViewCart();

	    Assert.assertFalse(cartPage.getProductName().isEmpty());
	    Assert.assertFalse(cartPage.getProductPrice().isEmpty());
	}
}

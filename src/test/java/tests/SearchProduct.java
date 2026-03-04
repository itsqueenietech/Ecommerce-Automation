package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import utils.DriverFactory;

public class SearchProduct {
	@Test
	public void verifySearchProduct() {

	    HomePage homePage = new HomePage(DriverFactory.getDriver());

	    homePage.searchProduct("Dress");

	    Assert.assertTrue(homePage.isProductListDisplayed());
	}

}

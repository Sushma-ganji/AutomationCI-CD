package org.simplify3x.tests;

import java.io.IOException;

import org.simplify3x.TestComponents.BaseTest;
import org.simplify3x.TestComponents.Retry;
import org.simplify3x.pageObjects.CartPage;
import org.simplify3x.pageObjects.CheckOutPage;
import org.simplify3x.pageObjects.ConfirmationPage;
import org.simplify3x.pageObjects.ProductCatalogue;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void LoginErrorValidation() throws IOException {
		landingPage.loginApplication("sushmaganji1999@gmail.com", "Sua123!@#");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}

	@Test
	public void ProductErrorValidation() throws InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("sushmaganji1999@gmail.com", "Sushma123!@#");
		productCatalogue.getProductList();
		productCatalogue.addToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("Zarajj");
		Assert.assertFalse(match);
	}
}

package org.simplify3x.StepDefinition;

import java.io.IOException;

import org.simplify3x.TestComponents.BaseTest;
import org.simplify3x.pageObjects.CartPage;
import org.simplify3x.pageObjects.CheckOutPage;
import org.simplify3x.pageObjects.ConfirmationPage;
import org.simplify3x.pageObjects.LandingPage;
import org.simplify3x.pageObjects.ProductCatalogue;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public CheckOutPage checkoutpage;
	public ConfirmationPage confirmationPage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {

		landingPage = launchApplication();
	}

	@Given("^Login in with username (.+) and password (.+)$")
	public void Login_in_with_username_and_password(String username, String password) {

		productCatalogue = landingPage.loginApplication(username, password);
	}

	@When("^I add product \"(.+)\" to Cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		productCatalogue.getProductList();
		productCatalogue.addToCart(productName);
	}

	@And("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String prodName) {
		cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(prodName);
		Assert.assertTrue(match);
		checkoutpage = cartPage.goTocheckOut();
		checkoutpage.selectCountry("india");
		confirmationPage = checkoutpage.placeOrder();
	}

	@Then("{string} message should be displayed on confirmation Page")
	public void message_should_be_displayed_on_confirmation_Page(String string) {
		String confirmMsg = confirmationPage.getConfirmMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
		tearDown();
	}

}

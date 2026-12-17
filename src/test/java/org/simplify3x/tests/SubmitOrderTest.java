package org.simplify3x.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.simplify3x.TestComponents.BaseTest;
import org.simplify3x.pageObjects.CartPage;
import org.simplify3x.pageObjects.CheckOutPage;
import org.simplify3x.pageObjects.ConfirmationPage;
import org.simplify3x.pageObjects.LandingPage;
import org.simplify3x.pageObjects.OrderPage;
import org.simplify3x.pageObjects.ProductCatalogue;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	//

	@Test(dataProvider = "getData", groups = { "purchase" })
	public void SubmitOrder(HashMap<String, String> input) throws InterruptedException {
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		productCatalogue.getProductList();
		productCatalogue.addToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage chekoutpage = cartPage.goTocheckOut();
		chekoutpage.selectCountry("india");
		ConfirmationPage confirmationPage = chekoutpage.placeOrder();
		String confirmMsg = confirmationPage.getConfirmMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
	}

	@Test(dependsOnMethods = { "SubmitOrder" })
	public void orderHistory() {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("sushmaganji1999@gmail.com", "Sushma123!@#");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		orderPage.verifyOrdertDisplay(productName);
	}



	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\org\\simplify3x\\data\\purchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] { { "sushmaganji1999@gmail.com", "Sushma123!@#", "ZARA COAT 3" },
//				{ "ganeshganji@gmail.com", "Sushma123!@#", "ZARA COAT" } };
//	}

//	@DataProvider
//	public Object[][] getData() throws IOException {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "sushmaganji1999@gmail.com");
//		map.put("password", "Sushma123!@#");
//		map.put("product", "ZARA COAT 3");
//
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "ganeshganji@gmail.com");
//		map1.put("password", "Sushma123!@#");
//		map1.put("product", "iphone 13 pro");
//		return new Object[][] { { map }, { map1 } };
//	}

}

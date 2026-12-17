package org.simplify3x.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {

		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("sushmaganji1999@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Sushma123!@#");
		driver.findElement(By.id("login")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);

		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container"))); // Searches the
																										// DOM for the
																										// element on
																										// every polling
																										// cycle.
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); // Does not
																											// search
																											// the DOM;
																											// it checks
																											// the state
																											// of the
																											// provided
																											// element
																											// reference.

		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

		boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);

		driver.findElement(By.cssSelector(".totalRow button")).click();

		WebElement countryElement = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
		countryElement.click();
		countryElement.sendKeys("Ind");

		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-item.list-group-item span"));
		countries.stream().filter(country -> country.getText().trim().equalsIgnoreCase("India")).findFirst()
				.orElse(null).click();

		driver.findElement(By.cssSelector(".action__submit")).click();
		String confirmMsg = driver.findElement(By.cssSelector(".hero-primary")).getText();

		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

		driver.quit();

	}

}

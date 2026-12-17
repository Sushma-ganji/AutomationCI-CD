package org.simplify3x.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.simplify3x.AbstractComponents.AbstractComponet;

public class ProductCatalogue extends AbstractComponet {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toast = By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		waitForanElementToAppear(productsBy);
		return products;
	}
	
	

	public WebElement getProductByName(String productName) {
		
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);
		return prod;
	}

	public void addToCart(String productName) throws InterruptedException {
		WebElement prod = getProductByName(productName);
		Thread.sleep(2000);
		waitForanElementToBeClickable(prod.findElement(addToCart));
		prod.findElement(addToCart).click();
		waitForanElementToAppear(toast);
		waitForanElementToDisappear(spinner);
	}

}

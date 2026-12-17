package org.simplify3x.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.simplify3x.AbstractComponents.AbstractComponet;

public class OrderPage extends AbstractComponet {

	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productnames;
	
	public Boolean verifyOrdertDisplay(String productName) {
		boolean match = productnames.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}

}

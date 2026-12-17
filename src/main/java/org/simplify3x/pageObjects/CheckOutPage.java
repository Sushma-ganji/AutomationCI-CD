package org.simplify3x.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.simplify3x.AbstractComponents.AbstractComponet;

public class CheckOutPage extends AbstractComponet {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[placeholder='Select Country']")
	WebElement countryElement;

	@FindBy(css = ".ta-item.list-group-item span")
	List<WebElement> countries;

	@FindBy(css = ".action__submit")
	WebElement submit;

	public void selectCountry(String countryName) {
		countryElement.click();
		countryElement.sendKeys(countryName);

		countries.stream().filter(country -> country.getText().trim().equalsIgnoreCase(countryName)).findFirst()
				.orElse(null).click();
	}

	public ConfirmationPage placeOrder() {
		submit.click();
		return new ConfirmationPage(driver);
	}


//	String confirmMsg = driver.findElement(By.cssSelector(".hero-primary")).getText();

}

package org.simplify3x.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.simplify3x.AbstractComponents.AbstractComponet;

public class LandingPage extends AbstractComponet {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//	WebElement email = driver.findElement(By.id("userEmail"));

	@FindBy(id = "userEmail")
	WebElement useremail;

	@FindBy(id = "userPassword")
	WebElement password;

	@FindBy(id = "login")
	WebElement loginButton;

	@FindBy(css = "[class*='flyInOut']")
	WebElement errorMsg;

	public ProductCatalogue loginApplication(String user, String pass) {
		useremail.sendKeys(user);
		password.sendKeys(pass);
		loginButton.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

	public String getErrorMessage() {
		waitForanElementToAppear(errorMsg);
		return errorMsg.getText();

	}

}

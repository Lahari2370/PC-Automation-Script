package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductPricingPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductPricingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By PricingScreen = By.xpath("//h4[text()='Pricing']");
	public final By PricingTypeDropdown = By.xpath("//select[@data-testid='Pricing Type:select:control']");
	public final By AmountField = By.xpath("//input[@data-testid='Amount:currency-input:control']");
	public final By Floorprice = By.xpath("//input[@data-testid='Floor Price:currency-input:control']");
	public final By NextButton = By.xpath("//button[text()='Next']");
	
	//Labels locators
	public final By AmountLabel = By.xpath("/label[text()='Amount']");
	public final By PricingTypeLabel = By.xpath("//label[text()='Pricing Type']");
	//Error Validation
	public final By PricingTypeError = By.xpath("//div[@data-testid='Pricing Type:select:info' and text()='Cannot be blank']");
	public final By AmountError = By.xpath("//div[@data-testid='Amount:currency-input:info' and text()='Cannot be blank']");
	public final By FloorPriceError = By.xpath("//div[@data-testid='Floor Price:currency-input:info' and text()='Cannot be blank']");
	
	//Action Methods
	public String pricingScreenValidation() {
		return reusableMethods.getText(PricingScreen);
	}

	public void selectPricingType(String PricingType) {
		reusableMethods.ClickByJavaScript_Executor(PricingTypeDropdown);
		reusableMethods.selectTextOnDropDown(PricingTypeDropdown, PricingType);
	}

	public void enterTheAmount(String Amount) throws IOException {
		reusableMethods.enterText(AmountField, Amount);
	}

	public void enterFloorprice(String floorprice) throws IOException, InterruptedException {
		reusableMethods.waitForElementToBeClickable(Floorprice);
		reusableMethods.enterText(Floorprice, floorprice);
	}
	
	public void clickOnNext() throws IOException {
		reusableMethods.clickOnButton(NextButton);
	}
	public String pricingSectionLabelValidation() {
		return reusableMethods.getText(PricingScreen);
	}

	public String pricingTypeLabelValidation() {
		return reusableMethods.getText(PricingTypeLabel);
	}

	public String amountLabelValidation() {
		return reusableMethods.getText(AmountLabel);
	}
	
	//Error Validation 
	public String ValidatePricingTypeError() {
		return reusableMethods.getText(PricingTypeError);
	}
	
	public String ValidateAmountError() {
		return reusableMethods.getText(AmountError);
	}
	
	public String ValidateFloorPriceError() {
		return reusableMethods.getText(FloorPriceError);
	}
	
} 

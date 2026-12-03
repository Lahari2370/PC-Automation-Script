
package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;


public class HomePage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public HomePage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver = driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}

	// Home_Page Locators
	public final By CreatePlusIconButton = By.xpath("//span[contains(text(), 'Create')]/parent::button[@aria-haspopup='menu']");
	public final By profile = By.xpath("//button[@type='button'] //div[@shape='circle']");
	public final By Logoff = By.xpath("//span[text()='Log off']");
	public final By HomePagecheck = By.xpath("//h1[contains(text(),'Product Catalog')]");
	public final By NavigationButton = By.xpath("//button[@aria-label='Expand navigation']");
	public final By CollapseNavigation = By.xpath("//button[@aria-label='Collapse navigation']");
	public final By SegmentsFolder = By.xpath("//span[text()='Create Segment']");
	public final By ProductFolder = By.xpath("//span[text()='Products']");
	public final By PromotionFolder = By.xpath("//span[text()='Promotions']");
	public final By WedgetGetoffersFolder = By.xpath("//span[text()='Widget GetOffers']");
	public final By createPromotion = By.xpath("//span[text()='Create Promotion']");
	public final By CreateProduct = By.xpath("//span[text()='Create Product']");
	public final By createSegment = By.xpath("//span[text()='Segments']");

	// Action Methods
	public void logoutAction() {
		reusableMethods.ClickByJavaScript_Executor(profile);
		reusableMethods.ClickByJavaScript_Executor(Logoff);
		/*
		driver.findElement(profile).click();
		driver.findElement(Logoff).click(); */
	}

	public void clickOnCreatePlusIcon() {
		//driver.findElement(CreatePlusIconButton).click();
		reusableMethods.clickOnButton(CreatePlusIconButton);
	}
	
	public void clickOnCreateSegment()
	{
		//driver.findElement(createSegment).click();
		reusableMethods.clickOnButton(createSegment);
	}

	public void createSegment(String ScenarioName) throws IOException {
		//ElementActions.click(driver, createSegment, StepTracker.getStep(), ScenarioName);
		//reusableMethods.clickOnButton(createSegment);
	}

	public String HomePageValidation() {
		return reusableMethods.getText(HomePagecheck);
	}

	public void clickPlusIcon() throws IOException {
		//driver.findElement(CreatePlusIconButton).click();
		reusableMethods.clickOnButton(NavigationButton);
		reusableMethods.clickOnButton(CreatePlusIconButton);
	}

	public void clickOnCreatePromotion() {
		reusableMethods.clickOnButton(createPromotion);
	}

	public void clickOnCreateProduct() throws IOException {
		reusableMethods.clickOnButton(CreateProduct);
	}

	public void collapseNavigation() {
		reusableMethods.clickOnButton(CollapseNavigation);
	}

	public void clickOnExpandNavigationIcon() {
		driver.findElement(NavigationButton).click();

	}

	public void clickonSegmentFolder() {
		reusableMethods.clickOnButton(SegmentsFolder);
	}

	public void clickOnProductFolder() throws InterruptedException {
		reusableMethods.clickOnButton(ProductFolder);
	}

	public void clickOnPromotionFolder() throws InterruptedException {
		reusableMethods.clickOnButton(PromotionFolder);
		reusableMethods.clickOnButton(CollapseNavigation);
	}
}
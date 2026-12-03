package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class DeleteProduct {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public DeleteProduct(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver = driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}

	//Delete Functionality
		public final By DeleteProductLabel= By.xpath("//span[text()='Delete Product']");
		public final By ProductConfirmonDelete= By.xpath("//h1[text()='Are you sure you want to delete this Product? This action cannot be undone.']");
		public final By SubmitButtonforDelete= By.xpath("//button[text()='Submit']");
		public final By Ellipce= By.xpath("//button[@data-testid=':case-view:actions']");
		public final By DeleteProductButtton= By.xpath("//span[text()='Delete Product']");
		public final By ProductsFolder = By.xpath("//span[text()='Products']");
		public final By SearchIcon=By.xpath("//button[@aria-label='Search']");
		public final By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
		public final By ProductNamesinProductLandingPage=By.xpath("//div[@data-col-id='ProductName'] //a[contains(@class,'sc-iAEawV cDHOAs')]");
		
		
		
		//Action Methods
		public void ClickonDeleteProductButton() {
			reusableMethods.clickOnButton(DeleteProductButtton);
		}
		public void ClickonSubmitButtonforDelete() {
			reusableMethods.clickOnButton(SubmitButtonforDelete);
		}
		public void ClickonEllipce() {
			reusableMethods.clickOnButton(Ellipce);
		}
		public void ClickonProductsFolder() throws InterruptedException {
			reusableMethods.clickOnButton(ProductsFolder);
			Thread.sleep(3000);
		}
		
		public String ValidateProductConfirmonDelete() {
			return reusableMethods.getText(ProductConfirmonDelete);
		}
		
		public String ValidateDeleteProductLabel() {
			return reusableMethods.getText(DeleteProductLabel);
		}
		 public void clickOnSearchIcon() {
				reusableMethods.clickOnButton(SearchIcon);
			}
		public void searchProductInSearchBar(String ProductName) throws InterruptedException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementVisible(SearchBar);
			if(testcontext.ProductNameWithDate==null) {
				String productwithDate=reusableMethods.appendCurrentDate(ProductName);
			a.sendKeys(driver.findElement(SearchBar), productwithDate).keyDown(Keys.ENTER).build().perform();
			Thread.sleep(2000);
			}else {
				a.sendKeys(driver.findElement(SearchBar),testcontext.ProductNameWithDate ).keyDown(Keys.ENTER).build().perform();
				Thread.sleep(2000);
			}
			reusableMethods.Escape(driver);
		}
		
		public void clickOnRequiredProductNameInProductLandingPage(String ProductName) {
			if(testcontext.ProductNameWithDate==null) {
				String productwithDate=reusableMethods.appendCurrentDate(ProductName);
			reusableMethods.handleDynamicDropdown(driver, ProductNamesinProductLandingPage, productwithDate);
			}else {
				reusableMethods.handleDynamicDropdown(driver, ProductNamesinProductLandingPage, testcontext.ProductNameWithDate);
			}
		}
}

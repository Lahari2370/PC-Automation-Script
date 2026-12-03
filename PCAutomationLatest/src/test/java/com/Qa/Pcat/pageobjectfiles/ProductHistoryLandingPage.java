package com.Qa.Pcat.pageobjectfiles;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductHistoryLandingPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductHistoryLandingPage(WebDriver driver,ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public static By ProductHistoryLandingPageSearchBar=By.xpath("(//input[@data-testid=':list-toolbar:search-input'])[2]");
	 public static By ProductNamesinProductLandingPage=By.xpath("//div[@data-col-id='ProductName'] //a[contains(@class,'sc-iAEawV cDHOAs')]"); 
	 // Here while fetching start the i value with 1 as we don't know the header name.
	 public static By ProductHistoryLandingPageColumnNames=By.xpath("//div[@class='container'] //div[@class='sticky-header']//div[@class='header-label'] //span[@class='sc-fekXMp hQkxWe cell-content']");
	 public static By HistoryLandingPageTable=By.xpath("//div[@class='sc-iveFHk eqwJPe']");
	 public static By SearchIcon=By.xpath("//button[@aria-label='Search']");
	 public static By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	 public static By ProductSpecificationHistoryLabel=By.xpath("//h3[text()='Product Specification History']");
	 public static By DetailsScreen=By.xpath("//h2[text()='Details']");
	 //Action methods
	
	 
	 //Action Methods
	 public String validateProductHistoryScreenHeaderLabel() {
			return reusableMethods.getText(ProductSpecificationHistoryLabel);
		}
	 
	 public void validateProductHistoryLandigPageColumnNames() {
			String[] ColumnNames = { "Company", "Service Type Class", "Product Name", "Update Time", "Product Category",
					"Segment", "Created By", "Channel", "Start Date", "End Date", "Version", "Updated By" };
			List<String> ExpectedColumns = Arrays.asList(ColumnNames);
			System.out.println("Product History Landing page Column names size" + ExpectedColumns.size());
			System.out.println("Product History Landing page columns" + ExpectedColumns);
			// cm_Utls.waitforMultipleElements(driver,
			// ProductLandingPage.ProductHistoryLandingPageColumnNames);
			for (WebElement expectedColumnNames :driver.findElements(ProductHistoryLandingPageColumnNames)) {
				String actualColumnNames = expectedColumnNames.getText().trim();
				if (ExpectedColumns.contains(actualColumnNames)) {
					System.out.println("Validated column:" + actualColumnNames);
				} else {
					System.out.println("Unexpected Column Found:" + actualColumnNames);
					Assert.assertTrue(false, "Column validation failed for:" + expectedColumnNames);
				}
			}
		}
	 public void searchProductInProductHistoryLandingPage(String ProductName) throws InterruptedException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementVisible(ProductHistoryLandingPageSearchBar);
			a.sendKeys(driver.findElement(ProductHistoryLandingPageSearchBar), testcontext.ProductNameWithDate)
					.keyDown(Keys.ENTER).build().perform();
			Thread.sleep(3000);
		}
	 
	 public void clickOnSearchIcon() {
			reusableMethods.clickOnButton(SearchIcon);
		}
	 
	 public void clickOnRequiredProductNameInProductLandingPage(String ProductName) {
			reusableMethods.handleDynamicDropdown(driver, ProductNamesinProductLandingPage, testcontext.ProductNameWithDate);
			reusableMethods.waitForElementVisible(DetailsScreen);
		}
	 
}

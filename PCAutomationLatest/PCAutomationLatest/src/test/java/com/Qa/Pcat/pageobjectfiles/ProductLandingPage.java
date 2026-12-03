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

public class ProductLandingPage{
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductLandingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
	 this.driver=driver;
	 this.reusableMethods=reusableMethods;
	 this.testcontext=testcontext;
	}

	//ProductLandingPage_Locators
	 public final By ProductLandingPageTitle=By.xpath("//h1[text()='Products']");
	 public final By ProductLandingPageColumnNames=By.xpath("//div[@class='header row'] //div[@class='header-label']");   //ListOff
	 public final By Historybutton=By.xpath("//span[text()='History']");
	 public final By SearchIcon=By.xpath("//button[@aria-label='Search']");
	 public final By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	 public final By NameLabel=By.xpath("//span[text()='Name']");
	 public final By ProductNamesinProductLandingPage=By.xpath("//div[@data-col-id='ProductName'] //a[contains(@class,'sc-iAEawV cDHOAs')]"); 
	 public final By DetailsScreen=By.xpath("//h2[text()='Details']");
	 public final By ApproveButton=By.xpath("//button[text()='Approve']");
	 public final By GetApprovalLabel=By.xpath("//div[text()='Get Approval']");
	

	 //Action Methods
	 public String validateGetApprovalLabel() {
			return reusableMethods.getText(GetApprovalLabel);
		}
	 
	 public void validateColumnsNamesInProductLandingPage() throws InterruptedException {
			Thread.sleep(2000);
			List<String> expectedColumns = Arrays.asList("Company", "Service Type Class", "Product Name",
					"Product Category", "Segment", "Created By", "Channel", "Start Date", "End Date", "Version");
			for (WebElement columnElement : driver.findElements(ProductLandingPageColumnNames)) {
				String actualColumnText = columnElement.getText().trim();
				if (expectedColumns.contains(actualColumnText)) {
					System.out.println("Validated column: " + actualColumnText);
				} else {
					System.out.println("Unexpected column found: " + actualColumnText);
					Assert.assertTrue(false, "Column validation failed for: " + actualColumnText);
				}
			}
		}
	 public void clickOnSearchIcon() {
			reusableMethods.clickOnButton(SearchIcon);
		}

		public void searchProductInSearchBar(String ProductName) throws InterruptedException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementVisible(SearchBar);
			a.sendKeys(driver.findElement(SearchBar), testcontext.ProductNameWithDate).keyDown(Keys.ENTER).build().perform();
			Thread.sleep(3000);
		}
		
		public void clickOnRequiredProductNameInProductLandingPage(String ProductName) {
			reusableMethods.handleDynamicDropdown(driver, ProductNamesinProductLandingPage, testcontext.ProductNameWithDate);
			reusableMethods.waitForElementVisible(DetailsScreen);

		}
		public String validateNameLabel(String Name) {
			reusableMethods.ScrollParticularElement(NameLabel);
			return reusableMethods.getText(NameLabel);
		}
		public void ClickOnApproveButton() throws InterruptedException {
			reusableMethods.clickOnButton(ApproveButton);
			Thread.sleep(3000);
		}
		public String ValidateLandingPage(String Title) {
			return reusableMethods.getText(ProductLandingPageTitle);
		}
		
}

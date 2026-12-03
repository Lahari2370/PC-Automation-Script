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

public class PromotionLandingPage{

	//PromotionLandingPage_Locators
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionLandingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		 this.driver=driver;	
		 this.reusableMethods=reusableMethods;
		 this.testcontext=testcontext;
	}
	 //ListOff
	  public static By PromotionLandingPageColumnNames=By.xpath("//div[@class='container'] //div[@class='header row'] //div[@class='header-label'] //span[contains(@class,'cell-content')]");
	  public static By SearchIcon=By.xpath("//button[@data-testid=':list-toolbar:search-button']");
	  public static By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	  public final By PromotionsTitle=By.xpath("//h1[text()='Promotions']");
	  public final By PromotionNamesinPromoLandingPage=By.xpath("//div[@class='container']//div[@data-col-id='Name'] //a[contains(@class,'sc-iAEawV cDHOAs')]");  //listOff
	  public static By History=By.xpath("//span[text()='History']");
	  
	  //Action Methods
	  public String validatePromotionLandingPageTitle() {
			return reusableMethods.getText(PromotionsTitle);
		}
		public void ValidatePromotionLandingPageColumns() {
			List<String> expectedColumns = Arrays.asList("Service Type Class", "Customer Interaction Type", "Channel",
					"Promotion Name", "Promotion Type", "Discount", "Term", "Products", "Segment", "Created by", "Version");

			for (WebElement columnElement :driver.findElements(PromotionLandingPageColumnNames)) {
				String actualColumnText = columnElement.getText().trim();
				if (expectedColumns.contains(actualColumnText)) {
					System.out.println("Validated column: " + actualColumnText);
				} else {
					System.out.println("Unexpected column found: " + actualColumnText);
					Assert.assertTrue(false, "Column validation failed for: " + actualColumnText);
				}
			}
		}
		
		public void clickonSearchIcon() {
			reusableMethods.clickOnButton(SearchIcon);
		}
		
		public void searchwithPromotionName(String PromotionName) throws InterruptedException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementVisible(SearchBar);
			a.sendKeys(driver.findElement(SearchBar), testcontext.PromotionNameWithDate).keyDown(Keys.ENTER).build().perform();
			Thread.sleep(3000);
		}
		
		public void clickOnRequiredPromotionInTable(String promotionName) throws InterruptedException {
			reusableMethods.handleDynamicDropdown(driver, PromotionNamesinPromoLandingPage, testcontext.PromotionNameWithDate);
			Thread.sleep(2000);
		}
}

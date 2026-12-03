package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;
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
	  public final By PromotionLandingPageColumnNames=By.xpath("//div[@class='container'] //div[@class='header row'] //div[@class='header-label'] //span[contains(@class,'cell-content')]");
	  public final By SearchIcon=By.xpath("//button[@data-testid=':list-toolbar:search-button']");
	  //public final By SearchIcon=By.xpath("//button[@aria-label='Search']");
	  public final By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	  public final By PromotionsTitle=By.xpath("//h1[text()='Promotions']");
	  public final By PromotionNamesinPromoLandingPage=By.xpath("//div[@class='container']//div[@data-col-id='Name'] //a[contains(@class,'sc-iAEawV cDHOAs')]");  //listOff
	  public final By History=By.xpath("//span[text()='History']");
	  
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
		
		public void clickonSearchIcon() throws InterruptedException {
			reusableMethods.ClickByJavaScript_Executor(SearchIcon);
			Thread.sleep(3000);
		}
		
		public void searchwithPromotionName(String PromotionName) throws InterruptedException, AWTException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementLocated(SearchBar);
			if(testcontext.PromotionNameWithDate==null) {
				String PromotionWithDate = reusableMethods.appendCurrentDate(PromotionName);
			a.sendKeys(driver.findElement(SearchBar), PromotionWithDate).keyDown(Keys.ENTER).build().perform();
			}else {
				a.sendKeys(driver.findElement(SearchBar), testcontext.PromotionNameWithDate).keyDown(Keys.ENTER).build().perform();
			}
			//Thread.sleep(3000);
		}
//		if(testcontext.SegmentNameWithDate==null) {
//			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, segmentName);
//		}
//		else {
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, testcontext.SegmentNameWithDate);
//		}
//		reusableMethods.clickOnTab();
		
		public void clickOnRequiredPromotionInTable(String promotionName) throws Exception {
			Thread.sleep(2000);
			reusableMethods.waitForElementVisible(PromotionNamesinPromoLandingPage);
			if(testcontext.PromotionNameWithDate==null) {
				String PromotionWithDate = reusableMethods.appendCurrentDate(promotionName);
			reusableMethods.handleDynamicDropdown(driver, PromotionNamesinPromoLandingPage, PromotionWithDate);
			}else {
				reusableMethods.waitForElementVisible(PromotionNamesinPromoLandingPage);
				reusableMethods.handleDynamicDropdown(driver, PromotionNamesinPromoLandingPage, testcontext.PromotionNameWithDate);
			}
			Thread.sleep(2000);
		}
}

package com.Qa.Pcat.pageobjectfiles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionHistoryLandingPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionHistoryLandingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public static By HistoryPageSearchBar=By.xpath("//input[@aria-label='List Promotion History table']");
	public static By PromotionHistoryList=By.xpath("//h3[text()='Promotion History List']");
	  //ListOff
	  public static By PromotionHistoryLandingPageColumnNames=By.xpath("//div[contains(@class,'pContainer pContainerScroll')] //div[@class='header row'] //div[@class='header-label']");
	  //ListOff
	  public static By PromotionNamesInHistoryLandingPage=By.xpath("//div[@class='container']//div[@data-col-id='Name'] //a[contains(@class,'sc-iAEawV cDHOAs')]");
	  public static By PromotionDataOverrideSession=By.xpath("//h3[text()='Promotion Data Override']");
	  public static By valueInput=By.xpath("//textarea[@data-testid='Value:text-area:control']");
	  public static By HistoryPageSearchIcon=By.xpath("//button[@aria-label='Search']");
	  public final By PromotionNames=By.xpath("//div[@class='container']//div[@data-col-id='Name'] //a[contains(@class,'sc-iAEawV cDHOAs')]");  //listOff
	  public final By PromotionLandingPageTitle=By.xpath("//h1[text()='Promotions']"); 
	  
	  //Action Methods
	  public void ValidatePromotionHistoryLandingPageColumnsNames() {
			List<String> expectedColumns = Arrays.asList("Company", "Service Type Class", "Promotion Name", "Update Time",
					"Promotion Type", "Discount", "Term", "Products", "Segment", "Created by", "Channel", "Version",
					"Updated By");

			List<String> unexpectedColumns = new ArrayList<>();

			for (WebElement columnElement :driver.findElements(PromotionHistoryLandingPageColumnNames)) {
				String actualColumnText = columnElement.getText().trim();
				if (expectedColumns.contains(actualColumnText)) {
					System.out.println("Validated column: " + actualColumnText);
				} else {
					System.out.println("Unexpected column found: " + actualColumnText);
					unexpectedColumns.add(actualColumnText);
				}
			}
		}
	  public String ValidatePromoLandingTitlePage() {
		  return reusableMethods.getText(PromotionLandingPageTitle);
	  }
	  
	  public void clickonHistoryPageSearchIcon() {
			reusableMethods.clickOnButton(HistoryPageSearchIcon);
		}
	  public void searchWithPromotionNameInHistoryPage(String PromotionName) throws InterruptedException {
			Actions a = new Actions(driver);
			reusableMethods.waitForElementVisible(HistoryPageSearchBar);
			if(testcontext.PromotionNameWithDate==null) {
				String PromotionWithDate = reusableMethods.appendCurrentDate(PromotionName);
			a.sendKeys(driver.findElement(HistoryPageSearchBar), PromotionWithDate).keyDown(Keys.ENTER).build().perform();
			Thread.sleep(3000);
			}else {
				a.sendKeys(driver.findElement(HistoryPageSearchBar), testcontext.PromotionNameWithDate).keyDown(Keys.ENTER).build().perform();
				Thread.sleep(3000);
			}
		}
	  public void clickOnRequiredPromotionInTable(String PromotionName) {
		  if(testcontext.PromotionNameWithDate==null) {
				String PromotionWithDate = reusableMethods.appendCurrentDate(PromotionName);
		  reusableMethods.handleDynamicDropdown(driver, PromotionNames, PromotionWithDate);
		  }else {
			  reusableMethods.handleDynamicDropdown(driver, PromotionNames, testcontext.PromotionNameWithDate);
		  }
		}
	  public String validatePromotionHistoryListTableName() {
			return reusableMethods.getText(PromotionHistoryList);
		}
}

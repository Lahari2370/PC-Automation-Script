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

public class SegmentHistoryLandingPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentHistoryLandingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//ListOff
		 public static By SegmentHistoryLandingPageColumnNames=By.xpath("//div[@class='container'] //div[@class='sticky-header']//div[@class='header-label']");
		 //ListOff
		 public static By SegmentNamesinSegmentHistoryLandingPage=By.xpath("//div[@class='container']//div[@data-col-id='Name']//a[@class='sc-ksBlkl cZFVhC sc-iAEawV cDHOAs']");
		 
		 public static By SegmentHistoryLandingPageSearchBar=By.xpath("//input[@aria-label='List Segment History table']");
		 public static By SegmentHistoryLandingPageSearchBarInput=By.xpath("(//input[@data-testid=':list-toolbar:search-input'])[1]");
		 //
		  // Here while fetching start the i value with 1 as we don't know the header name.
		 //ListOff
		 public static By SearchIcon = By.xpath("//button[@aria-label='Search']");
		 public static By SearchBar = By.xpath("//input[@data-testid=':list-toolbar:search-input']");
		 
		 public static By HistoryButtonSegment = By.xpath("//span[@data-content='History']");
		 //Action Methods
		 public void validateSegmentHistoryLandigPageColumnNames() {
				String[] ColumnNames = { "Company", "Service Type Class", "Segment Name", "Update Time", "Created By",
						"Start Date", "End Date", "Version", "Updated By" };
				List<String> ExpectedColumns = Arrays.asList(ColumnNames);
				System.out.println("Segnemt Landing page Column names size" + ExpectedColumns.size());
				for (WebElement expectedColumnNames : driver.findElements(SegmentHistoryLandingPageColumnNames)) {
					String actualColumnNames = expectedColumnNames.getText().trim();
					if (ExpectedColumns.contains(actualColumnNames)) {
						System.out.println("Validated column:" + actualColumnNames);
					} else {
						System.out.println("Unexpected Column Found:" + actualColumnNames);
						Assert.assertTrue(false, "Column validation failed for:" + expectedColumnNames);
					}
				}
//				for(int i=0;i<Landingpage.SegmentHistoryLandingPageColumnNames.size();i++)
//				{
//					String ColumnText = Landingpage.SegmentHistoryLandingPageColumnNames.get(i).getText();
//					for(String Column:ColumnNames)
//					{
//						if(Column.contains(ColumnText))
//						{
//							System.out.println("Validated all the Segment Landing Pages"+ColumnText);
//						}
//						else
//						{
//							System.out.println("Segment Landing Pages validation got failed"+ColumnText);
//							Assert.assertTrue(false);
//						}
//					}
//				}
			}

		 public void SearchWithSegmentNameInSearchBarInHistoryPage(String SegmentName) throws InterruptedException {
				Actions a = new Actions(driver);
				reusableMethods.waitForElementVisible(SegmentHistoryLandingPageSearchBar);
				a.sendKeys(driver.findElement(SegmentHistoryLandingPageSearchBar), testcontext.SegmentNameWithDate).keyDown(Keys.ENTER).build().perform();
				Thread.sleep(2000);
			}
		 
		 public void clickOnRequiredSegmentNameInSegmentHistoryPage(String SegmentName) {
				reusableMethods.handleDynamicDropdown(driver, SegmentNamesinSegmentHistoryLandingPage,
						testcontext.SegmentNameWithDate);
			}
		 
		 public void clickOnSearchIcon() {

				reusableMethods.clickOnButton(SearchIcon);
			}
		 public void clickOnHistoryButtonSegment() {
			 
			 reusableMethods.clickOnButton(HistoryButtonSegment);
		 }

}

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

public class SegmentLandingPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentLandingPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	// SegmentLandingPage_Locators
	public final By SegmentLandingPageTitle = By.xpath("//h1[text()='Segments']");
	// ListOff
	public final By SegmentLandingPageColumnNames = By.xpath("//div[@class='header row'] //div[@class='header-label']");
	public final By SearchIcon = By.xpath("//button[@aria-label='Search']");
	public final By SearchBar = By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	public final By SegmentNamesinSegmentLandingPage = By.xpath("//div[@data-col-id='Name']//a[contains(@class,'sc-ksBlkl cZFVhC')]");
	public final By Historybutton = By.xpath("//span[text()='History']");
	public final By AllSegments=By.xpath("//h3[text()='All Segments']");

	

//Action Methods
	public String ValidateSegmentLandingPageScreen() {
//		utilities.waitForTheElementToBeVisible(driver, Landingpage.SegmentLandingPageTitle);
//		Assert.assertEquals(Landingpage.SegmentLandingPageTitle.getText(), SegmentLandingPageScreen);
		return reusableMethods.getText(SegmentLandingPageTitle);
	}

	public void ValidateSegmentLandingPageColumns() throws InterruptedException {
		Thread.sleep(3000);
		reusableMethods.waitForElementVisible(AllSegments);
		//reusableMethods.wait (driver, Landingpage.SegmentLandingPageColumnNames);
		List<String> expectedColumns = Arrays.asList("Company", "Service Type Class", "Segment Name", "Created By",
				"Start Date", "End Date", "Version");
		for (WebElement columnElement : driver.findElements(SegmentLandingPageColumnNames)) {
			String actualColumnText = columnElement.getText().trim();
			if (expectedColumns.contains(actualColumnText)) {
				System.out.println("Validated column: " + actualColumnText);
			} else {
				System.out.println("Unexpected column found: " + actualColumnText);
				Assert.assertTrue(false, "Column validation failed for: " + actualColumnText);
			}
		}

		// Optionally, check if column count matches
		Assert.assertEquals(driver.findElements(SegmentLandingPageColumnNames).size(), expectedColumns.size(),
				"Column count mismatch");
	}
	public void clickOnSearchIcon() {
		reusableMethods.clickOnButton(SearchIcon);
	}
	
	public void SearchWithSegmentNameInSearchBar(String segmentName) throws InterruptedException {
		Actions a = new Actions(driver);
		reusableMethods.waitForElementVisible(SearchBar);
		a.sendKeys(driver.findElement(SearchBar), testcontext.SegmentNameWithDate).keyDown(Keys.ENTER).build().perform();
		Thread.sleep(2000);
		}

	public void SearchWithSegmentNameInSearchBar1(String segmentName) throws InterruptedException {
		Actions a = new Actions(driver);
		reusableMethods.waitForElementVisible(SearchBar);
		if(testcontext.SegmentNameWithDate==null) {
			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
			a.sendKeys(driver.findElement(SearchBar), SegmentWithDate).keyDown(Keys.ENTER).build().perform();
		}else {
		a.sendKeys(driver.findElement(SearchBar), testcontext.SegmentNameWithDate).keyDown(Keys.ENTER).build().perform();
		Thread.sleep(2000);
		}
	}
	
//	public void selectSegmentForProduct(String segmentName) throws InterruptedException {
//		reusableMethods.waitForElementVisible(SegmentsDropdown);
//		reusableMethods.clickOnButton(SegmentsDropdown);
//		if(testcontext.SegmentNameWithDate==null) {
//			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentsDropdown, SegmentLists, segmentName);
//		}
//		else {
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentsDropdown, SegmentLists, testcontext.SegmentNameWithDate);
//		}
//	}

	public void clickOnRequiredSegmentNameInSegmentLandingPage(String SegmentName) {
		reusableMethods.handleDynamicDropdown(driver,SegmentNamesinSegmentLandingPage,
				testcontext.SegmentNameWithDate);
	}
	public void navigateBackToSegmentLandingPage() {
		driver.navigate().back();
	}

	public void clickOnHistoryOption() throws InterruptedException {
		reusableMethods.clickOnButton(Historybutton);
		Thread.sleep(3000);
	}
}

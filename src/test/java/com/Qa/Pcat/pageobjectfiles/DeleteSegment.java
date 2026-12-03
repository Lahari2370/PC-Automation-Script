package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;


public class DeleteSegment {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public DeleteSegment(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver = driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;

	}
	
	//Delete Functionality
	public final By DeleteSegmentLabel= By.xpath("//span[text()='Delete Segment']");
	public final By SegmentConfirmonDelete= By.xpath("//h1[text()='Are you sure you want to delete this segment? This action cannot be undone.']");
	public final By SubmitButtonforDelete= By.xpath("//button[text()='Submit']");
	public final By Ellipce= By.xpath("//button[@data-testid=':case-view:actions']");
	public final By DeleteSegmentButtton= By.xpath("//li[@aria-label='Delete Segment']");
	public final By SegmentsFolder = By.xpath("//span[text()='Segments']");
	public final By SearchBar = By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	public final By SearchIcon = By.xpath("//button[@aria-label='Search']");
	public final By SegmentNamesinSegmentLandingPage = By.xpath("//div[@data-col-id='Name']//a[contains(@class,'sc-ksBlkl cZFVhC')]");
	
	
	//Action Methods
	public String validateDeleteSegmentLabel() {
		return reusableMethods.getText(DeleteSegmentLabel);	
	}
	public String validateSegmentConfirmonDelete() {
		return reusableMethods.getText(SegmentConfirmonDelete);	
	}
	
	public void ClickOnDeleteButtton() {
		reusableMethods.clickOnButton(DeleteSegmentButtton);
	}
	
	public void ClickonEllipce() {
		reusableMethods.clickOnButton(Ellipce);
	}
	public void ClickonSubmitButtonforDelete() {
		reusableMethods.clickOnButton(SubmitButtonforDelete);
	}
	
	public void ClickonSegmentConfirmonDelete() {
		reusableMethods.clickOnButton(SegmentConfirmonDelete);
	}
	public void ClickonSegmentsFolder() throws InterruptedException {
		reusableMethods.clickOnButton(SegmentsFolder);
		Thread.sleep(2000);
	}
	public void clickOnSearchIcon() {
		reusableMethods.clickOnButton(SearchIcon);
	}
	
//	public void selectSegmentOverrideSession(String segmentName) throws InterruptedException, AWTException {
//		reusableMethods.waitForElementVisible(SegmentDropdownOverridepro);
//		reusableMethods.clickOnButton(SegmentDropdownOverridepro);
//		if(testcontext.SegmentNameWithDate==null) {
//			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, segmentName);
//		}
//		else {
//			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, testcontext.SegmentNameWithDate);
//		}
//		reusableMethods.clickOnTab();
//	}
	public void SearchWithSegmentNameInSearchBar(String segmentName) throws InterruptedException, AWTException {
		Actions a = new Actions(driver);
		reusableMethods.waitForElementVisible(SearchBar);
		if(testcontext.SegmentNameWithDate==null) {
			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
		a.sendKeys(driver.findElement(SearchBar), SegmentWithDate).keyDown(Keys.ENTER).build().perform();
		}else {
			a.sendKeys(driver.findElement(SearchBar), testcontext.SegmentNameWithDate).keyDown(Keys.ENTER).build().perform();
		}
		//reusableMethods.clickOnTab();
		reusableMethods.Escape(driver);
		}
	
	public void clickOnRequiredSegmentNameInSegmentLandingPage(String segmentName) {
		if(testcontext.SegmentNameWithDate==null) {
			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
		reusableMethods.handleDynamicDropdown(driver,SegmentNamesinSegmentLandingPage,SegmentWithDate);
		}else {
			reusableMethods.handleDynamicDropdown(driver,SegmentNamesinSegmentLandingPage,
					testcontext.SegmentNameWithDate);
		}
	}
	
//	public void clickOnRequiredSegmentNameInSegmentLandingPage(String SegmentName) {
//		reusableMethods.handleDynamicDropdown(driver,SegmentNamesinSegmentLandingPage,
//				testcontext.SegmentNameWithDate);
//	}
}

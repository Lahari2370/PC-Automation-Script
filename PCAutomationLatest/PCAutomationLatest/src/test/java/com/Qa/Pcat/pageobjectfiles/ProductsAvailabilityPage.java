package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductsAvailabilityPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductsAvailabilityPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By SegmentsDropdown = By.xpath("//input[@data-testid='Segments:combo-box:control']");
	public final By SegmentLists = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOf
	public final By AvailabilityScreen = By.xpath("//h4[text()='Availability']");
	public final By AllChannels = By.xpath("//label[text()='All Channels']");
	public final By PreviousButton = By.xpath("//button[text()='Previous']");
	public final By NextButton = By.xpath("//button[text()='Next']");
	
	
	//Labels locators
	public final By DefineScreenNextButtonLabel = By.xpath("//button[text()='Next']");
	public final By AllSegmentCheckBoxLabel = By.xpath("//label[text()='All Segments']");
	public final By SegmentDropdownLabel = By.xpath("//label[text()='Segments']");
	public final By AllChannelsCheckboxLabel = By.xpath("//label[text()='All Channels']");
	public final By ChannelsDropdownLabel = By.xpath("//label[text()='Channels']");
	public final By PreviousButtonLabel = By.xpath("//button[text()='Previous']");
	
	//Action Methods
	public String availabilityScreenValidation() {
		return reusableMethods.getText(AvailabilityScreen);
	}
	public void selectSegmentForProduct(String segmentName) throws InterruptedException {
		reusableMethods.waitForElementVisible(SegmentsDropdown);
		reusableMethods.clickOnButton(SegmentsDropdown);
		if(testcontext.SegmentNameWithDate==null) {
			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
			reusableMethods.handleDynamicDropdownWithTyping(SegmentsDropdown, SegmentLists, segmentName);
		}
		else {
			reusableMethods.handleDynamicDropdownWithTyping(SegmentsDropdown, SegmentLists, testcontext.SegmentNameWithDate);
		}
	}
//	reusableMethods.clickOnButton(ProductsDropdown);
//	if(testcontext.ProductNameWithDate==null)
//	{
//		String productwithDate=reusableMethods.appendCurrentDate(ProductName);
//		reusableMethods.handleDynamicDropdownWithTyping(ProductsDropdown, ProductDropdownValues, productwithDate);
//	}
//	else
//	{
//
//	reusableMethods.handleDynamicDropdownWithTyping(ProductsDropdown, ProductDropdownValues, testcontext.ProductNameWithDate);
	
	
	public void clickOnPrevious() {
		reusableMethods.clickOnButton(PreviousButton);
	}
	public void clickOnNext()
	{
	reusableMethods.clickOnButton(NextButton);
	}
	
	public String allSegmentsLabelValidation(String seg) {

		return reusableMethods.getText(AllSegmentCheckBoxLabel);
	}

	public String segmentsDropdownLabelValidation(String seg) {
		return reusableMethods.getText(SegmentDropdownLabel);
	}
	
	public String allChannelsCheckboxLabelValidation(String ac) {
		return reusableMethods.getText(AllChannelsCheckboxLabel);
	}

	public String previousLabelValidation(String pre) {
		return reusableMethods.getText(PreviousButtonLabel);
	}

}

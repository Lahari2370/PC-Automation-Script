package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionSegmentsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionSegmentsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	 public static By appliestoSegmentsDropdown=By.xpath("//input[@data-testid='Applies To Segments:combo-box:control']");//--> used to Click on dropdown field
	 public static By appliestoSegmetsDropdownValues=By.xpath("//li[@data-testid=':menu-item:']");     //ListOff
	 public static By AppliesToSegmentDropdown=By.xpath("//div[@data-testid=':menu:']//ul[@role='listbox']");
	 public static By AllSegmentsCheckbox=By.xpath("//label[text()='All Segments']");
	 public static By SegmentLists=By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']");           //ListOff
	 public static By SegmentScreen=By.xpath("//h4[text()='Segments']");
	 public static By SegmentsDropdown=By.xpath("//input[@data-testid='Segments:combo-box:control']");
	 public static By Next=By.xpath("//button[text()='Next']");
	 
	 //Action Methods
	 public String validateSegmentsScreen() {
			return reusableMethods.getText(SegmentScreen);
		}
	 
	 public void selectSegmemntFromDropdown(String segmentvalue) throws InterruptedException {
			reusableMethods.clickOnButton(appliestoSegmentsDropdown);
			if(testcontext.SegmentNameWithDate==null)
			{
				String Segmentname=reusableMethods.appendCurrentDate(segmentvalue);
				reusableMethods.handleDynamicDropdownWithTyping(appliestoSegmentsDropdown, appliestoSegmetsDropdownValues, Segmentname);
			}
			else
			{
			reusableMethods.handleDynamicDropdownWithTyping(appliestoSegmentsDropdown, appliestoSegmetsDropdownValues, testcontext.SegmentNameWithDate);
			// utils.handleDynamicDropdown(CreatePromotion_Locators.appliestoSegmetsDropdownValues,
			// TestDataStore.segmentNameWithDate);
			}
		}

}

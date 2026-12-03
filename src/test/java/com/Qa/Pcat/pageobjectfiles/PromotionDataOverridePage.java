package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionDataOverridePage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionDataOverridePage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//Override Session
		 public final By AddOfferDataOverride=By.xpath("//button[@aria-label='Add a new record']");
		 public final By PriorityOverridePromo=By.xpath("//input[@aria-label='Priority. ']");
		 public final By TypeDropdown=By.xpath("//select[@data-testid='Type:select:control']");
		 public final By TypeDropdownValues=By.xpath("//select[@data-testid='Type:select:control']//option");
		 public final By FieldDropdown=By.xpath("//select[@data-testid='Field:select:control']");
		 public final By FieldDropdownValues=By.xpath("//select[@label='Field']//option");
		 public final By ValueforValue=By.xpath("//textarea[@data-testid='Value:text-area:control']");
		 public final By SegmentDropdownOverride=By.xpath("//input[@data-testid='Applies To Segments:combo-box:control']");
		 public final By SubmitOverride=By.xpath("//button[text()='Submit']");
		 public final By PrioityOverridepromoLabel=By.xpath("//label[text()='Priority']");
	     public final By goToReveiwButton=By.xpath("//button[text()='Go to Review']");
	     public final By NextButton=By.xpath("//button[text()='Next']");
	     public final By PromotionDataOverrideSession=By.xpath("//h3[text()='Promotion Data Override']");
	     public final By SubmitButton=By.xpath("//button[text()='Submit']");
	     public final By workstatus=By.xpath("(//span[text()='Resolved-Completed'])[1]");
	     public final By SegmentDropdownOverridepro = By.xpath("//input[@data-testid='Applies To Segments:combo-box:control']");
	 	 public final By SegmentLists = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOf
	     
			// Action Methods
			public void selectSegmentForOverrideSection(String segmentvalue) throws InterruptedException {
				reusableMethods.clickOnButton(SegmentDropdownOverride);
				if(testcontext.SegmentNameWithDate==null) {
					String Segmentname=reusableMethods.appendCurrentDate(segmentvalue);
					reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverride, SegmentLists, Segmentname);
				}
				else {
				reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverride, SegmentLists, testcontext.SegmentNameWithDate);
				}
	 	}
			
		public void selectFieldValue(String Field) throws InterruptedException {
			reusableMethods.waitForElementToBeClickable(FieldDropdown);
			reusableMethods.clickOnButton(FieldDropdown);
			Thread.sleep(2000);
			reusableMethods.handleDynamicDropdown(driver, FieldDropdownValues, Field);
		}

		public void enterValueforValue(String Value) throws IOException {
			reusableMethods.enterText(ValueforValue, Value);
		}

		public void clickOngoToReviewButton() {
			reusableMethods.clickOnButton(goToReveiwButton);
		}

		public void ClickOnAddOverrideData() throws IOException {
			reusableMethods.clickOnButton(AddOfferDataOverride);
		}

		public void EnterPriorityOverride(String priority) throws IOException {
			reusableMethods.enterText(PriorityOverridePromo, priority);
		}

		public void ClickOnSubmitOverride() throws InterruptedException {
			reusableMethods.waitForElementToBeClickable(SubmitOverride);
			//reusableMethods.clickOnButton(SubmitOverride);
			reusableMethods.clickByJS(SubmitOverride);
			Thread.sleep(2000);
		}
	 	public String PriorityOverrideLabel(String priority) {
	 		return reusableMethods.getText(PrioityOverridepromoLabel);
	 	}
	 	public void clickOnSubmit() throws IOException {
			reusableMethods.clickOnButton(SubmitButton);
		}
	 	public void selectSegmentOverrideSession(String segmentName) throws InterruptedException, AWTException {
			reusableMethods.waitForElementVisible(SegmentDropdownOverridepro);
			reusableMethods.clickOnButton(SegmentDropdownOverridepro);
			if(testcontext.SegmentNameWithDate==null) {
				String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
				reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, segmentName);
			}
			else {
				reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, testcontext.SegmentNameWithDate);
			}
			reusableMethods.clickOnTab();
		}
		
		public String checkWorkStatus() {
			return reusableMethods.getText(workstatus);
		}
		public void selectTypeValueDropdown(String Type) {
			reusableMethods.clickOnButton(TypeDropdown);
			reusableMethods.handleDynamicDropdown(driver, TypeDropdownValues, Type);
		}
		public String validatePromotionDataOverride() {
			return reusableMethods.getText(PromotionDataOverrideSession);
		}
}

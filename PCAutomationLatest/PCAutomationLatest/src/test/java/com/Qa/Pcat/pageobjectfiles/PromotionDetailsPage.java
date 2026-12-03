package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	 public final By PromotionDetailsScreen=By.xpath("//span[text()='Promotion Details']");
	 public final By AllCompanies=By.xpath("//label[text()='All Companies']");
	 public final By AllServiceTypeClasses=By.xpath("//label[text()='All Service Type Classes']");
	 public final By AllCustomerInteractionType=By.xpath("//label[text()='All Customer Interaction Type']");
	 public final By AllProductTypes=By.xpath("//label[text()='All Product Type']");
	 public final By Customer_InteractionType_Drowpdown=By.xpath("//input[@data-testid='Customer Interaction Type:combo-box:control']");
	 public final By Customer_InteractionType_Drowpdown_Values=By.xpath("//ul[@role='listbox']//li[@data-testid=':menu-item:']");   //ListOff
	 public final By Promotion_Details_Screen=By.xpath("//h4[text()='Promotion Details']");
	 public final By displayPriority=By.xpath("//input[@data-testid='Display Priority:number-input:control']");
	 public final By PromotionShortDescription=By.xpath("//input[@data-testid='Promotion Short Description:input:control']");
	 public final By CartPriority=By.xpath("//input[@data-testid='Cart Priority:number-input:control']");
	 public final By LegacyID=By.xpath("//input[@data-testid='Legacy ID:input:control']");
	 public final By PromotionName=By.xpath("//input[@data-testid='Name:input:control']");
	 public final By PromotionType_Dropdown=By.xpath("//select[@data-testid='Promotion Type:select:control']");   //ListOff
	 public final By promotionType_Values=By.xpath("//select[@data-testid='Promotion Type:select:control']/option");
	 public final By AllChannels=By.xpath("//label[text()='All Channels']");
	 public final By NextButton=By.xpath("//button[text()='Next']");
	 
	 //Action Methods
	 public void clickOnAllCompanies() {
		 reusableMethods.clickOnButton(AllCompanies);
	 }
	 public void ClickOnAllServiceTypeClasses() {
		 reusableMethods.clickOnButton(AllServiceTypeClasses);
	 }
	 public void ClickOnAllCustomerInteractionType() {
		 reusableMethods.clickOnButton(AllCustomerInteractionType);
	 }
	 public void ClickOnAllProductTypes() {
		 reusableMethods.clickOnButton(AllProductTypes);
	 }
	 public void enterPromotionShortDescription(String PshortDescription) throws IOException {
		     reusableMethods.enterText(PromotionShortDescription, PshortDescription);
		}
		public void enterCartPriority(String cartpriorty) throws IOException {
			reusableMethods.enterText(CartPriority, cartpriorty);
		}

		public void enterLegacyId(String legacyID) throws IOException {
			reusableMethods.enterText(LegacyID, legacyID);
		}
		
		public String validatePromotionDetailsScreen() {
			return reusableMethods.getText(Promotion_Details_Screen);
		}
		
		public void selectInteractionValue(String InteractionType) {
			reusableMethods.clickOnButton(Customer_InteractionType_Drowpdown);
			reusableMethods.handleDynamicDropdown(driver, Customer_InteractionType_Drowpdown_Values, InteractionType);
			
		}
		
		public void enterDisplayPriority(String Displypriority) throws IOException {
			reusableMethods.enterText(displayPriority, Displypriority);
		}
		
		public void enterPromotionName(String promotionName) {
			//Storing the promotion name with current date and we stored testcontext.PromotionNameWithCurrentDate to share multiple places.
			testcontext.PromotionNameWithDate = reusableMethods.appendCurrentDate(promotionName);
			reusableMethods.enterText(PromotionName, testcontext.PromotionNameWithDate);
		}

		public void selectPromotionType(String promotionType) {
			reusableMethods.clickOnButton(PromotionType_Dropdown);
			reusableMethods.handleDynamicDropdown(driver, promotionType_Values, promotionType);
		}

		public void enableAllChannelCheckBox() throws IOException {
			reusableMethods.clickOnButton(AllChannels);
		}

		public void clickOnNext() throws IOException {
			
			reusableMethods.clickOnButton(NextButton);

		}
		
}

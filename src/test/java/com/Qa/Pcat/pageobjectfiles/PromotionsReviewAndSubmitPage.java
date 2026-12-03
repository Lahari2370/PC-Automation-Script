package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionsReviewAndSubmitPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionsReviewAndSubmitPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
		
	
	 public final By GoToReviewButton=By.xpath("//button[text()='Go to Review']");
	 public final By ReveiwAndSubmitScreen=By.xpath("//div[text()='Review & Submit']");
	
	 
	 //Action Methods
	
	 public void clickOnGoToReview() {
		 reusableMethods.ClickByJavaScript_Executor(GoToReviewButton);
	 }
	 
		public String validateReveiwPage() {
			return reusableMethods.getText(ReveiwAndSubmitScreen);
		}
}

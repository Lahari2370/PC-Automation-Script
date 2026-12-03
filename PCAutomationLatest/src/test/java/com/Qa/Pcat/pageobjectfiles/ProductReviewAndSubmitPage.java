package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductReviewAndSubmitPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductReviewAndSubmitPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By GoToReviewButton = By.xpath("//button[text()='Go to Review']");
	public final By SubmitForApprovalButton = By.xpath("//button[text()='Submit for approval']");
	public final By ReveiwAndSubmit = By.xpath("//div[text()='Review & Submit']");
	public final By CloseWithoutSavingLabel = By.xpath("//button[text()='Close without Saving']");
	public final By SaveForLaterLabel = By.xpath("//button[text()='Save for later']");
	public final By NextButton = By.xpath("//button[text()='Next']");
	//Label Locator
	public final By SubmitforapprovalLabel = By.xpath("//button[text()='Submit for approval']");
	public final By ReviewSubmitStageLabel = By.xpath("//span[text()='Review & Submit']");
	
	//Action Methods
	public String validateReviewAndSubmitScreen(String ReviewAndSubmit) {
		return reusableMethods.getText(ReveiwAndSubmit);
	}
	public void clickOnNext() throws IOException {
		reusableMethods.clickOnButton(NextButton);;
	}
	public void submitForApproval() {
		reusableMethods.ScrollParticularElement(SubmitForApprovalButton);
		reusableMethods.clickOnButton(SubmitForApprovalButton);;
	}
	public String submitForApprovalLabelValidation() {
		
		return reusableMethods.getText(SubmitforapprovalLabel);
	}
	public String closeWithoutSavingLabelValidation() {
		return reusableMethods.getText(CloseWithoutSavingLabel);
	}

	public String saveForLaterLabelValidation() {
		return reusableMethods.getText(SaveForLaterLabel);
	}
	public void ClickOnGoToReview() {
		reusableMethods.waitForElementVisible(GoToReviewButton);
		 reusableMethods.ClickByJavaScript_Executor(GoToReviewButton);
		// reusableMethods.clickOnButton(GoToReviewButton);
	}
}

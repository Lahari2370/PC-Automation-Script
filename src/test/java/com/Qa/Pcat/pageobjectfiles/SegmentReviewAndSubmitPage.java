package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentReviewAndSubmitPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentReviewAndSubmitPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext)
	{
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//Reveiw & Submit Screen
	     public final By reviewScreen=By.xpath("//div[text()='Review & Submit']");
		 public final By Submit_For_Approval=By.xpath("//button[text()='Submit for Approval']");
		 public final By WorkStatus=By.xpath("//span[@data-testid=':status:'] //span[@aria-hidden='true']");
		 
		 public String ValidateReviewAndSubmitScreen() {
				return reusableMethods.getText(reviewScreen);
			}
		 public void submitForApprove() throws IOException {
			reusableMethods.clickOnButton(Submit_For_Approval);
			}
		 public String submitForApprovalButtonLabelValidation() {
				return reusableMethods.getText(Submit_For_Approval);
			}
		 public String WorkStatusValidation() throws InterruptedException {
			 Thread.sleep(2000);
			return reusableMethods.getText(WorkStatus);
		 }
}

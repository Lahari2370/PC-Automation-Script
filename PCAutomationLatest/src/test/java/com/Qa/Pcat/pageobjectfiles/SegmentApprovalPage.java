package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentApprovalPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentApprovalPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By Go=By.xpath("//button[text()='Go']");
	public final By ApprovalScreen=By.xpath("//span[text()='Approval']");
	public final By hiddenelement=By.xpath(".sc-gswNZR.dvDcYe.sc-dkrFOg.ijszRw");
	public final By WorkStatus=By.xpath("//span[@data-testid=':status:'] //span[@aria-hidden='true']");
	 
	 public void goButton() throws IOException {
			reusableMethods.clickOnButton(Go);
		}
	 public String approvalScreenValidation() {
			return reusableMethods.getText(ApprovalScreen);
		}
	 public String WorkStatusValidation() {
		 reusableMethods.WaitForEnterprisePageLoad(WorkStatus);
			return reusableMethods.getText(WorkStatus);
		 }
}

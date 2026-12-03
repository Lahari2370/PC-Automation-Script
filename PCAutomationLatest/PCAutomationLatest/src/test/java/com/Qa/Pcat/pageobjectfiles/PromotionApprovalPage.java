package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionApprovalPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionApprovalPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By GoLabel = By.xpath("//button[text()='Go']");
	public final By GoButton = By.xpath("//button[text()='Go']");
	public final By ApprovalStage = By.xpath("//span[text()='Approval']");
	public final By CancelButtonApprovalStageLabel = By.xpath("//button[text()='Cancel']");
	public final By ApprovalStageLabel = By.xpath("//span[text()='Approval']");
	public final By NextButton=By.xpath("//button[text()='Next']");
	
	
	//Action Methods
	 public final By SubmitForApprovalButton=By.xpath("//button[text()='Submit for approval']");
	 
	 
	 
	 public void clickOnSubmitForApproval() throws IOException {

			reusableMethods.ScrollParticularElement(SubmitForApprovalButton);
			reusableMethods.clickOnButton(SubmitForApprovalButton);
		}
	
}

package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;   
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductApprovalPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductApprovalPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By GoButton = By.xpath("//button[text()='Go']");
	public final By GoLabel = By.xpath("//button[text()='Go']");
	public final By CancelButtonApprovalStageLabel = By.xpath("//button[text()='Cancel']");
	public final By ApprovalStageLabel = By.xpath("//span[text()='Approval']");
	public final By SubmitForApproval = By.xpath("//button[text()='Submit for approval']");
	
	//Action Methods
	public String validateApprovalStage() {
		return reusableMethods.getText(ApprovalStageLabel);
		/*
		 * cm_Utls.waitForTheElementToBeVisible(driver,
		 * ProductRelatedPage.ApprovalStage); boolean screen =
		 * ProductRelatedPage.ApprovalStage.isDisplayed(); if (screen) {
		 * Assert.assertEquals(ProductRelatedPage.ApprovalStage.getText(),
		 * ApprovalStage); } else {
		 * System.out.println("Validation screen validation has failed");
		 * Assert.assertTrue(false); }
		 */
	}
	
	public String fetchApprovalScreenLabel() {
		/*
		 * Assert.assertTrue(ProductRelatedPage.ApprovalStageLabel.isDisplayed(), ap);
		 * Assert.assertEquals(ProductRelatedPage.ApprovalStageLabel.getText(), ap);
		 */
		return reusableMethods.getText(ApprovalStageLabel);
	}
	
	public void clickonGoButton(String go) {
		reusableMethods.clickOnButton(GoButton);
	}
	
	public String fetchGoButtonLabel()
	{
		return reusableMethods.getText(GoLabel);
	}
	public void ClickOnSubmitForApproval() {
		reusableMethods.clickOnButton(SubmitForApproval);
	}
	
}

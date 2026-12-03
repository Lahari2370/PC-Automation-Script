package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductGetApprovalsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductGetApprovalsPage(WebDriver driver,ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By getApprovalScreen = By.xpath("//div[text()='Get Approval']");
	public final By ApproveButton = By.xpath("//button[text()='Approve']");
	public final By Comments = By.xpath("//textarea[@data-testid='Approve / Reject Comments:text-area:control']");
	//Labels locators
	public final By RejectbuttonLabel = By.xpath("//button[text()='Reject']");
	public final By SaveforlaterbuttonLabel = By.xpath("//button[text()='Save for later']");
	public final By ApproveButtonLabel = By.xpath("//button[text()='Approve']");
	public final By workstatus=By.xpath("(//span[text()='Resolved-Completed'])[1]");
	public final By CancelButtonApprovalStageLabel = By.xpath("//button[text()='Cancel']");
	public final By pleaseApproveOrRejectLable=By.xpath("//P[text()='Please approve or reject this product']");
	public final By CommentsLabel=By.xpath("//label[text()='Approve / Reject Comments']");
	public final By PleaseApproveORrejectProductLabel= By.xpath("//p[text()='Please approve or reject this product']");
	
	//Action Methods
	public String validateGetApprovalScreen(String GetApproval) {
		return reusableMethods.getText(getApprovalScreen);
	}
	public String approveLabelvalidation() {
		return reusableMethods.getText(ApproveButtonLabel);
	}

	public String cancelLabelvalidation() {
		return reusableMethods.getText(CancelButtonApprovalStageLabel);
	}

	public String rejectLabelvalidation() {
		return reusableMethods.getText(RejectbuttonLabel);
	}

	public String commentsLabelGetApprovalvalidation() {
		return reusableMethods.getText(CommentsLabel);
	}

	public String ValidatePleaseApproveORrejectProductLabel() {
		return reusableMethods.getText(PleaseApproveORrejectProductLabel);
	}
	public void EnterComments(String comment) {
		reusableMethods.enterText(Comments, comment);
	}

}

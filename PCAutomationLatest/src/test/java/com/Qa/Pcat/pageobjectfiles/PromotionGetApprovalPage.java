package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionGetApprovalPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionGetApprovalPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By getApprovalScreen = By.xpath("//div[text()='Get Approval']");
	public final By comments = By.xpath("//textarea[@data-testid='Approve / Reject Comments:text-area:control']");
	public final By PleaseApproveORrejectLabel = By.xpath("//p[text()='Please approve or reject this promotion']");
	public final By ApproveButton = By.xpath("//button[text()='Approve']");
	//Labels locators
	public final By RejectbuttonLabel = By.xpath("//button[text()='Reject']");
	public final By SaveforlaterbuttonLabel = By.xpath("//button[text()='Save for later']");
	public final By ApproveButtonLabel = By.xpath("//button[text()='Approve']");
	public final By workstatus=By.xpath("(//span[text()='Resolved-Completed'])[1]");
	public final By NextButton=By.xpath("//button[text()='Next']");
	
	
	//Action Methods
	public String ValidatePleaseApproveORreject() {
		return reusableMethods.getText(PleaseApproveORrejectLabel);
	}	
	public String ValidateRrejectButton() {
		return reusableMethods.getText(RejectbuttonLabel);
	}	
	public String ValidateSaveforlaterbuttonButton() {
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}	
	public String ValidateWorkStatus() {
		return reusableMethods.getText(workstatus);
	}
	public void EnterComments(String Comments) {
		 reusableMethods.enterText(comments, Comments);
	}
	public void clickOnApproveButton() throws InterruptedException {
		reusableMethods.clickOnButton(ApproveButton);
		Thread.sleep(3000);
	}
	
}

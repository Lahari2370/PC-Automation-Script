package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentGetApprovalPage {
	 WebDriver driver;
	 ReusableMethods reusableMethods;
	 TestContextSetup testcontext;
	public SegmentGetApprovalPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	 public final By Approve=By.xpath("//button[text()='Approve']");
	 public final By Reject=By.xpath("//button[text()='Reject']");
	 public final By getApprovalScreen=By.xpath("//div[text()='Get Approval']");
	 public final By WorkStatus=By.xpath("//span[@data-testid=':status:'] //span[@aria-hidden='true']");
	 public final By GetApprovalScreen=By.xpath("//div[text()='Get Approval']");
	 public final By ApproveorRejectSegmentLabel=By.xpath("//p[text()='Please approve or reject this Segment']");
	 public final By RejectButtonLabel=By.xpath("//button[text()='Reject']");
	 public final By CancelButtonApprovalStageLabel = By.xpath("//button[text()='Cancel']");
	 public final By Comment = By.xpath("//textarea[@data-testid='Approve / Reject Comments:text-area:control']");

	 //Action Methods
	 public String getApprovalScreen() {
		 return reusableMethods.getText(GetApprovalScreen);
		}
	 public void approve() throws InterruptedException {
			//utils.ScrollToView(CreateSegment_Locators.Approve);
			reusableMethods.ScrollParticularElement(Approve);
			//CreateSegment_Locators.Approve.click();
			reusableMethods.clickOnButton(Approve);
//			ElementActions.highlightElement(driver, CreateSegment_Locators.Approve);
//			Thread.sleep(3000);
		}

		public String workstatus() throws InterruptedException {
			Thread.sleep(1000);
//			utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.WorkStatus);
//			Assert.assertEquals(CreateSegment_Locators.WorkStatus.getText(), status);
			reusableMethods.WaitForEnterprisePageLoad(WorkStatus);
			return reusableMethods.getText(WorkStatus);
		}
		public void rejectButton() {
//			CreateSegment_Locators.RejectButton.click();
			reusableMethods.clickOnButton(Reject);
		}
		public String approveOrRejectSegmentLabelValidation() {
//			Assert.assertTrue(CreateSegment_Locators.ApproveorRejectDetailsLabel.isDisplayed());
//			Assert.assertEquals(CreateSegment_Locators.ApproveorRejectDetailsLabel.getText(), approveOrReject);
		return reusableMethods.getText(ApproveorRejectSegmentLabel);
		}

		public String approveButtonLabelValidation() {
//			Assert.assertTrue(CreateSegment_Locators.Approve.isDisplayed());
//			Assert.assertEquals(CreateSegment_Locators.Approve.getText(), approveButton);
			return reusableMethods.getText(Approve);
		}

		public String rejectButtonLabelValidation() {
//			Assert.assertTrue(CreateSegment_Locators.RejectButton.isDisplayed());
//			Assert.assertEquals(CreateSegment_Locators.RejectButton.getText(), rejectButton);
			return reusableMethods.getText(RejectButtonLabel);
		}

		public String validateCancelButton() {
//			Assert.assertTrue(CreateSegment_Locators.CancelButton.isDisplayed());
//			Assert.assertEquals(CreateSegment_Locators.CancelButton.getText(), cancelButton);
			return reusableMethods.getText(CancelButtonApprovalStageLabel);
		}
		public void enterTheComment(String comment) {
			reusableMethods.enterText(Comment, comment);
		}
}

package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionGetApprovalScreenSD {
	TestContextSetup TestContext;
	public PromotionGetApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user should see {string} Please approve or reject this promotion")
	public void the_user_should_see_please_approve_or_reject_this_promotion(String ExApproveORrejectLabel) throws InterruptedException {
	   String ActualApproveORrejectLabel= TestContext.getPageObjectManager().getPromotionGetApprovalPage().ValidatePleaseApproveORreject();
	   if(ActualApproveORrejectLabel.equals(ExApproveORrejectLabel)) {
		   System.out.println(
			        "PASS: Expected = " + ExApproveORrejectLabel + ", Actual = " + ActualApproveORrejectLabel);
	   }
	   else {
			System.out.println(
			        "FAIL: Expected = " + ExApproveORrejectLabel + ", Actual = " + ActualApproveORrejectLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExApproveORrejectLabel + ", Actual: " + ActualApproveORrejectLabel);
		}
	}
	@And("^the user should enter the (.+) comments in Get Approval Screen$")
	public void the_user_should_enter_the_test_auto_comments_in_get_approval_screen(String Comments) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionGetApprovalPage().EnterComments(Comments);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Comments"+e.getMessage());
			throw e;
		}
	}
	@And("the user should see {string} Reject button")
	public void the_user_should_see_reject_button(String ExRejectLabel) throws InterruptedException {
	   String ActualRejectLabel =TestContext.getPageObjectManager().getPromotionGetApprovalPage().ValidateRrejectButton();
	   if(ActualRejectLabel.equals(ExRejectLabel)) {
		   System.out.println(
			        "PASS: Expected = " + ExRejectLabel + ", Actual = " + ActualRejectLabel);
	   }
	   else {
			System.out.println(
			        "FAIL: Expected = " + ExRejectLabel + ", Actual = " + ActualRejectLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRejectLabel + ", Actual: " + ActualRejectLabel);
		}
	}
	@And("the user should see {string} Save for later button")
	public void the_user_should_see_save_for_later_button(String ExSaveForLaterLabel) throws InterruptedException {
	    String ActualSaveForLaterLabel =TestContext.getPageObjectManager().getPromotionGetApprovalPage().ValidateSaveforlaterbuttonButton();
	    if(ActualSaveForLaterLabel.equals(ExSaveForLaterLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExSaveForLaterLabel + ", Actual = " + ActualSaveForLaterLabel);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExSaveForLaterLabel + ", Actual = " + ActualSaveForLaterLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSaveForLaterLabel + ", Actual: " + ActualSaveForLaterLabel);
		}
	}
	@And("the user check work status as {string}")
	public void the_user_check_work_status_as(String ExWorkStatus) throws InterruptedException {
	    String ActualWorkStatus=TestContext.getPageObjectManager().getPromotionGetApprovalPage().ValidateWorkStatus();
	    if(ActualWorkStatus.equals(ExWorkStatus)) {
	    	System.out.println(
			        "PASS: Expected = " + ExWorkStatus + ", Actual = " + ActualWorkStatus);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExWorkStatus + ", Actual = " + ActualWorkStatus);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExWorkStatus + ", Actual: " + ActualWorkStatus);
		}
	}
}

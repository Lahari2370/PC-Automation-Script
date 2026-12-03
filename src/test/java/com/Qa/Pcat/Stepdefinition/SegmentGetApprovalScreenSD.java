package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;


public class SegmentGetApprovalScreenSD {
	TestContextSetup TestContext;
	public SegmentGetApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to {string} Page in Approval Page")
	public void the_user_should_navigate_to_page_in_approval_page(String ExGetApprovalPage) throws InterruptedException {
		String ActualGetApprovalPage =TestContext.getPageObjectManager().getSegmentGetApprovalPage().getApprovalScreen();
		if(ActualGetApprovalPage.equals(ExGetApprovalPage)) {
			System.out.println(
			        "PASS: Expected = " + ExGetApprovalPage + ", Actual = " + ActualGetApprovalPage);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExGetApprovalPage + ", Actual = " + ActualGetApprovalPage);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExGetApprovalPage + ", Actual: " + ActualGetApprovalPage);
		}
	}

	@And("the user should see {string} Please approve or reject this Segment in Get Approval Page")
	public void the_user_should_see_please_approve_or_reject_this_segment_in_get_approval_page(String ExPleaseApproveORRejectSegment) throws InterruptedException {
		String ActualPleaseApproveORRejectSegment=TestContext.getPageObjectManager().getSegmentGetApprovalPage().approveOrRejectSegmentLabelValidation();
		if(ActualPleaseApproveORRejectSegment.equals(ExPleaseApproveORRejectSegment)) {
			System.out.println(
			        "PASS: Expected = " + ExPleaseApproveORRejectSegment + ", Actual = " + ActualPleaseApproveORRejectSegment);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPleaseApproveORRejectSegment + ", Actual = " + ActualPleaseApproveORRejectSegment);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPleaseApproveORRejectSegment + ", Actual: " + ActualPleaseApproveORRejectSegment);
		}
	}
	
	@And("^the user enter the Comments (.+) in Get Approval Page$")
	public void the_user_enter_the_comments_test_auto_in_get_approval_page(String Comments) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentGetApprovalPage().enterTheComment(Comments);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error While enter the Comments"+e.getMessage());
			throw e;
		}
	}

	
	@And("the user should see Reject {string} button in Get Approval Page")
	public void the_user_should_see_reject_button_in_get_approval_page(String ExRejectButtonLabel) throws InterruptedException {
		String ActualRejectButtonLabel =TestContext.getPageObjectManager().getSegmentGetApprovalPage().rejectButtonLabelValidation();
		if(ActualRejectButtonLabel.equals(ExRejectButtonLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExRejectButtonLabel + ", Actual = " + ActualRejectButtonLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRejectButtonLabel + ", Actual = " + ActualRejectButtonLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRejectButtonLabel + ", Actual: " + ActualRejectButtonLabel);
		}
	}

	
	@And("the user click on Approve button in Get Approval Page")
	public void the_user_click_on_approve_button_in_get_approval_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentGetApprovalPage().approve();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Approve Button"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should see Work status updated as {string} in Get Approval Page")
	public void the_user_should_see_work_status_updated_as_in_get_approval_page(String ExWorkStatus) throws InterruptedException {
		String ActualWorkStatus=TestContext.getPageObjectManager().getSegmentGetApprovalPage().workstatus();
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

package com.Qa.Pcat.Stepdefinition;



import com.Qa.Pcat.TestBase.TestBase;
import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;


public class SegmentReviewAndSubmitScreenSD {
	TestContextSetup TestContext;
	public SegmentReviewAndSubmitScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user click on Submit for Approval button in ReviewAndSubmit Page")
	public void the_user_click_on_submit_for_approval_button_in_review_and_submit_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentReviewAndSubmitPage().submitForApprove();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while  clicking on Submit for Approval button"+e.getMessage());
			throw e;
		}
	}

	
	@And("the user should navigate to {string}  in ReviewAndSubmit Page")
	public void the_user_should_navigate_to_in_review_and_submit_page(String ExReviewAndSubmitScreen) throws InterruptedException {
		String ActualReviewAndSubmitScreen = TestContext.getPageObjectManager().getSegmentReviewAndSubmitPage().ValidateReviewAndSubmitScreen();
		if(ActualReviewAndSubmitScreen.equals(ExReviewAndSubmitScreen)) {
			System.out.println(
			        "PASS: Expected = " + ExReviewAndSubmitScreen + ", Actual = " + ActualReviewAndSubmitScreen);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExReviewAndSubmitScreen + ", Actual = " + ActualReviewAndSubmitScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExReviewAndSubmitScreen + ", Actual: " + ActualReviewAndSubmitScreen);
		}
	}
	
	@And("the user should see the work status as {string} in ReviewAndSubmit Page")
	public void the_user_should_see_the_work_status_as_in_review_and_submit_page(String ExWorkStatus) throws InterruptedException {
		String ActualWorkStatus = TestContext.getPageObjectManager().getSegmentReviewAndSubmitPage().WorkStatusValidation();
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

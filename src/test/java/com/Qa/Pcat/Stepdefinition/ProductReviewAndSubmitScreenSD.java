package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductReviewAndSubmitScreenSD {
	TestContextSetup TestContext;
	public ProductReviewAndSubmitScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to {string} Review & Submit screen")
	public void the_user_should_navigate_to_review_submit_screen(String ExReviewSubmit) throws InterruptedException {
		String ActualReviewSubmit= TestContext.getPageObjectManager().getProductReviewAndSubmitPage().validateReviewAndSubmitScreen();
	    if(ActualReviewSubmit.equals(ExReviewSubmit)) {
	    	System.out.println(
			        "PASS: Expected = " + ExReviewSubmit + ", Actual = " + ActualReviewSubmit);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExReviewSubmit + ", Actual = " + ActualReviewSubmit);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExReviewSubmit + ", Actual: " + ActualReviewSubmit);
		}
	}
	
	@And("the user click on Go To Review button")
	public void the_user_click_on_go_to_review_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductReviewAndSubmitPage().ClickOnGoToReview();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Go To Review"+e.getMessage());
			throw e;
		}
	}

}

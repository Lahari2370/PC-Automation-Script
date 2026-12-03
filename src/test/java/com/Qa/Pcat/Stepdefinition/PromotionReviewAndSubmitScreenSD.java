package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionReviewAndSubmitScreenSD {
	TestContextSetup TestContext;
	public PromotionReviewAndSubmitScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("the user click on go to review button in define promotion page")
	public void the_user_click_on_go_to_review_button_in_define_promotion_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionsReviewAndSubmitPage().clickOnGoToReview();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Go To Review"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should navigate to {string} Review and Submit screen")
	public void the_user_should_navigate_to_review_and_submit_screen(String ExReviewAndSubmitLabel) throws InterruptedException {
		String ActualReviewAndSubmitLabel=TestContext.getPageObjectManager().getPromotionsReviewAndSubmitPage().validateReveiwPage();
		if(ActualReviewAndSubmitLabel.equals(ExReviewAndSubmitLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExReviewAndSubmitLabel + ", Actual = " + ActualReviewAndSubmitLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExReviewAndSubmitLabel + ", Actual = " + ActualReviewAndSubmitLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExReviewAndSubmitLabel + ", Actual: " + ActualReviewAndSubmitLabel);
		}
	}
}

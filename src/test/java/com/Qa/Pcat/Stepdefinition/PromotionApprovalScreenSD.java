package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionApprovalScreenSD {
	
	TestContextSetup TestContext;
	public PromotionApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user click on Submit for Approval button in Promotion details screen")
	public void the_user_click_on_submit_for_approval_button_in_promotion_details_screen() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionApprovalPage().clickOnSubmitForApproval();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking on Submit For Approval"+e.getMessage());
			throw e;
		}
	}
}

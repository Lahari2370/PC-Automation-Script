package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductApprovalScreenSD {
	TestContextSetup TestContext;
	public ProductApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to {string} Approval screen")
	public void the_user_should_navigate_to_approval_screen(String ExApprovalScreen) throws InterruptedException {
	   String ActualApprovalScreen= TestContext.getPageObjectManager().getProductApprovalPage().fetchApprovalScreenLabel();
	   if(ActualApprovalScreen.equals(ExApprovalScreen)) {
		   System.out.println(
			        "PASS: Expected = " + ExApprovalScreen + ", Actual = " + ActualApprovalScreen);
	   }
	   else {
			System.out.println(
			        "FAIL: Expected = " + ExApprovalScreen + ", Actual = " + ActualApprovalScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExApprovalScreen + ", Actual: " + ActualApprovalScreen);
		}
	}
	@And("the user click on Submit for approval button")
	public void the_user_click_on_submit_for_approval_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductApprovalPage().ClickOnSubmitForApproval();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit For Approval"+e.getMessage());
			throw e;
		}
	}
	
}

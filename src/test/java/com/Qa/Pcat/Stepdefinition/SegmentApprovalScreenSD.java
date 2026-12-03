package com.Qa.Pcat.Stepdefinition;


import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class SegmentApprovalScreenSD {
	TestContextSetup TestContext;
	public SegmentApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("the user should see the work status as {string} in Approval Page")
	public void the_user_should_see_the_work_status_as_in_approval_page(String ExWorkStatus) throws InterruptedException {
		String ActualWorkStatus =TestContext.getPageObjectManager().getSegmentApprovalPage().WorkStatusValidation();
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
	
	@And("the user click on Go button")
	public void the_user_click_on_go_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentApprovalPage().goButton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on submit button"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on Go button in Approval Page")
	public void the_user_click_on_go_button_in_approval_page( ) throws Exception {
		
		try {
			TestContext.getPageObjectManager().getSegmentApprovalPage().goButton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while performing logout"+e.getMessage());
			throw e;
		}
		
	}
	@And("the user should navigate to {string} Screen in Approval Page")
	public void the_user_should_navigate_to_screen_in_approval_page(String ExApprovalScreen) throws InterruptedException {
		String ActualApprovalScreen =TestContext.getPageObjectManager().getSegmentApprovalPage().approvalScreenValidation();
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
}

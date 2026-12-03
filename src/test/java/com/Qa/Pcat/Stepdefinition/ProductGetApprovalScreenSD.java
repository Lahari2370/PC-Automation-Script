package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductGetApprovalScreenSD {
	TestContextSetup TestContext;
	public ProductGetApprovalScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("the user should navigate to {string} Get Approval screen")
	public void the_user_should_navigate_to_get_approval_screen(String ExProductLandingPageTitle) throws InterruptedException {
		String ActualProductLandingPageTitle=TestContext.getPageObjectManager().getProductLandingPage().validateGetApprovalLabel();
		if(ActualProductLandingPageTitle.equals(ExProductLandingPageTitle)) {
			System.out.println(
			        "PASS: Expected = " + ExProductLandingPageTitle + ", Actual = " + ActualProductLandingPageTitle);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductLandingPageTitle + ", Actual = " + ActualProductLandingPageTitle);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductLandingPageTitle + ", Actual: " + ActualProductLandingPageTitle);
		}
	}
	
	@And("^the user enter the (.+) comments in box$")
	public void the_user_enter_the_testing_comments_in_box(String comments) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductGetApprovalPage().EnterComments(comments);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering comments"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on Approve button")
	public void the_user_click_on_approve_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductLandingPage().ClickOnApproveButton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Approve Button"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should able to view {string} Please approve or reject this product in Get Approval Screen")
	public void the_user_should_able_to_view_please_approve_or_reject_this_product_in_get_approval_screen(String ExPleaseApproveORrejectProduct) throws InterruptedException {
	   String ActualPleaseApproveORrejectProduct= TestContext.getPageObjectManager().getProductGetApprovalPage().ValidatePleaseApproveORrejectProductLabel();
	   if(ActualPleaseApproveORrejectProduct.equals(ExPleaseApproveORrejectProduct)) {
		   System.out.println(
			        "PASS: Expected = " + ExPleaseApproveORrejectProduct + ", Actual = " + ActualPleaseApproveORrejectProduct);
	   }
	   else {
			System.out.println(
			        "FAIL: Expected = " + ExPleaseApproveORrejectProduct + ", Actual = " + ActualPleaseApproveORrejectProduct);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPleaseApproveORrejectProduct + ", Actual: " + ActualPleaseApproveORrejectProduct);
		}
	}
}

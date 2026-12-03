package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class DeleteSegment {
	
	TestContextSetup TestContext;

	public DeleteSegment(TestContextSetup TestContext) {
		this.TestContext = TestContext;
	}
	
	@And("the user click on SegmentFolder")
	public void the_user_click_on_segment_folder() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().ClickonSegmentsFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking Segment Folder"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on Ellipsis")
	public void the_user_click_on_ellipsis() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().ClickonEllipce();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking Ellipsis"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click Delete button")
	public void the_user_click_delete_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().ClickOnDeleteButtton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Delete button"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user search with SegmentName (.+) in search bar in segment landing page$")
	public void the_user_search_with_segment_name_segment_auto_in_search_bar_in_segment_landing_page(String SegmentName) throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().clickOnSearchIcon();
			TestContext.getPageObjectManager().getDeleteSegment().SearchWithSegmentNameInSearchBar(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Segment Namet"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should see {string} Delete Segment")
	public void the_user_should_see_delete_segment(String ExDeleteSegmentLabel) throws InterruptedException {
	    String ActualDeleteSegmentLabel= TestContext.getPageObjectManager().getDeleteSegment().validateDeleteSegmentLabel();
	    if(ActualDeleteSegmentLabel.equals(ExDeleteSegmentLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExDeleteSegmentLabel + ", Actual = " + ActualDeleteSegmentLabel);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExDeleteSegmentLabel + ", Actual = " + ActualDeleteSegmentLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDeleteSegmentLabel + ", Actual: " + ActualDeleteSegmentLabel);
		}
	}
	
	@And("the user should see {string} befor delete segment")
	public void the_user_should_see_befor_delete_segment(String ExConfirmMge) throws InterruptedException {
	    String ActualConfirmMge=TestContext.getPageObjectManager().getDeleteSegment().validateSegmentConfirmonDelete();
	    if(ActualConfirmMge.equals(ExConfirmMge)) {
	    	System.out.println(
			        "PASS: Expected = " + ExConfirmMge + ", Actual = " + ActualConfirmMge);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExConfirmMge + ", Actual = " + ActualConfirmMge);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExConfirmMge + ", Actual: " + ActualConfirmMge);
		}
	}
	
	@And("the user click on Submit button to delete segment")
	public void the_user_click_on_submit_button_to_delete_segment() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().ClickonSubmitButtonforDelete();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit for Deleting Segment"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user click on (.+) SegmentName in table$")
	public void the_user_click_on_segment_auto_segment_name_in_table(String SegmentName) {
		try {
			TestContext.getPageObjectManager().getDeleteSegment().clickOnRequiredSegmentNameInSegmentLandingPage(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Segment Name"+e.getMessage());
		}
	}
}

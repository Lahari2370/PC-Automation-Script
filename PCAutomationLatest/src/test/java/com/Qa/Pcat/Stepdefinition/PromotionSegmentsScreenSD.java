package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionSegmentsScreenSD {
	TestContextSetup TestContext;
	public PromotionSegmentsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("^I select (.+) segment value from applies to the segments dropdown$")
	public void i_select_qa_test_segment_oct16_segment_value_from_applies_to_the_segments_dropdown(String SegmentName)
			throws InterruptedException {
		TestContext.getPageObjectManager().getPromotionSegmentsPage().selectSegmemntFromDropdown(SegmentName);
	}
	@And("I should navigate to {string} Segments screen")
	public void i_should_navigate_to_segments_screen(String Segment) {
		
	}
	@And("the user should navigate to {string} Segments screen")
	public void the_user_should_navigate_to_segments_screen(String ExSegment) throws InterruptedException {
		String ActualSegment=TestContext.getPageObjectManager().getPromotionSegmentsPage().validateSegmentsScreen();
		if(ActualSegment.equals(ExSegment)) {
			System.out.println(
			        "PASS: Expected = " + ExSegment + ", Actual = " + ActualSegment);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegment + ", Actual = " + ActualSegment);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegment + ", Actual: " + ActualSegment);
		}
	}

	@And("^the user select (.+) segment value from applies to the segments dropdown$")
	public void the_user_select_segment_auto_segment_value_from_applies_to_the_segments_dropdown(String SegmentName) {
		try {
			TestContext.getPageObjectManager().getPromotionSegmentsPage().selectSegmemntFromDropdown(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting the Segment"+e.getMessage());
		}
	}
}

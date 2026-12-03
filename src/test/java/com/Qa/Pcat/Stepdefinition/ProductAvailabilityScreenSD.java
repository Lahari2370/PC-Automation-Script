package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductAvailabilityScreenSD {
	TestContextSetup TestContext;
	public ProductAvailabilityScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user click on next button")
	public void the_user_click_on_next_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductsAvailabilityPage().clickOnNext();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next"+e.getMessage());
			throw e;
		}
	}

	@And("the user should navigate to {string} Availability screen")
	public void the_user_should_navigate_to_availability_screen(String ExAvailabilityPage) throws InterruptedException {
		String ActualAvailabilityPage= TestContext.getPageObjectManager().getProductsAvailabilityPage().availabilityScreenValidation();
		if(ActualAvailabilityPage.equals(ExAvailabilityPage)) {
			System.out.println(
			        "PASS: Expected = " + ExAvailabilityPage + ", Actual = " + ActualAvailabilityPage);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAvailabilityPage + ", Actual = " + ActualAvailabilityPage);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAvailabilityPage + ", Actual: " + ActualAvailabilityPage);
		}
	}

	@And("^the user select segment (.+) from segments dropdown in Availability screen$")
	public void the_user_select_segment_segment_auto_from_segments_dropdown_in_availability_screen(String Segment) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductsAvailabilityPage().selectSegmentForProduct(Segment);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Segment"+e.getMessage());
			throw e;
		}
	}
	
	
	//Error validation 
	@And("the user should encounter an warning message {string} for Selecting Segment")
	public void the_user_should_encounter_an_warning_message_for_selecting_segment(String ExDeselectError) throws InterruptedException {
	    String ActualDeselectError=TestContext.getPageObjectManager().getProductsAvailabilityPage().ValidateSegmentDropdownError().replaceAll("\\s+", " ").trim();
	    if(ActualDeselectError.equals(ExDeselectError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExDeselectError + ", Actual = " + ActualDeselectError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExDeselectError + ", Actual = " + ActualDeselectError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDeselectError + ", Actual: " + ActualDeselectError);
		}
	}
}

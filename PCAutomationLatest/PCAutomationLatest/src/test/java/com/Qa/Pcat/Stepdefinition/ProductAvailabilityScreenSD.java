package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductAvailabilityScreenSD {
	TestContextSetup TestContext;
	public ProductAvailabilityScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user click on next button")
	public void the_user_click_on_next_button() {
		try {
			TestContext.getPageObjectManager().getProductsAvailabilityPage().clickOnNext();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next"+e.getMessage());
		}
	}
	@And("I should navigate to {string} Availability screen")
	public void i_should_navigate_to_availability_screen(String AvailabilityScreen) {
		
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

	@And("^I select segment (.+) from segments dropdown$")
	public void i_select_segments_from_segments_dropdown( ) throws InterruptedException {
		
	}
	@And("^the user select segment (.+) from segments dropdown in Availability screen$")
	public void the_user_select_segment_segment_auto_from_segments_dropdown_in_availability_screen(String Segment) {
		try {
			TestContext.getPageObjectManager().getProductsAvailabilityPage().selectSegmentForProduct(Segment);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Segment"+e.getMessage());
		}
	}
//	@And("I should see {string} All segments checkbox in Availability page under define Product stage")
//	public void i_should_see_all_segment_checkbox_in_availability_page_under_define_product_stage(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().allSegmentsLabelValidation(string);
//	}
//	@And("I should see {string} Segment dropdown in Availability page under define Product stage")
//	public void i_should_see_segment_dropdown_in_availability_page_under_define_product_stage(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().segmentsDropdownLabelValidation(string);
//	}
//	@And("I should see {string} All Channels Checkbox in Availability page under define Product stage")
//	public void i_should_see_all_channel_checkbox_in_availability_page_under_define_product_stage(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().allChannelsCheckboxLabelValidation(string);
//	}
//	@And("I should see {string} Close without Saving button in Availability page under define Product stagee")
//	public void i_should_see_close_without_saving_button_in_availability_page_under_define_product_stagee(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().closeWithoutSavingLabelValidation(string);
//	}
//	@And("I should see {string} Save for later button in Availability page under define Product stage")
//	public void i_should_see_save_for_later_button_in_availability_page_under_define_product_stage(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().saveForLaterLabelValidation(string);
//	}
//	@And("I should see {string} Next button in Availability page under define Product stage")
//	public void i_should_see_next_button_in_availability_page_under_define_product_stage(String string) {
//		TestContext.getPageObjectManager().getProductsAvailabilityPage().nextButtonLabel(string);
//	}
	
}

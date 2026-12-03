package com.Qa.Pcat.Stepdefinition;



import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class SegmentDetailsScreenSD{
	TestContextSetup TestContext;
	public SegmentDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("the homepage title {string} should be displayed")
	public void the_homepage_title_should_be_displayed(String ExHomePageTitle) throws InterruptedException {
		String ActualHomePageTitle=TestContext.getPageObjectManager().getHomePage().HomePageValidation();
		if(ActualHomePageTitle.equals(ExHomePageTitle)) {
			System.out.println(
			        "PASS: Expected = " + ExHomePageTitle + ", Actual = " + ActualHomePageTitle);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExHomePageTitle + ", Actual = " + ActualHomePageTitle);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExHomePageTitle + ", Actual: " + ActualHomePageTitle);
		}
	    
	}
	
	@And("the user should navigate to {string} Segment Details in Segment Details Page")
	public void the_user_should_navigate_to_segment_details_in_segment_details_page(String ExSegmentDetailsScrteen) throws InterruptedException {
		String ActualSegmentDetailsScrteen=TestContext.getPageObjectManager().getSegmentDetailsPage().segmentDetailsScreenValidation();
		if(ActualSegmentDetailsScrteen.equals(ExSegmentDetailsScrteen)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentDetailsScrteen + ", Actual = " + ActualSegmentDetailsScrteen);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentDetailsScrteen + ", Actual = " + ActualSegmentDetailsScrteen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentDetailsScrteen + ", Actual: " + ActualSegmentDetailsScrteen);
		}
	}

	@And("the user should see {string} All Companies checkbox in Segment Details Page")
	public void i_should_see_all_companies_checkbox_in_segment_details_page_under_define_segment_stage(
			String ExAllCompines) throws InterruptedException {
		String ActualAllCompines = TestContext.getPageObjectManager().getSegmentDetailsPage().allCompaniesCheckboxLabelValidation();
		if(ActualAllCompines.equals(ExAllCompines))
		{
			System.out.println(
			        "PASS: Expected = " + ExAllCompines + ", Actual = " + ActualAllCompines);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllCompines + ", Actual = " + ActualAllCompines);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllCompines + ", Actual: " + ActualAllCompines);
		}
	}

	@And("the User select the All Service Type Classes checkbox in Segment Details Page")
	public void the_user_select_the_all_service_type_classes_checkbox_in_segment_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().allServiceTypeClassesValidation();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking All Service Type Classes checkbox"+e.getMessage());
			throw e;
		}
	}
	
	@And("the User should see {string} All Service Type Classes checkbox in Segment Details Page")
	public void the_user_should_see_all_service_type_classes_checkbox_in_segment_details_page(String ExAllServiceTypeClassChecboxlabel) throws InterruptedException {
		String ActualAllServiceTypeClassChecboxlabel =TestContext.getPageObjectManager().getSegmentDetailsPage().AllserviceTypeClassLabelValidation();
		if(ActualAllServiceTypeClassChecboxlabel.equals(ExAllServiceTypeClassChecboxlabel)) {
			System.out.println(
			        "PASS: Expected = " + ExAllServiceTypeClassChecboxlabel + ", Actual = " + ActualAllServiceTypeClassChecboxlabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllServiceTypeClassChecboxlabel + ", Actual = " + ActualAllServiceTypeClassChecboxlabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllServiceTypeClassChecboxlabel + ", Actual: " + ActualAllServiceTypeClassChecboxlabel);
		}
	}
	
	@And("the User should see {string} Service Type Class dropdown in Segment Details Page")
	public void the_user_should_see_service_type_class_dropdown_in_segment_details_page(String ExServiceTypeClassDdLavel) throws InterruptedException {
		String ActualServiceTypeClassDdLavel =TestContext.getPageObjectManager().getSegmentDetailsPage().AllserviceTypeClassLabelValidation();
		if(ActualServiceTypeClassDdLavel.equals(ExServiceTypeClassDdLavel)) {
			System.out.println(
			        "PASS: Expected = " + ExServiceTypeClassDdLavel + ", Actual = " + ActualServiceTypeClassDdLavel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExServiceTypeClassDdLavel + ", Actual = " + ActualServiceTypeClassDdLavel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExServiceTypeClassDdLavel + ", Actual: " + ActualServiceTypeClassDdLavel);
		}
	}
	
	@And("the User select the All companies checkbox in Segment Details Page")
	public void the_user_select_the_all_companies_checkbox_in_segment_details_page() throws Exception {
		try {
			 TestContext.getPageObjectManager().getSegmentDetailsPage().allCompaniesCheckboxValidation();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking All Companies"+e.getMessage());
			throw e;
		}
		
	}
	
	@And("the User should see {string} Name field in Segment Details Page")
	public void the_user_should_see_name_field_in_segment_details_page(String ExNameField) throws InterruptedException {
		String ActualNameField = TestContext.getPageObjectManager().getSegmentDetailsPage().nameLabelValidation();
		if(ActualNameField.equals(ExNameField)) {
			System.out.println(
			        "PASS: Expected = " + ExNameField + ", Actual = " + ActualNameField);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExNameField + ", Actual = " + ActualNameField);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExNameField + ", Actual: " + ActualNameField);
		}
	}

	@And("the User should see {string} Description field in Segment Details Page")
	public void the_user_should_see_description_field_in_segment_details_page(String ExDescription) throws InterruptedException {
		String ActualDescription = TestContext.getPageObjectManager().getSegmentDetailsPage().DescriptionLabelValidation();
		if(ActualDescription.equals(ExDescription)) {
			System.out.println(
			        "PASS: Expected = " + ExDescription + ", Actual = " + ActualDescription);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDescription + ", Actual = " + ActualDescription);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDescription + ", Actual: " + ActualDescription);
		}
	}

	@And("the User should see {string} Start Date field in Segment Details Page")
	public void the_user_should_see_start_date_field_in_segment_details_page(String ExStartDate) throws InterruptedException {
		String ActualStartDate = TestContext.getPageObjectManager().getSegmentDetailsPage().startDateLabelValidation();
		if(ActualStartDate.equals(ExStartDate)) {
			System.out.println(
			        "PASS: Expected = " + ExStartDate + ", Actual = " + ActualStartDate);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExStartDate + ", Actual = " + ActualStartDate);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExStartDate + ", Actual: " + ActualStartDate);
		}
	}

	@And("the User should see {string} End Date field in Segment Details Page")
	public void the_user_should_see_end_date_field_in_segment_details_page(String ExEndDate) throws InterruptedException {
		String ActualEndDate = TestContext.getPageObjectManager().getSegmentDetailsPage().endDateLabelFieldValidation();
		if(ActualEndDate.equals(ExEndDate)) {
			System.out.println(
			        "PASS: Expected = " + ExEndDate + ", Actual = " + ActualEndDate);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExEndDate + ", Actual = " + ActualEndDate);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExEndDate + ", Actual: " + ActualEndDate);
		}
	}

	@And("the User should see {string} Release dropdown in Segment Details Page")
	public void the_user_should_see_release_dropdown_in_segment_details_page(String ExRelease) throws InterruptedException {
		String ActualRelease = TestContext.getPageObjectManager().getSegmentDetailsPage().releaseDropdownFieldLabelValidation();
		if(ActualRelease.equals(ExRelease)) {
			System.out.println(
			        "PASS: Expected = " + ExRelease + ", Actual = " + ActualRelease);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRelease + ", Actual = " + ActualRelease);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelease + ", Actual: " + ActualRelease);
		}
	}
	
	@And("^the User enter segment name (.+) in name field in Segment Details Page$")
	public void the_user_enter_segment_name_segment_auto_in_name_field_in_segment_details_page(String SegmentName) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().segmentName(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error Entering the Segment Name"+e.getMessage());
			throw e;
		}
		
	}

	@And("^the User enter segment description (.+)in description field in Segment Details Page$")
	public void the_user_enter_segment_description_test_segment_auto_description_in_description_field_in_segment_details_page(String Description) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().AddsegmentDescription(Description);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Entering Description"+e.getMessage());
			throw e;
		}
	}

	/*
	 * @And("^I select release value (.+) from release dropdown$") public void
	 * i_select_release_value_from_release_dropdown(String release) {
	 * TestContext.getPageObjectManager().getSegmentDetailsPage().release(release); }
	 */

	@And("the User click on next button in Segment Details Page")
	public void the_user_click_on_next_button_in_segment_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().Next();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next"+e.getMessage());
			throw e;
		}
	}
	
	//Error Valiations
	
	
	@And("the user should be able to encounter the warning message as {string} for SegmentDescription.")
	public void the_user_should_be_able_to_encounter_the_warning_message_as_for_segment_description(String ExSegmentDescriptionError) throws InterruptedException {
		String ActualSegmentDescriptionError = TestContext.getPageObjectManager().getSegmentDetailsPage().validationSegmentDescriptionError().replaceAll("\\s+", " ").trim();
		if(ActualSegmentDescriptionError.equals(ExSegmentDescriptionError)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentDescriptionError + ", Actual = " + ActualSegmentDescriptionError);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentDescriptionError + ", Actual = " + ActualSegmentDescriptionError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentDescriptionError + ", Actual: " + ActualSegmentDescriptionError);
		}
	}
	
	@And("the user clear the value entered in Segment name filed")
	public void the_user_clear_the_value_entered_in_segment_name_filed() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().clearSegmentName();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clearing Segment Name"+e.getMessage());
			throw e;
		}
	}

	@And("the user should be able to encounter the warning message as {string} for SegmentName.")
	public void the_user_should_be_able_to_encounter_the_warning_message_as_for_segment_name(String ExSegmentNameError) throws InterruptedException {
	    String ActualSegmentNameError = TestContext.getPageObjectManager().getSegmentDetailsPage().validationSegmentNameError().replaceAll("\\s+", " ").trim();
	    if(ActualSegmentNameError.equals(ExSegmentNameError)) {
	    	
	    }
	}
}

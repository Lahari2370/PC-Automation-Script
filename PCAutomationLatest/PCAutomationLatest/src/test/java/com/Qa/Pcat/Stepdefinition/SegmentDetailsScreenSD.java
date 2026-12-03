package com.Qa.Pcat.Stepdefinition;



import com.Qa.Pcat.Utilities.TestContextSetup;
import com.itextpdf.io.exceptions.IOException;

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
	public void the_user_select_the_all_service_type_classes_checkbox_in_segment_details_page() throws InterruptedException {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().allServiceTypeClassesValidation();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking All Service Type Classes checkbox"+e.getMessage());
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
	
//	@And("the user should see {string} Service Type Class dropdown in Segment details")
//	public void i_should_see_service_type_class_dropdown_in_segment_details_page_under_define_segment_stage(
//			String ExServiceTypeClassDdLavel) throws InterruptedException {
//		String ActualServiceTypeClassDdLavel =TestContext.getPageObjectManager().getSegmentDetailsPage().serviceTypeClassLabelValidation();
//		if(ActualServiceTypeClassDdLavel.equals(ExServiceTypeClassDdLavel)) {
//			System.out.println(
//			        "PASS: Expected = " + ExServiceTypeClassDdLavel + ", Actual = " + ActualServiceTypeClassDdLavel);
//		}
//		else {
//			System.out.println(
//			        "FAIL: Expected = " + ExServiceTypeClassDdLavel + ", Actual = " + ActualServiceTypeClassDdLavel);
//	    TestContext.softAssert.fail(
//			        "Mismatch → Expected: " + ExServiceTypeClassDdLavel + ", Actual: " + ActualServiceTypeClassDdLavel);
//		}	
//	}

	@And("the User select the All companies checkbox in Segment Details Page")
	public void the_user_select_the_all_companies_checkbox_in_segment_details_page() throws InterruptedException {
		try {
			 TestContext.getPageObjectManager().getSegmentDetailsPage().allCompaniesCheckboxValidation();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking All Companies"+e.getMessage());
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

//	@And("I should see {string} Close without Saving button in segment details page in define segment stage")
//	public void i_should_see_close_without_saving_button_in_segment_details_page_in_define_segment_stage(
//			String CloseWithoutSaving) {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().closeWithoutSaveButtonValidation(CloseWithoutSaving);
//	}

//	@And("I should see {string} Save for later button in segment details page in define segment stage")
//	public void i_should_see_save_for_later_button_in_segment_details_page_in_define_segment_stage(
//			String SaveForLater) {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().saveForLaterButtonValidation(SaveForLater);
//	}

//	@And("I should see {string} Next button in segment details page in define segment stage")
//	public void i_should_see_next_button_in_segment_details_page_in_define_segment_stage(String NextButton) {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().nextButtonValidation(NextButton);
//	}

//	@And("the User select the All companies checkbox in Segment Details Page")
//	public void the_user_select_the_all_companies_checkbox_in_segment_details_page() {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().
//	}
	
	@And("^the User enter segment name (.+) in name field in Segment Details Page$")
	public void the_user_enter_segment_name_segment_auto_in_name_field_in_segment_details_page(String SegmentName) throws IOException, InterruptedException {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().segmentName(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error Entering the Segment Name"+e.getMessage());
		}
		
	}

	@And("^the User enter segment description (.+)in description field in Segment Details Page$")
	public void the_user_enter_segment_description_test_segment_auto_description_in_description_field_in_segment_details_page(String Description) throws InterruptedException {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().AddsegmentDescription(Description);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Entering Description"+e.getMessage());
		}
	}

//	@And("I enter start date in calander field")
//	public void i_enter_start_date_in_calander_field() {
//		StepTracker.setStep("I enter start date in calander field");
//		TestContext.getPageObjectManager().getSegmentDetailsPage().startDate();
//
//	}
//
//	@And("I enter end date in calander filed")
//	public void i_eneter_end_date_in_calander_filed() {
//		StepTracker.setStep("I enter end date in calander filed");
//		TestContext.getPageObjectManager().getSegmentDetailsPage().endDate();
//	}

	/*
	 * @And("^I select release value (.+) from release dropdown$") public void
	 * i_select_release_value_from_release_dropdown(String release) {
	 * TestContext.getPageObjectManager().getSegmentDetailsPage().release(release); }
	 */

	@And("the User click on next button in Segment Details Page")
	public void the_user_click_on_next_button_in_segment_details_page() throws IOException, InterruptedException {
		try {
			TestContext.getPageObjectManager().getSegmentDetailsPage().Next();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next"+e.getMessage());
		}
	}

//	@And("click on Next button without giving mandatory field values")
//	public void click_on_next_button_without_giving_mandatory_field_values() throws IOException {
//		StepTracker.setStep("click on Next button without giving mandatory field values");
//		TestContext.getPageObjectManager().getSegmentDetailsPage().Next();
//	}
//
//	@And("We should get warning {string} for Name field")
//	public void we_should_get_warning_for_name_field(String NameValidationMessage) {
//		StepTracker.setStep("We should get warning {string} for Name field");
//		TestContext.getPageObjectManager().getSegmentDetailsPage().nameFieldValidation(NameValidationMessage);
//	}
//
//	@And("we should get warning {string} for Description field")
//	public void we_should_get_warning_for_description_field(String DescriptionValidationMessage) {
//		StepTracker.setStep("we should get warning {string} for Description field");
//		TestContext.getPageObjectManager().getSegmentDetailsPage().descriptionFieldValidation(DescriptionValidationMessage);
//	}
//	@And("Validate companies dropdown values")
//	public void validate_companies_dropdown_values() throws InterruptedException {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().companiesdropdownvaluesValidation();
//	}
//
//	@And("Validate service type class dropdown values")
//	public void validate_service_type_class_dropdown_values() {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().serviceTypedropdownvaluesValidation();
//	}
//
//	@And("Validate release dropdown values")
//	public void validate_release_dropdown_values() {
//		TestContext.getPageObjectManager().getSegmentDetailsPage().releaseDropdownValuesValidation();
//	}
	
}

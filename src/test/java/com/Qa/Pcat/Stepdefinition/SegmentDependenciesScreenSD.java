package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;


public class SegmentDependenciesScreenSD {
	TestContextSetup TestContext;
	public SegmentDependenciesScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user should navigate to {string} Dependencies screen in Segment Details Page")
	public void the_user_should_navigate_to_dependencies_screen_in_segment_details_page(String ExDependencyScreen) throws InterruptedException {
		String ActualDependencyScreen= TestContext.getPageObjectManager().getSegmentDependenciesPage().DependenciesScreenValidation();
		if(ActualDependencyScreen.equals(ExDependencyScreen)) {
			System.out.println(
			        "PASS: Expected = " + ExDependencyScreen + ", Actual = " + ActualDependencyScreen);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDependencyScreen + ", Actual = " + ActualDependencyScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDependencyScreen + ", Actual: " + ActualDependencyScreen);
		}
	}

	@And("the user click on add master list filters in Segment Details Page")
	public void the_user_click_on_add_master_list_filters_in_segment_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().MasterListFilters();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking on Add master list filter"+e.getMessage());
			throw e;
		}
	}

	@And("^the user select condition group (.+) from master list filters in Segment Details Page$")
	public void the_user_select_condition_group_a_from_master_list_filters_in_segment_details_page(String GropCondition) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().selectConditionGroup(GropCondition);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Condition group from master list filter"+e.getMessage());
			throw e;
		}
	}

	@And("^the user select attribute (.+) from master list filters in Segment Details Page$")
	public void the_user_select_attribute_state_from_master_list_filters_in_segment_details_page(String attribute) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().selectAttributeId(attribute);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting attribute from master list filter"+e.getMessage());
			throw e;
		}
	}

	@And("^the user select comparator (.+) from master list filters in Segment Details Page$")
	public void the_user_select_comparator_from_master_list_filters_in_segment_details_page(String comparator) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().selectComparator(comparator);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting comparator from master list filter"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user select value (.+) from master list filters in Segment Details Page$")
	public void the_user_select_value_me_from_master_list_filters_in_segment_details_page(String value) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().ChooseValue(value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting state from master list filter"+e.getMessage());
			throw e;
		}
	}

	@And("^the user select operator (.+) from master list filters in Segment Details Page$")
	public void the_user_select_operator_n_a_from_master_list_filters_in_segment_details_page(String operator) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().selectoOperator(operator);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting operator from master list filter"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on submit button in Segment Details Page")
	public void the_user_click_on_submit_button_in_segment_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentDependenciesPage().clickOnSubmit();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on submit button"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on go to review button in Segment Details Page")
	public void the_user_click_on_go_to_review_button_in_segment_details_page() throws Exception {
		try {
			Thread.sleep(3000);
			TestContext.getPageObjectManager().getSegmentDependenciesPage().clickOnGoToReviewButton();
			
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on go to review button"+e.getMessage());
			throw e;
		}
	}
//	@And("I click on Submit button without selecting any mandatory dropdown values")
//	public void i_click_on_submit_button_without_selecting_any_mandatory_dropdown_values() {
//		StepTracker.setStep("I click on Submit button without selecting any mandatory dropdown values");
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().submit();
//	}
//
//	@And("I should get warning for Condition Group as {string}")
//	public void i_should_get_warning_for_Condition_Group_as(String ConditionGroupValidation) {
//		StepTracker.setStep("i_should_get_warning_for_Condition_Group_as");
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().conditionGroupValidation(ConditionGroupValidation);
//	}
//
//	@And("I should get warning for Value as {string}")
//	public void i_should_get_warning_for_value_as(String ValueValidation) {
//		StepTracker.setStep("I should get warning for Value as");
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().valueValidation(ValueValidation);
//	}
//
//	@And("I click on cancel button")
//	public void i_click_on_cancel_button() {
//		StepTracker.setStep("I click on cancel button");
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().clickOnCancelButton();
//	}
//
//	@And("I click on discard button")
//	public void i_click_on_discard_button() {
//		StepTracker.setStep("I click on discard button");
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().clickOnDiscardButton();
//	}
//	@And("user should be navigated to {string} Dependencies stage")
//	public void user_should_be_navigated_to_dependencies_stage(String Dependencies) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().dependenciesStageValidation(Dependencies);
//	}
//
//	@And("{string} Advanced Filters section should be displayed in dependencies stage")
//	public void advanced_filters_section_should_be_displayed_in_dependencies_stage(String AdvancedFilters) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().advanceFiltersValidation(AdvancedFilters);
//	}
//
//	@And("{string} Master List Filters label should be displayed in dependencies stage")
//	public void master_list_filters_label_should_be_displayed_in_dependencies_stage(String MasterListFilters) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().masterListFilterValidation(MasterListFilters);
//	}
//
//	@And("{string} Previous button should be displayed in dependencies stage")
//	public void previous_button_should_be_displayed_in_dependencies_stage(String PreviousButton) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().previousButtonValidation(PreviousButton);
//	}
//
//	@And("{string} Go to Review button should be displayed in dependencies stage")
//	public void go_to_review_button_should_be_displayed_in_dependencies_stage(String GoToReviewButton) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().goToReviewButtonValidation(GoToReviewButton);
//	}
//
//	@And("I should see {string} Condition Group dropdown in master list filters")
//	public void i_should_see_condition_group_dropdown_in_master_list_filters(String ConditionGroup) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().conditionGroupLabelValidation(ConditionGroup);
//	}
//
//	@And("I should see {string} Attribute dropdown in master list filters")
//	public void i_should_see_attribute_dropdown_in_master_list_filters(String Attribute) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().attributeLabelvalidation(Attribute);
//	}
//
//	@And("I should see {string} Comparator dropdown in master list filters")
//	public void i_should_see_comparator_dropdown_in_master_list_filters(String ComparatorDropdown) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().comparatorLabelValidation(ComparatorDropdown);
//	}
//
//	@And("I should see {string} Value field in master list filters")
//	public void i_should_see_value_field_in_master_list_filters(String ValueField) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().valueFieldLableValidation(ValueField);
//	}
//
//	@And("I should see {string} Operator dropdown in master list filters")
//	public void i_should_see_operator_dropdown_in_master_list_filters(String OperatorDropdown) {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().operatorLabelValidation(OperatorDropdown);
//	}
//	@And("I click on condition group dropdown")
//	public void i_click_on_condition_group_dropdown() {
//
//	}
//
//	@And("I Validate condition group dropdown values")
//	public void i_validate_condition_group_dropdown_values() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().conditionGroupvaluesValidation();
//	}
//
//	@And("I click on attribute dropdown")
//	public void i_click_on_attribute_dropdown() {
//
//	}
//
//	@And("I validate attribute dropdown values")
//	public void i_validate_attribute_dropdown_values() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().attributevaluesValidation();
//	}
//
//	@And("I click on comparator dropdown")
//	public void i_click_on_comparator_dropdown() {
//
//	}
//
//	@And("I validate comparator dropdown values")
//	public void i_validate_comparator_dropdown_values() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().comparatorDropdownvaluesValidation();
//	}
//
//	@And("I click on value dropdown")
//	public void i_click_on_value_dropdown() {
//
//	}
//
//	@And("I validate the value dropdown values based on the selected attributeid")
//	public void i_validate_the_value_dropdown_values_based_on_the_selected_attributeid() {
//
//	}
//
//	@And("I click on operator dropdown")
//	public void i_click_on_operator_dropdown() {
//
//	}
//
//	@And("I validate the values in operator dropdown")
//	public void i_validate_the_values_in_operator_dropdown() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().operatorDropdownvaluesValidation();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Address ID")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_address_id() throws InterruptedException {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_AddressID();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Bus Res")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_bus_res() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownForBus_Res();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as City")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_city() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_City();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Competitive Intensity Zones")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_competitive_intensity_zones() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Competitive_Intensity_Zones();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Fiber Serving Location")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_fiber_serving_location() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Fiber_Serving_Location();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Loop Type")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_loop_type() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Loop_Type();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Market")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_market() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Market();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as NBS_Address")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_nbs_address() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_NBS_Address();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as NBS_FDH")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_nbs_fdh() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_NBS_FDH();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Office")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_office() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Office();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as RateCard_Address")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_rate_card_address() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_RateCard_Address();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as RateCard_FDH")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_rate_card_fdh() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_RateCard_FDH();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Sales Channel")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_sales_channel() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Sales_Channel();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as State")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_state() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_State();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Student")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_student() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Student();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as SWC")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_swc() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_SWC();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Terminal")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_terminal() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Terminal();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Veteran")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_veteran() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Veteran();
//	}
//
//	@And("I validate value dropdown by selecting attributeId as Zip")
//	public void i_validate_value_dropdown_by_selecting_attribute_id_as_zip() {
//		TestContext.getPageObjectManager().getSegmentDependenciesPage().validateValueDropdownFor_Zip();
//	}
}

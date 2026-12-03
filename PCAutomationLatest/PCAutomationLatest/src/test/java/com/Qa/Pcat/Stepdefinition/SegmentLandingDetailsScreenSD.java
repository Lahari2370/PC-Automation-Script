package com.Qa.Pcat.Stepdefinition;

import org.openqa.selenium.By;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class SegmentLandingDetailsScreenSD {
	TestContextSetup TestContext;
	public SegmentLandingDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to Details {string} screen")
	public void the_user_should_navigate_to_details_screen(String ExSegmentDetailsPage) throws InterruptedException {
		String ActualSegmentDetailsPage=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().navigateAndValidateDetailsScreen();
		if(ActualSegmentDetailsPage.equals(ExSegmentDetailsPage)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentDetailsPage + ", Actual = " + ActualSegmentDetailsPage);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentDetailsPage + ", Actual = " + ActualSegmentDetailsPage);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentDetailsPage + ", Actual: " + ActualSegmentDetailsPage);
		}
	}

	@And("user should view Segment Details {string} section")
	public void user_should_view_segment_details_section(String SegmentDetailsSection) {
		
	}
	@And("the user should view Segment Details {string} section")
	public void the_user_should_view_segment_details_section(String ExSegmentDetailsSection) throws InterruptedException {
		String ActualSegmentDetailsSection=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().SegmentDetailsSectionLabelValidation();
		if(ActualSegmentDetailsSection.equals(ExSegmentDetailsSection)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentDetailsSection + ", Actual = " + ActualSegmentDetailsSection);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentDetailsSection + ", Actual = " + ActualSegmentDetailsSection);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentDetailsSection + ", Actual: " + ActualSegmentDetailsSection);
		}
	}

	@And("user should view Name {string} label")
	public void user_should_view_name_label(String Name) {
		
	}
	@And("the user should view Name {string} label")
	public void the_user_should_view_name_label(String ExNameLabel) throws InterruptedException {
		String ActualNameLabel=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateNameLabel_In_SegmentLandingDetailsPage();
		if(ActualNameLabel.equals(ExNameLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExNameLabel + ", Actual: " + ActualNameLabel);
		}
	}

	@And("the user should view Description {string} label")
	public void the_user_should_view_description_label(String ExDescription) throws InterruptedException {
		String ActualDescription=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateDescriptionLabel_In_SegmentLandingDetailsPage();
		if(ActualDescription.equals(ExDescription))  {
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

	@And("user should view Start Date {string} label")
	public void user_should_view_start_date_label(String StartDate) {
		
	}
	
	@And("the user should view Start Date {string} label")
	public void the_user_should_view_start_date_label(String ExStartDate) throws InterruptedException {
		String ActualStartDate= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateStartDateLabel_In_SegmentLandingDetailsPage();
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

	@And("user should view End Date {string} label")
	public void user_should_view_end_date_label(String EndDate) {
		
	}
	@And("the user should view End Date {string} label")
	public void the_user_should_view_end_date_label(String ExEndDate) throws InterruptedException {
		String ActualEndDate=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateEndDateLabel_In_SegmentLandingDetailsPage();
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
	
	@And("user should view Release {string} label")
	public void user_should_view_release_label(String Release) {
		
	}
	@And("the user should view Release {string} label")
	public void the_user_should_view_release_label(String ExRelease) throws InterruptedException {
		String ActualRelease=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateReleaseLabel_In_SegmentLandingDetailsPage();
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


	@And("the user should view All Companies {string} label")
	public void the_user_should_view_all_companies_label(String ExAllCompanies) throws InterruptedException {
		String ActualAllCompanies = TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateAllCompaniesLabel_In_SegmentLandingDetailsPage();
		if(ActualAllCompanies.equals(ExAllCompanies)) {
			System.out.println(
			        "PASS: Expected = " + ExAllCompanies + ", Actual = " + ActualAllCompanies);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllCompanies + ", Actual = " + ActualAllCompanies);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllCompanies + ", Actual: " + ActualAllCompanies);
		}
	}
	
	@And("user should view Companies {string} label")
	public void user_should_view_companies_label(String Companies) {
		
	}
	@And("the user should view Companies {string} label")
	public void the_user_should_view_companies_label(String ExCompanies) throws InterruptedException {
		String ActualCompanies=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateCompaniesLabel_In_SegmentLandingDetailsPage();
		if(ActualCompanies.equals(ExCompanies)) {
			System.out.println(
			        "PASS: Expected = " + ExCompanies + ", Actual = " + ActualCompanies);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCompanies + ", Actual = " + ActualCompanies);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCompanies + ", Actual: " + ActualCompanies);
		}
	}

	@And("user should view All Service Type Classes {string} label")
	public void user_should_view_all_service_type_classes_label(String AllServiceTypeClasses) {
		
	}
	@And("the user should view All Service Type Classes {string} label")
	public void the_user_should_view_all_service_type_classes_label(String ExAllServiceTypeClasses) throws InterruptedException {
		String ActualAllServiceTypeClasses=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateAllServiceTypeClassesLabel_In_SegmentLandingDetailsPage();
		if(ActualAllServiceTypeClasses.equals(ExAllServiceTypeClasses)) {
			System.out.println(
			        "PASS: Expected = " + ExAllServiceTypeClasses + ", Actual = " + ActualAllServiceTypeClasses);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllServiceTypeClasses + ", Actual = " + ActualAllServiceTypeClasses);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllServiceTypeClasses + ", Actual: " + ActualAllServiceTypeClasses);
		}
	}

	@And("user should view Service Type Class {string} label")
	public void user_should_view_service_type_class_label(String ServiceTypeClass) {
		
	}
	@And("the user should view Service Type Class {string} label")
	public void the_user_should_view_service_type_class_label(String ExServiceTypeClass) throws InterruptedException {
		String ActualServiceTypeClass=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateServiceTypeClassLabel_In_SegmentLandingDetailsPage();
		if(ActualServiceTypeClass.equals(ExServiceTypeClass)) {
			System.out.println(
			        "PASS: Expected = " + ExServiceTypeClass + ", Actual = " + ActualServiceTypeClass);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExServiceTypeClass + ", Actual = " + ActualServiceTypeClass);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExServiceTypeClass + ", Actual: " + ActualServiceTypeClass);
		}
	}

	@And("user should view Dependencies {string} label section")
	public void user_should_view_dependencies_label_section(String Dependencies) {
		
	}
	@And("the user should view Dependencies {string} label section")
	public void the_user_should_view_dependencies_label_section(String ExDependenciesLabelSession) throws InterruptedException {
		String ActualDependenciesLabelSession= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateDependenciesLabel_In_SegmentLandingDetailsPage();
		if(ActualDependenciesLabelSession.equals(ExDependenciesLabelSession)) {
			System.out.println(
			        "PASS: Expected = " + ExDependenciesLabelSession + ", Actual = " + ActualDependenciesLabelSession);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDependenciesLabelSession + ", Actual = " + ActualDependenciesLabelSession);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDependenciesLabelSession + ", Actual: " + ActualDependenciesLabelSession);
		}
	}

	@And("user should view Advanced Filters {string} label")
	public void user_should_view_advanced_filters_label(String AdvancedFilters) {
		
	}

	@And("the user should view Advanced Filters {string} label")
	public void the_user_should_view_advanced_filters_label(String ExAdvancedFilter) throws InterruptedException {
		String ActualAdvancedFilter= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateAdvancedFiltersLabel_In_SegmentLandingDetailsPage();
		if(ActualAdvancedFilter.equals(ExAdvancedFilter)) {
			System.out.println(
			        "PASS: Expected = " + ExAdvancedFilter + ", Actual = " + ActualAdvancedFilter);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAdvancedFilter + ", Actual = " + ActualAdvancedFilter);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAdvancedFilter + ", Actual: " + ActualAdvancedFilter);
		}
 	}
	@And("user should view Master List Filters {string} label")
	public void user_should_view_master_list_filters_label(String MasterListFilter) {
		
	}
	
	@And("the user should view Master List Filters {string} label")
	public void the_user_should_view_master_list_filters_label(String ExMasterListFilterLabel) throws InterruptedException {
		String ActualMasterListFilterLabel=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateMasterListFiltersLabel_In_SegmentLandingDetailsPage();
		if(ActualMasterListFilterLabel.equals(ExMasterListFilterLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExMasterListFilterLabel + ", Actual = " + ActualMasterListFilterLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMasterListFilterLabel + ", Actual = " + ActualMasterListFilterLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMasterListFilterLabel + ", Actual: " + ActualMasterListFilterLabel);
		}
	}

	@And("user should view Condition Group {string} label")
	public void user_should_view_condition_group_label(String ConditionGroup) {
		
	}
	@And("the user should view Condition Group {string} label")
	public void the_user_should_view_condition_group_label(String ExConditionGroupLabel) throws InterruptedException {
		String ActualConditionGroupLabel=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateConditionGroupLabel_In_SegmentLandingDetailsPage();
		if(ActualConditionGroupLabel.equals(ExConditionGroupLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExConditionGroupLabel + ", Actual = " + ActualConditionGroupLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExConditionGroupLabel + ", Actual = " + ActualConditionGroupLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExConditionGroupLabel + ", Actual: " + ActualConditionGroupLabel);
		}
	}

	@And("user should view Attribute {string} label")
	public void user_should_view_attribute_label(String Attribute) {
		
	}
	@And("the user should view Attribute {string} label")
	public void the_user_should_view_attribute_label(String ExAttribute) throws InterruptedException {
		String ActualAttribute=TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateAttributeLabel_In_SegmentLandingDetailsPage();
		if(ActualAttribute.equals(ExAttribute)) {
			System.out.println(
			        "PASS: Expected = " + ExAttribute + ", Actual = " + ActualAttribute);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAttribute + ", Actual = " + ActualAttribute);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAttribute + ", Actual: " + ActualAttribute);
		}
	}

	@And("user should view Comparator {string} label")
	public void user_should_view_comparator_label(String Comparator) {
		
	}

	@And("the user should view Comparator {string} label")
	public void the_user_should_view_comparator_label(String ExComparator) throws InterruptedException {
		String ActualComparator= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateComparatorLabel_In_SegmentLandingDetailsPage();
		if(ActualComparator.equals(ExComparator)) {
			System.out.println(
			        "PASS: Expected = " + ExComparator + ", Actual = " + ActualComparator);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExComparator + ", Actual = " + ActualComparator);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExComparator + ", Actual: " + ActualComparator);
		}
 	}
	@And("user should view Value {string} label")
	public void user_should_view_value_label(String Value) {
		
	}
	@And("the user should view Value {string} label")
	public void the_user_should_view_value_label(String ExValue) throws InterruptedException {
		String ActualValue= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateValueLabel_In_SegmentLandingDetailsPage();
		if(ActualValue.equals(ExValue)) {
			System.out.println(
			        "PASS: Expected = " + ExValue + ", Actual = " + ActualValue);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExValue + ", Actual = " + ActualValue);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExValue + ", Actual: " + ActualValue);
		}
	}

	@And("user should view Operator {string} label")
	public void user_should_view_operator_label(String Operator) {
		
	}
	@And("the user should view Operator {string} label")
	public void the_user_should_view_operator_label(String ExOperator) throws InterruptedException {
		String ActualOperator= TestContext.getPageObjectManager().getSegmentLandingDetailsPage().validateOperatorLabel_In_SegmentLandingDetailsPage();
		if(ActualOperator.equals(ExOperator)) {
			System.out.println(
			        "PASS: Expected = " + ExOperator + ", Actual = " + ActualOperator);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExOperator + ", Actual = " + ActualOperator);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExOperator + ", Actual: " + ActualOperator);
		}
	}
	@And("the user click on backword button")
	public void the_user_click_on_backword_button() {
		try {
			TestContext.getPageObjectManager().getSegmentLandingPage().navigateBackToSegmentLandingPage();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Backword Button"+e.getMessage());
		}
	}
	@And("the user should navigate back to segment landing page title {string}")
	public void the_user_should_navigate_back_to_segment_landing_page_title(String ExSegmentLandingPage) throws InterruptedException {
		String ActualSegmentLandingPage= TestContext.getPageObjectManager().getSegmentLandingPage().ValidateSegmentLandingPageScreen();
		if(ActualSegmentLandingPage.equals(ExSegmentLandingPage)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentLandingPage + ", Actual = " + ActualSegmentLandingPage);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentLandingPage + ", Actual = " + ActualSegmentLandingPage);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentLandingPage + ", Actual: " + ActualSegmentLandingPage);
		}
	}
}

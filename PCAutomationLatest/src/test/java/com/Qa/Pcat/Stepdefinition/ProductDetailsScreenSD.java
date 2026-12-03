package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
public class ProductDetailsScreenSD {
	TestContextSetup TestContext;
	public ProductDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user should navigate to {string} Product details screen")
	public void the_user_should_navigate_to_product_details_screen(String ExpectedProductDetails) throws InterruptedException {
		String ActualProductDetails=TestContext.getPageObjectManager().getProductDetailsPage().validateProdDetailsHeading();
		if(ActualProductDetails.equals(ExpectedProductDetails)) {
			System.out.println(
			        "PASS: Expected = " + ExpectedProductDetails + ", Actual = " + ActualProductDetails);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExpectedProductDetails + ", Actual = " + ActualProductDetails);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExpectedProductDetails + ", Actual: " + ActualProductDetails);
		}
	}
	
	@And("the user select the All companies checkbox in Product details screen")
	public void the_user_select_the_all_companies_checkbox_in_product_details_screen() {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnallCompaniesCheckBox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Companies"+e.getMessage());
		}
	}
	@And("the user select the All Service Type Classes checkbox in Product details screen")
	public void the_user_select_the_all_service_type_classes_checkbox_in_product_details_screen() {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnAllserviceTypeClassesCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Service Type Class"+e.getMessage());
		}
	}
	@And("the user select the All Customer Interaction Type checkbox in product details screen")
	public void the_user_select_the_all_customer_interaction_type_checkbox_in_product_details_screen() throws IOException, InterruptedException {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickAllCustomerInteractionTypeCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Customer Interaction Type "+e.getMessage());
		}
	    
	}
	@And("the user select the Standalone Product checkbox in product details page")
	public void the_user_select_the_standalone_product_checkbox_in_product_details_page() throws IOException, InterruptedException {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnstandaloneProductCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Standalone"+e.getMessage());
		}
	    
	}
	@And("^the user enter Product Short Description (.+) in product details screen$")
	public void the_user_enter_product_short_description_example_description_in_product_details_screen(String ProductShortDescription) throws IOException, InterruptedException {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().EnterproductShortTermDesData(ProductShortDescription);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Product Short Description"+e.getMessage());
		}
	}
	@And("^the user enter Product Name (.+) in product details screen$")
	public void the_user_enter_product_name_product_auto_in_product_details_screen(String ProductName) {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().productName(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Entering Product Name"+e.getMessage());
		}
	    
	}
	@And("^the user enter Product Category (.+) in product details screen$")
	public void the_user_enter_product_category_internet_in_product_details_screen(String ProductCategory) {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().selectProductCategory(ProductCategory);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Product Category "+e.getMessage());
		}
	}
	@And("^the user enter Product Description (.+) in product details screen$")
	public void the_user_enter_product_description_test_product_in_product_details_screen(String ProductDescription) throws Exception{
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterProdutDescription(ProductDescription);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Product Description "+e.getMessage());
			throw e;
		}
	}
	@And("^the user enter Min Network Speed (.+) in product details screen$")
	public void the_user_enter_min_network_speed_in_product_details_screen(String MinNetwork) {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterMinNetworkSpeed(MinNetwork);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Min Network "+e.getMessage());
		}
	    
	}
	@And("^the user enter Legacy ID (.+) in product details screen$")
	public void the_user_enter_legacy_id_legacy123_in_product_details_screen(String LegacyID) {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterLegacyID(LegacyID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Legacy ID"+e.getMessage());
		}
	}

	@And("^the user enter Partner ID (.+) in product details screen$")
	public void the_user_enter_partner_id_partner123_in_product_details_screen(String PartnerID) {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterPartnerID(PartnerID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Partner ID"+e.getMessage());
		}
	}
	
	/*
	@And("I should see {string} All Companies checkbox in Product details page under define Product stage")
	public void i_should_see_all_companies_checkbox_in_product_details_page_under_define_product_stage(String string) {
		TestContext.getPageObjectManager().getProductDetailsPage().allcompaniesLabelValidation(string);
	}
	@And("I should see {string} Conpany dropdown in product details page under define Product stage.")
	public void i_should_see_conpany_dropdown_in_product_details_page_under_define_product_stage(String string) {
		TestContext.getPageObjectManager().getProductDetailsPage().companyDropdownLabelValidation(string);
	}
	@And("I should see {string} All Service Type Classes checkbox in Product details page under define Product stage")
	public void i_should_see_all_service_type_classes_checkbox_in_product_details_page_under_define_product_stage(String string) {
		TestContext.getPageObjectManager().getProductDetailsPage().AllServiceTypeClassCheckboxLabelValidation(string);
	}
	@And("I should see {string} Service Type Class dropdown  in Product details page under define Product stage")
	public void i_should_see_service_type_class_dropdown_in_product_details_page_under_define_product_stage(String string) {
		TestContext.getPageObjectManager().getProductDetailsPage().ServiceTypeClassDropdownLabelValidation(string);
	}
	@And("^I select customer Interaction type value from (.+) dropdown for Product.$")
	public void i_select_customer_interaction_type_value_from_conversion_dropdown_for_product(String string) {
		TestContext.getPageObjectManager().getProductDetailsPage().selectInteractionValue(string);
	}
	@And("I should see {string} Customer Interaction Type dropdown in Product details page under define Product stage")
	public void i_should_see_customer_interaction_type_dropdown_in_product_details_page_under_define_product_stage(String string) {
		 TestContext.getPageObjectManager().getProductDetailsPage().customerInteractionTypeDropdownLabelValidation(string);
	}
	@And("I should see {string} Standalone Product CheckBox in Product details page under define Product stage")
	public void i_should_see_standalone_product_check_box_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().standaloneCheckboxLabelValidation(string);
	}
	@And("I should see {string} Product ID in Product detais page under define Product stage")
	public void i_should_see_product_id_in_product_detais_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().productIDLabelValidation(string);
	}
	@And("I should see {string} Product Name field in Product details page under define Product stage")
	public void i_should_see_product_name_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().productNameLabelValidation(string);
	}
	@And("I should see {string} Product Short Description field in Product details page under define Product stage")
	public void i_should_see_product_short_description_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().productShortDescripLabelValidation(string);
	}
	@And("I should see {string} Release dropdown in Product details page under define stage")
	public void i_should_see_release_dropdown_in_product_details_page_under_define_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().releaseLabelValidation(string);
	}
	@And("I should see {string} Product Category dropdown in Product details page under define Product stage")
	public void i_should_see_product_category_dropdown_in_product_details_page_under_define_product_stage(String string) {
		 
		 TestContext.getPageObjectManager().getProductDetailsPage().productCategoryLabelValidation(string);
	}
	@And("I should see {string} Product Description field in Product details page under define Product stage")
	public void i_should_see_product_description_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().productdescripLabelValidation(string);
	}
	@And("I should see {string} Start Date in Product details page under define Product stage")
	public void i_should_see_start_date_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().startDateLabelValidation(string);
	}
	@And("I should see {string} End Date in Product details page under define Product stage")
	public void i_should_see_end_date_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().endDateLabelValidation(string);
	}
	@And("I should see {string} Min Network Speed field in Product details page under define Product stage")
	public void i_should_see_min_network_speed_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().minNetworkSpeedLabelValidation(string);
	}
	@And("I should see {string} Min Cardinality field in Product details page under define Product stage")
	public void i_should_see_min_cardinality_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().minCardinalityLabelValidation(string);
	}
	@And("I should see {string} Max Cardinality field in Product details page under define Product stage")
	public void i_should_see_max_cardinality_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().maxCardinalityLabelValidation(string);
	}
	@And("I should see {string} Legacy ID field in Product details page under define Product stage")
	public void i_should_see_legacy_id_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().legacyIDLabelValidation(string);
	}
	@And("I should see {string} Partner ID field in Product details page under define Product stage")
	public void i_should_see_partner_id_field_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().partnerIDLabelValidation(string);
	}
	@And("I should see {string} Close without Saving button in Product details page under define Product stagee")
	public void i_should_see_close_without_saving_button_in_product_details_page_under_define_product_stagee(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().closeWithoutSavingLabelValidation(string);
	}
	@And("I should see {string} Save for later button in Product details page under define Product stage")
	public void i_should_see_save_for_later_button_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().saveForLaterLabelValidation(string);
	}
	
	@And("I Click on Standalone checkbox")
	public void i_click_on_standalone_checkbox() {
	    TestContext.getPageObjectManager().getProductDetailsPage().standaloneProduct();
	}
	@And("I should see {string} Next button in Product details page under define Product stage")
	public void i_should_see_next_button_in_product_details_page_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductDetailsPage().nextButtonLabel(string);
	}
     */
}
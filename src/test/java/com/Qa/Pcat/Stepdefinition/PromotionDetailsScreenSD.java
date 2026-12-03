package com.Qa.Pcat.Stepdefinition;


import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionDetailsScreenSD{
	TestContextSetup TestContext;
	public PromotionDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to Promotion Details {string} screen")
	public void the_user_should_navigate_to_promotion_details_screen(String ExPromotionDetails) throws InterruptedException {
		String ActualPromotionDetails= TestContext.getPageObjectManager().getPromotionDetailsPage().validatePromotionDetailsScreen();
		if(ActualPromotionDetails.equals(ExPromotionDetails)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionDetails + ", Actual = " + ActualPromotionDetails);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionDetails + ", Actual = " + ActualPromotionDetails);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionDetails + ", Actual: " + ActualPromotionDetails);
		}
	}

	@And("the user click the All companies checkbox in Promotion Details Page")
	public void the_user_click_the_all_companies_checkbox_in_promotion_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().clickOnAllCompanies();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on All Companies CheckBox"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click the All Service Type Classes checkbox in Promotion Details Page")
	public void the_user_click_the_all_service_type_classes_checkbox_in_promotion_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().ClickOnAllServiceTypeClasses();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on All Service Type Classes CheckBox"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click the All Customer Interaction Type value from Active dropdown in Promotion Details Page")
	public void the_user_click_the_all_customer_interaction_type_value_from_active_dropdown_in_promotion_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().ClickOnAllCustomerInteractionType();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on All Customer Interaction Type Classes CheckBox"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click the All Product Types checkbox in Promotion Details Page")
	public void the_user_click_the_all_product_types_checkbox_in_promotion_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().ClickOnAllProductTypes();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on All Product Type  CheckBox"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user enter promotion name in (.+) name field in Promotion Details Page$")
	public void the_user_enter_promotion_name_in_promotion_auto_name_field_in_promotion_details_page(String PromoName) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enterPromotionName(PromoName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Promotion Name"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter (.+) in display priority field in Promotion Details Page$")
	public void the_user_enter_in_display_priority_field_in_promotion_details_page(String DisplayPriority) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enterDisplayPriority(DisplayPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Display Priority"+e.getMessage());
			throw e;
		}
	}
	@And("^the user enter the value into (.+) cart priority field in Promotion Details Page$")
	public void the_user_enter_the_value_into_cart_priority_field_in_promotion_details_page(String CartPriority) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enterCartPriority(CartPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Cart Priority "+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user select Promotion type from (.+) promotion type dropdown in Promotion Details Page$")
	public void the_user_select_promotion_type_from_included_promotion_type_dropdown_in_promotion_details_page(String PromoType) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().selectPromotionType(PromoType);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Promotion Type"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user enter the value into (.+) promotion short description field in Promotion Details Page$")
	public void the_user_enter_the_value_into_promotion_short_description_promotion_short_description_field_in_promotion_details_page(String promotionShortDescription) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enterPromotionShortDescription(promotionShortDescription);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Promotion Short Description"+e.getMessage());
			throw e;
		}
	}
	@And("^the user enter the value into (.+) legacy id field in Promotion Details Page$")
	public void the_user_enter_the_value_into_legacy_id_field_in_promotion_details_page(String LegeacyID ) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enterLegacyId(LegeacyID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering LegeacyID"+e.getMessage());
			throw e;
		}
	}

	@And("the user enable all channels checkbox in Promotion Details Page")
	public void the_user_enable_all_channels_checkbox_in_promotion_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDetailsPage().enableAllChannelCheckBox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking All Channels CheckBox"+e.getMessage());
			throw e;
		}
	}


}

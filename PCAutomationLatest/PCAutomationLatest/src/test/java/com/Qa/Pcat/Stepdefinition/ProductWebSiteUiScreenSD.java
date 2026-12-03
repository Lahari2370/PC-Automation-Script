package com.Qa.Pcat.Stepdefinition;



import java.io.IOException;

import org.testng.Assert;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class ProductWebSiteUiScreenSD {
	TestContextSetup TestContext;
	public ProductWebSiteUiScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to Website UI {string} screen")
	public void the_user_should_navigate_to_website_ui_screen(String ExWebsiteScreen) throws InterruptedException {
		String ActualWebsiteScreen = TestContext.getPageObjectManager().getProductWebsiteUIPage().websiteUILabelValidation();
		if(ActualWebsiteScreen.equals(ExWebsiteScreen)) {
			System.out.println(
			        "PASS: Expected = " + ExWebsiteScreen + ", Actual = " + ActualWebsiteScreen);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExWebsiteScreen + ", Actual = " + ActualWebsiteScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExWebsiteScreen + ", Actual: " + ActualWebsiteScreen);
		}
	}

	@And("^the user enter (.+) value in display priority field$")
	public void the_user_enter_value_in_display_priority_field(String DisplayPriority) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDisplaypriority(DisplayPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Display Priority "+e.getMessage());
		}
	}

	@And("^the user enter (.+) value in Cart priority field$")
	public void the_user_enter_value_in_cart_priority_field(String CartPriority) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterCartpriority(CartPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Display Priority"+e.getMessage());
		}
	}

	@And("^the user enter (.+) value in Eyebrow field$")
	public void the_user_enter_eyebrow_value_in_eyebrow_field(String Eyebrow) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterEyebrow(Eyebrow);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Eyebrow"+e.getMessage());
		}
	}

	@And("^the user enter (.+) value in Tooltip field$")
	public void the_user_enter_tooltip_value_in_tooltip_field(String Tooltip) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterTooltip(Tooltip);
		}
		catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Tooltip"+e.getMessage());
		}
	}

	
	@Then("^the user enter (.+) value in sub price text$")
	public void the_user_enter_$_value_in_sub_price_text(String subPriceText) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterSubtextprice(subPriceText);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Sub Price"+e.getMessage());
		}
	}

	@And("the user select show badge check box")
	public void the_user_select_show_badge_check_box() {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().clickonShowBadge();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on ShowBadge"+e.getMessage());
		}
	}

	@And("the user select Recommended check box")
	public void the_user_select_recommended_check_box() {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().clickonrecommended();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Recommended "+e.getMessage());
		}
	}
//	@Then("^I pass the value (.+) to Feature body$")
//	public void i_pass_the_value_feature_body_to_feature_body(String FeatureBody) {
//		TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterValuetoFeatureBody(FeatureBody);
//	}
//	@Then("I click on add feature button under Feature Topics section")
//	public void i_click_on_add_feature_button_under_feature_topics_section() {
//		TestContext.getPageObjectManager().getProductWebsiteUIPage().clickOnAddFrameButton();
//	}
//	@Then("^I pass value (.+) to the Feature Topics body$")
//	public void i_pass_value_feature_topic_to_the_feature_topics_body(String featureTopic) {
//		TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterValuetoFeatureTopics(featureTopic);
//	}
	
	@And("^the user enter value to (.+) Offer length field$")
	public void the_user_enter_value_to_offer_length_field(String OfferLength) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterOfferLength(OfferLength);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering OfferLength"+e.getMessage());
		}
	    
	}
//	@Then("^I pass value to (.+) Feature Disclaimer field$")
//	public void i_pass_value_to_feature_disclaimer_feature_disclaimer_field(String featureDesclaimer) {
//		TestContext.getPageObjectManager().getProductWebsiteUIPage().featureDisclaimer(featureDesclaimer);
//	}
	
	@And("^the user enter value to (.+) early term fee field$")
	public void the_user_enter_value_to_$_early_term_fee_field(String EarlyTerm) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterEarlyTermFee(EarlyTerm);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering EarlyTermFee"+e.getMessage());
		}
	}

	@And("^the user enter value to (.+) speed tier field$")
	public void the_user_enter_value_to_speed_tier_field(String SpeedTier) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterSpeedTier(SpeedTier);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Speed Tier"+e.getMessage());
		}
	}

	@Then("^the user enter value to (.+) down speed field$")
	public void the_user_enter_value_to_down_speed_field(String DownSpeed) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDownSpeed(DownSpeed);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Down Speedt"+e.getMessage());
		}
	}

	@And("^the user enter  value to (.+) up speed filed$")
	public void the_user_enter_value_to_up_speed_filed(String Upspeed) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterUpSpeed(Upspeed);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Up Speed"+e.getMessage());
		}
	}

	@Then("^the user enter value to (.+) latency field$")
	public void the_user_enter_value_to_test_latency_field(String Latency) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterLatency(Latency);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Latency"+e.getMessage());
		}
	}

	@And("^the user enter value to (.+) data cap field$")
	public void the_user_enter_value_to_data_cap_field(String DataCap) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDataCap(DataCap);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Data Cap"+e.getMessage());
		}
	}

	@And("the user should navigate to {string} Product Data Override")
	public void the_user_should_navigate_to_product_data_override(String ExProductOverrideSection) throws InterruptedException {
		String ActualProductOverrideSection=TestContext.getPageObjectManager().getProductWebsiteUIPage().validateOverrideSectionforProduct();
		if(ActualProductOverrideSection.equals(ExProductOverrideSection)) {
			System.out.println(
			        "PASS: Expected = " + ExProductOverrideSection + ", Actual = " + ActualProductOverrideSection);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductOverrideSection + ", Actual = " + ActualProductOverrideSection);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductOverrideSection + ", Actual: " + ActualProductOverrideSection);
		}
	}

	@And("the user click on {string} Add Offer Data Override for Product")
	public void the_user_click_on_add_offer_data_override_for_product(String string) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().ClickonAddOfferDataOverride();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Add Offer Data Override for Product "+e.getMessage());
		}
	}

	@And("^the user select (.+) Type from Type Dropdown in Product$")
	public void the_user_select_override_type_from_type_dropdown_in_product(String OverrideType) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectTypeValueFromDropdown(OverrideType);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Override Type"+e.getMessage());
		}
	}
	@And("^the user Enter (.+) Priority from Override Session$")
	public void the_user_enter_test_priority_priority_from_override_session(String PriorityOR) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterPriorityOR(PriorityOR);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Priority"+e.getMessage());
		}
	}
	@And("^the user select (.+) Field from Field Dropdown in Product$")
	public void the_user_select_legacy_id_field_from_field_dropdown_in_product(String value) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectFieldValue(value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting field Type"+e.getMessage());
		}
	}

	@And("^the user Enter (.+) in Value Field in Product$")
	public void the_user_enter_test_data_in_value_field_in_product(String Value) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterValue(Value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Value"+e.getMessage());
		}
	}
	
	@And("^the user select (.+) segment value from Override Session$")
	public void the_user_select_segment_name_segment_value_from_override_session(String Segment) {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectSegmentOverrideSession(Segment);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Segment"+e.getMessage());
		}
	}

	@And("the user click on Submit button for Override")
	public void the_user_click_on_submit_button_for_override() {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().ClickonSubmitPro();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit in Override"+e.getMessage());
		}
	}

//	@And("I should see {string} Display Priority field in WebsiteUI page under define product stage")
//	public void i_should_see_display_priority_field_in_website_ui_page_under_define_product_stage(String string) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().displayPriorityLabelValidation(string);
//	}
//	@And("I should see {string} Cart Priority field in WebsiteUI page under define product stage")
//	public void i_should_see_cart_priority_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().cartPriorityLabelValidation(string);
//	}
//	@And("I should see {string} Eyebrow field in WebsiteUI page under define product stage")
//	public void i_should_see_eyebrow_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().eyebrowLabelValidation(string);
//	}
//	@And("I should see {string} Tooltip field in WebsiteUI page under define product stage")
//	public void i_should_see_tooltip_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().toolTipLabelValidation(string);
//	}
//	@And("I should see {string} Sub-price Text in WebsiteUI page under define product stage")
//	public void i_should_see_sub_price_text_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().subPriceTextLabelValidation(string);
//	}
//	@And("I should see {string} Show Badge field in WebsiteUI page under define product stage")
//	public void i_should_see_show_badge_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().showBadgeCheckboxLabelValidation(string);
//	}
//	@And("I should see {string} Badge Text field in  WebsiteUI page under define product stage")
//	public void i_should_see_badge_text_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().badgeTextLabelValidation(string);
//	}
//	@And("I should see {string} Badge Priority dropdown in  WebsiteUI page under define product stage")
//	public void i_should_see_badge_priority_dropdown_in_website_ui_page_under_define_product_stage(String string) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().badgePriorityLabelValidation(string);
//	}
//	@And("I should see {string} Recommended CheckBox in  WebsiteUI page under define product stage")
//	public void i_should_see_recommended_check_box_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().recommendedCheckboxLabelValidation(string);
//	}
//	@And("I should see {string} Feature Body field in  WebsiteUI page under define product stage")
//	public void i_should_see_feature_body_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().featureBodyLabelValidation(string);
//	}
//	@And("I should see {string} Feature Topices field in  WebsiteUI page under define product stage")
//	public void i_should_see_feature_topices_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().FeatureTopicLabelValidation(string);
//	}
//	@And("I should see {string} + Add Feature button in  WebsiteUI page under define product stage")
//	public void i_should_see_add_feature_button_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().addfeatureforTopicbodyButtonLabelValidation(string);
//	}
//	@And("I should see {string} Offer Length field in  WebsiteUI page under define product stage")
//	public void i_should_see_offer_length_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().offerLengthLabelValidation(string);
//	}
//	@And("I should see {string} Feature Disclaimer field in  WebsiteUI page under define product stage")
//	public void i_should_see_feature_disclaimer_field_in_website_ui_page_under_define_product_stage(String string) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().featureDisclaimerLabelValidation(string);
//	}
//	@And("I should see {string} Broadband Label in  WebsiteUI page under define product stage")
//	public void i_should_see_broadband_label_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().BroadbandLabelValidation(string);
//	}
//	@And("I should see {string} Product Name field in  WebsiteUI page under define product stage")
//	public void i_should_see_product_name_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().productnameLabelValidation(string);
//	}
//	@And("I should see {string} Monthly Price field in  WebsiteUI page under define product stage")
//	public void i_should_see_monthly_price_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().monthlyPriceLabelValidation(string);
//	}
//	@And("I should see {string} Provider Monthly Chargers & Fees in  WebsiteUI page under define product stage")
//	public void i_should_see_provider_monthly_chargers_fees_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().providerMonthlyChargerAndFeesLabelValidation(string);
//	}
//	@And("I should see {string}  + Add Provider Monthly Chargers & Fees button in WebsiteUI page under define product stage")
//	public void i_should_see_add_provider_monthly_chargers_fees_button_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().addbuttonproviderMonthlyChargerAndFeesLabelValidation(string);
//	}
//	@And("I click on + Add Provider Monthly Chargers & Fees")
//	public void i_click_on_add_provider_monthly_chargers_fees() {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().clickOnAddPMC();
//	}
//	@And("I should see {string} All Customer Interaction Type")
//	public void i_should_see_all_customer_interaction_type(String AllCustomerInteractionType) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().validateAllCustomerInteractionTypeLabel(AllCustomerInteractionType);
//	}
//	@And("I should see {string} Fee Description field under Provider Monthly Chargers & Fees in WebsiteUI page under define product stage")
//	public void i_should_see_fee_description_field_under_provider_monthly_chargers_fees_in_website_ui_page_under_define_product_stage(String string) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().descriptionProviderMonthlyChargerAndFeesLabelValidation(string);
//	}
//	@And("I should see {string} Price field under Provider Monthly Chargers & Fees field in WebsiteUI page under define product stage")
//	public void i_should_see_price_field_under_provider_monthly_chargers_fees_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().priceProviderMonthlyChargerAndFeesLabelValidation(string);
//	}
//	@And("I should see {string} One Time Fees in WebsiteUI page under define product stage")
//	public void i_should_see_one_time_fees_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().oneTimeFeesLabelValidation(string);
//	}
//	@And("I click on + One Time Fees button")
//	public void i_click_on_one_time_fees_button() {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().clickOnOTF();
//	}
//	@And("^I enter (.+) Fee Description under Provider Monthly Chargers & Fees in WebsiteUI page under define product stage$")
//	public void i_enter_test123_fee_description_under_provider_monthly_chargers_fees_in_website_ui_page_under_define_product_stage(String des){
//		TestContext.getPageObjectManager().getProductWebsiteUIPage().enterValueFeeDesPMC(des);
//	}
//	@And("^I enter (.+) Price field under Provider Monthly Chargers & Fees field in WebsiteUI page under define product stage$")
//	public void i_enter_price_field_under_provider_monthly_chargers_fees_field_in_website_ui_page_under_define_product_stage(String price) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().enterValuepricePMC(price);
//	}
//	@And("^I enter (.+) Fee Description field under One Time Fees in WebsiteUI page under define product stage$")
//	public void i_enter_test123_fee_description_field_under_one_time_fees_in_website_ui_page_under_define_product_stage(String des) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().enterValueFeeDesOTF(des);
//	}
//	@And("^I enter (.+) Price field under One Time Fees field in WebsiteUI page under define product stage$")
//	public void i_enter_price_field_under_one_time_fees_field_in_website_ui_page_under_define_product_stage(String price) {
//	   TestContext.getPageObjectManager().getProductWebsiteUIPage().enterValuepriceOTF(price);
//	}
//	@And("I should see {string} Fee Description field under One Time Fees in WebsiteUI page under define product stage")
//	public void i_should_see_fee_description_field_under_one_time_fees_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().decriptionOneTimeFeesLabelValidation(string);
//	}
//	@And("I should see {string} Price field under One Time Fees field in WebsiteUI page under define product stage")
//	public void i_should_see_price_field_under_one_time_fees_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().priceOneTimeFeesLabelValidation(string);
//	}
//	@And("I should see {string} Early Term Fee field in WebsiteUI page under define product stage")
//	public void i_should_see_early_term_fee_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().earlyTermFeeLabelValidation(string);
//	}
//	@And("I should see {string} Speed Tier field in WebsiteUI page under define product stage")
//	public void i_should_see_speed_tier_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().speedTierLabelValidation(string);
//	}
//	@And("I should see {string} DownSpeed field in WebsiteUI page under define product stage")
//	public void i_should_see_down_speed_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().downSpeedLabelValidation(string);
//	}
//	@And("I should see {string} UpSpeed field in WebsiteUI page under define product stage")
//	public void i_should_see_up_speed_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().upSpeedLabelValidation(string);
//	}
//	@And("I should see {string} Latency field in WebsiteUI page under define product stage")
//	public void i_should_see_latency_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().lagencyLabelValidation(string);
//	}
//	@And("I should see {string} Data Cap field in WebsiteUI page under define product stage")
//	public void i_should_see_data_cap_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().dataCapLabelValidation(string);
//	}
//	@And("I should see {string} Unique Plan ID in WebsiteUI page under define product stage")
//	public void i_should_see_unique_plan_id_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().uniquePlanIDLabelValidation(string);
//	}
//	@And("I should see {string} Monthly Price Dusclaimer field in  WebsiteUI page under define product stage")
//	public void i_should_see_monthly_price_dusclaimer_field_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().monthlyPriceDisclaimerLabelValidation(string);
//	}
//	@And("I should see {string} Go to Review in WebsiteUI page under define product stage")
//	public void i_should_see_go_to_review_in_website_ui_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductWebsiteUIPage().goToReviewLabelValidation(string);
//	}

}

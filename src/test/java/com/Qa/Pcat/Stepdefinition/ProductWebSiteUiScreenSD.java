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
	public void the_user_enter_value_in_display_priority_field(String DisplayPriority) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDisplaypriority(DisplayPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Display Priority "+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter (.+) value in Cart priority field$")
	public void the_user_enter_value_in_cart_priority_field(String CartPriority) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterCartpriority(CartPriority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Display Priority"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter (.+) value in Eyebrow field$")
	public void the_user_enter_eyebrow_value_in_eyebrow_field(String Eyebrow) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterEyebrow(Eyebrow);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Eyebrow"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter (.+) value in Tooltip field$")
	public void the_user_enter_tooltip_value_in_tooltip_field(String Tooltip) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterTooltip(Tooltip);
		}
		catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Tooltip"+e.getMessage());
			throw e;
		}
	}

	@Then("^the user enter (.+) value in sub price text$")
	public void the_user_enter_$_value_in_sub_price_text(String subPriceText) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterSubtextprice(subPriceText);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Sub Price"+e.getMessage());
			throw e;
		}
	}

	@And("the user select show badge check box")
	public void the_user_select_show_badge_check_box() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().clickonShowBadge();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on ShowBadge"+e.getMessage());
			throw e;
		}
	}

	@And("the user select Recommended check box")
	public void the_user_select_recommended_check_box() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().clickonrecommended();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Recommended "+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter value to (.+) Offer length field$")
	public void the_user_enter_value_to_offer_length_field(String OfferLength) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterOfferLength(OfferLength);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering OfferLength"+e.getMessage());
			throw e;
		}	    
	}

	@And("^the user enter value to (.+) early term fee field$")
	public void the_user_enter_value_to_$_early_term_fee_field(String EarlyTerm) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterEarlyTermFee(EarlyTerm);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering EarlyTermFee"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter value to (.+) speed tier field$")
	public void the_user_enter_value_to_speed_tier_field(String SpeedTier) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterSpeedTier(SpeedTier);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Speed Tier"+e.getMessage());
			throw e;
		}
	}

	@Then("^the user enter value to (.+) down speed field$")
	public void the_user_enter_value_to_down_speed_field(String DownSpeed) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDownSpeed(DownSpeed);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Down Speedt"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter  value to (.+) up speed filed$")
	public void the_user_enter_value_to_up_speed_filed(String Upspeed) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterUpSpeed(Upspeed);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Up Speed"+e.getMessage());
			throw e;
		}
	}

	@Then("^the user enter value to (.+) latency field$")
	public void the_user_enter_value_to_test_latency_field(String Latency) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterLatency(Latency);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Latency"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter value to (.+) data cap field$")
	public void the_user_enter_value_to_data_cap_field(String DataCap) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().enterDataCap(DataCap);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Data Cap"+e.getMessage());
			throw e;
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
	public void the_user_click_on_add_offer_data_override_for_product(String string) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().ClickonAddOfferDataOverride();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Add Offer Data Override for Product "+e.getMessage());
			throw e;
		}
	}

	@And("^the user select (.+) Type from Type Dropdown in Product$")
	public void the_user_select_override_type_from_type_dropdown_in_product(String OverrideType) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectTypeValueFromDropdown(OverrideType);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Override Type"+e.getMessage());
			throw e;
		}
	}
	@And("^the user Enter (.+) Priority from Override Session$")
	public void the_user_enter_test_priority_priority_from_override_session(String PriorityOR) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterPriorityOR(PriorityOR);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Priority"+e.getMessage());
			throw e;
		}
	}
	@And("^the user select (.+) Field from Field Dropdown in Product$")
	public void the_user_select_legacy_id_field_from_field_dropdown_in_product(String value) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectFieldValue(value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting field Type"+e.getMessage());
			throw e;
		}
	}

	@And("^the user Enter (.+) in Value Field in Product$")
	public void the_user_enter_test_data_in_value_field_in_product(String Value) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().EnterValue(Value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Value"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user select (.+) segment value from Override Session$")
	public void the_user_select_segment_name_segment_value_from_override_session(String Segment) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().selectSegmentOverrideSession(Segment);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Segment"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on Submit button for Override")
	public void the_user_click_on_submit_button_for_override() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductWebsiteUIPage().ClickonSubmitPro();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit in Override"+e.getMessage());
			throw e;
		}
	}
	
	
	//Error Validation
	@And("the user should encounter an warning message {string} for CartPriority")
	public void the_user_should_encounter_an_warning_message_for_cart_priority(String ExCartPriorityError) throws InterruptedException {
	    String ActualCartPriorityError=TestContext.getPageObjectManager().getProductWebsiteUIPage().validateCartPriorityErrorMge().replaceAll("\\s+", " ").trim();
	    if(ActualCartPriorityError.equals(ExCartPriorityError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExCartPriorityError + ", Actual = " + ActualCartPriorityError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExCartPriorityError + ", Actual = " + ActualCartPriorityError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCartPriorityError + ", Actual: " + ActualCartPriorityError);
		}
	}
	
	@And("the user should encounter an warning message {string} for DisplayPriority")
	public void the_user_should_encounter_an_warning_message_for_display_priority(String ExDisplayPriorityError) throws InterruptedException {
	    String ActualDisplayPriorityError =TestContext.getPageObjectManager().getProductWebsiteUIPage().validateDisplayPriorityErrorMge().replaceAll("\\s+", " ").trim();
	    if(ActualDisplayPriorityError.equals(ExDisplayPriorityError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExDisplayPriorityError + ", Actual = " + ActualDisplayPriorityError);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExDisplayPriorityError + ", Actual = " + ActualDisplayPriorityError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDisplayPriorityError + ", Actual: " + ActualDisplayPriorityError);
		}
	}
	
}

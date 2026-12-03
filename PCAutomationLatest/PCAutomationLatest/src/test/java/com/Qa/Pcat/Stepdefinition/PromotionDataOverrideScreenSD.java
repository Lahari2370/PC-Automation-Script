package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionDataOverrideScreenSD {
	TestContextSetup TestContext;
	public PromotionDataOverrideScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user should navigate to {string} Promotion Data Override")
	public void the_user_should_navigate_to_promotion_data_override(String ExPromotionDataOverrideSessionLabel) throws InterruptedException {
		String ActualPromotionDataOverrideSessionLabel=TestContext.getPageObjectManager().getPromotionDataOverridePage().validatePromotionDataOverride();
		if(ActualPromotionDataOverrideSessionLabel.equals(ExPromotionDataOverrideSessionLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionDataOverrideSessionLabel + ", Actual = " + ActualPromotionDataOverrideSessionLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionDataOverrideSessionLabel + ", Actual = " + ActualPromotionDataOverrideSessionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionDataOverrideSessionLabel + ", Actual: " + ActualPromotionDataOverrideSessionLabel);
		}
	}

	@And("the user click on {string} Add Offer Data Override button")
	public void the_user_click_on_add_offer_data_override_button(String string) {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().ClickOnAddOverrideData();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Add Override Data Button"+e.getMessage());
		}
	}

	@And("^the user select (.+) Type from Type Dropdown$")
	public void the_user_select_override_type_from_type_dropdown(String Type) {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().selectTypeValueDropdown(Type);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Type"+e.getMessage());
		}
	}
	@And("^the user Enter (.+) Priority from OverrideSession$")
	public void the_user_enter_priority_from_override_session(String priority) {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().EnterPriorityOverride(priority);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering the Priority"+e.getMessage());
		}
	}

	@And("^the user select (.+) Field from Field Dropdown$")
	public void the_user_select_legacy_id_field_from_field_dropdown(String LID) {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().selectFieldValue(LID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Selecting field from Field Dropdown"+e.getMessage());
		}
	}

	@And("^the user Enter (.+) in Value Field$")
	public void the_user_enter_testdata_in_value_field(String Value) {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().enterValueforValue(Value);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Value"+e.getMessage());
		}
	}

	@And("the user click on Submit button")
	public void the_user_click_on_submit_button() {
		try {
			TestContext.getPageObjectManager().getPromotionDataOverridePage().ClickOnSubmitOverride();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit"+e.getMessage());
		}
	}
}

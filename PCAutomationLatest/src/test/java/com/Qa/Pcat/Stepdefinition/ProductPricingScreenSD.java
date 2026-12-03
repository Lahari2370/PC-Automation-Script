package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductPricingScreenSD {
	TestContextSetup TestContext;
	public ProductPricingScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user click on next button in Availability screen")
	public void the_user_click_on_next_button_in_availability_screen() {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().clickOnNext();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next button"+e.getMessage());
		}
	}
	
	@And("It should navigate to {string} pricing screen")
	public void it_should_navigate_to_pricing_screen(String PricingScreen) {
		
	}
	
	@And("the user should navigate to {string} pricing screen")
	public void the_user_should_navigate_to_pricing_screen(String ExPricingScreen) throws InterruptedException {
		String ActualPricingScreen= TestContext.getPageObjectManager().getProductPricingPage().pricingScreenValidation();
		if(ActualPricingScreen.equals(ExPricingScreen)) {
			System.out.println(
			        "PASS: Expected = " + ExPricingScreen + ", Actual = " + ActualPricingScreen);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPricingScreen + ", Actual = " + ActualPricingScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPricingScreen + ", Actual: " + ActualPricingScreen);
		}
	}

	@And("^the user select the pricing type as (.+) from pricing dropdown in pricing screen$")
	public void the_user_select_the_pricing_type_as_monthly_from_pricing_dropdown_in_pricing_screen(String PricingType) {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().selectPricingType(PricingType);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Product Type "+e.getMessage());
		}
	}

	
	@And("^the user enter the value to Amount field based on selected pricing (.+) in pricing screen$")
	public void the_user_enter_the_value_to_amount_field_based_on_selected_pricing_in_pricing_screen(String Amount) {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().enterTheAmount(Amount);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering the Amount"+e.getMessage());
		}
	}
	
	@And("^the user enter the Floor Price (.+) pricing screen in pricing screen$")
	public void the_user_enter_the_floor_price_pricing_screen_in_pricing_screen(String floorprice) {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().enterFloorprice(floorprice);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Floor Price "+e.getMessage());
		}
	}
//	@And("I should navigate to {string} Pricing section under define Product stage")
//	public void i_should_navigate_to_pricing_section_under_define_product_stage(String string) {
//	   TestContext.getPageObjectManager().getProductPricingPage().pricingSectionLabelValidation(string);
//	}
//	@And("I should see {string} Price Type dropdown in Pricing page under define Product stage")
//	public void i_should_see_price_type_dropdown_in_pricing_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductPricingPage().pricingTypeLabelValidation(string);
//	}
//	@And("I should see {string} Amount filed in Pricing page under define Product stage")
//	public void i_should_see_amount_filed_in_pricing_page_under_define_product_stage(String string) {
//	    TestContext.getPageObjectManager().getProductPricingPage().amountLabelValidation(string);
//	}
}

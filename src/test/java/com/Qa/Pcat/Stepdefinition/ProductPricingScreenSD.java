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
	public void the_user_click_on_next_button_in_availability_screen() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().clickOnNext();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Next button"+e.getMessage());
			throw e;
		}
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
	public void the_user_select_the_pricing_type_as_monthly_from_pricing_dropdown_in_pricing_screen(String PricingType) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().selectPricingType(PricingType);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Product Type "+e.getMessage());
			throw e;
		}	
	}

	
	@And("^the user enter the value to Amount field based on selected pricing (.+) in pricing screen$")
	public void the_user_enter_the_value_to_amount_field_based_on_selected_pricing_in_pricing_screen(String Amount) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().enterTheAmount(Amount);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering the Amount"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user enter the Floor Price (.+) pricing screen in pricing screen$")
	public void the_user_enter_the_floor_price_pricing_screen_in_pricing_screen(String floorprice) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductPricingPage().enterFloorprice(floorprice);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Floor Price "+e.getMessage());
			throw e;
		}
	}
	
	//Error Validation
	@And("the user should encounter an warning message {string} for PricingType")
	public void the_user_should_encounter_an_warning_message_for_pricing_type(String ExPricingTypeError) throws InterruptedException {
	    String ActualPricingTypeError =TestContext.getPageObjectManager().getProductPricingPage().ValidatePricingTypeError().replaceAll("\\s+", " ").trim();
	    if(ActualPricingTypeError.equals(ExPricingTypeError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExPricingTypeError + ", Actual = " + ActualPricingTypeError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExPricingTypeError + ", Actual = " + ActualPricingTypeError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPricingTypeError + ", Actual: " + ActualPricingTypeError);
		}
	}
	
	@And("the user should encounter an warning message {string} for FloorPrice")
	public void the_user_should_encounter_an_warning_message_for_floor_price(String ExFloorPriceError) throws InterruptedException {
	    String ActualFloorPriceError= TestContext.getPageObjectManager().getProductPricingPage().ValidateFloorPriceError().replaceAll("\\s+", " ").trim();
	    if(ActualFloorPriceError.equals(ExFloorPriceError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExFloorPriceError + ", Actual = " + ActualFloorPriceError);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExFloorPriceError + ", Actual = " + ActualFloorPriceError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFloorPriceError + ", Actual: " + ActualFloorPriceError);
		}
	}
	
	@And("the user should encounter an warning message {string} for Amount")
	public void the_user_should_encounter_an_warning_message_for_amount(String ExAmountError) throws InterruptedException {
	   String ActualAmountError=TestContext.getPageObjectManager().getProductPricingPage().ValidateAmountError().replaceAll("\\s+", " ").trim();
	   if(ActualAmountError.equals(ExAmountError)) {
		   System.out.println(
			        "PASS: Expected = " + ExAmountError + ", Actual = " + ActualAmountError);
	   }
	   else {
			System.out.println(
			        "FAIL: Expected = " + ExAmountError + ", Actual = " + ActualAmountError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAmountError + ", Actual: " + ActualAmountError);
		}
	}
}

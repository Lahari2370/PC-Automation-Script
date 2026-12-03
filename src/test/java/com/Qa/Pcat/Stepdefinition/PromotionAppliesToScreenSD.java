package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionAppliesToScreenSD {
	TestContextSetup TestContext;
	public PromotionAppliesToScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to {string} Applies To screen")
	public void the_user_should_navigate_to_applies_to_screen(String ExAppliesToScreen) throws InterruptedException {
	    String ActualAppliesToScreen= TestContext.getPageObjectManager().getPromotionAppliesToPage().validateAppliesToScreen();
	    if(ActualAppliesToScreen.equals(ExAppliesToScreen)) {
	    	System.out.println(
			        "PASS: Expected = " + ExAppliesToScreen + ", Actual = " + ActualAppliesToScreen);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExAppliesToScreen + ", Actual = " + ActualAppliesToScreen);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAppliesToScreen + ", Actual: " + ActualAppliesToScreen);
		}
	}
	
	@And("^the user select (.+) product name from product dropdown in Applies To screen$")
	public void the_user_select_product_auto_product_name_from_product_dropdown_in_applies_to_screen(String ProductName) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionAppliesToPage().selectProductFromDropdown(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Product Name"+e.getMessage());
			throw e;
		}
	}
}

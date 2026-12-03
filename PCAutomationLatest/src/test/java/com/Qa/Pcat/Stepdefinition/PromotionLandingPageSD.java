package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionLandingPageSD {

	TestContextSetup TestContext;
	public PromotionLandingPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("the user should navigate to Promotion landing page title {string}")
	public void the_user_should_navigate_to_promotion_landing_page_title(String ExPromotionLandingPageTitle) throws InterruptedException {
		String ActualPromotionLandingPageTitle= TestContext.getPageObjectManager().getPromotionLandingPage().validatePromotionLandingPageTitle();
		if(ActualPromotionLandingPageTitle.equals(ExPromotionLandingPageTitle)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionLandingPageTitle + ", Actual = " + ActualPromotionLandingPageTitle);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionLandingPageTitle + ", Actual = " + ActualPromotionLandingPageTitle);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionLandingPageTitle + ", Actual: " + ActualPromotionLandingPageTitle);
		}
	}

	@And("the user validate the column Names in Promotion landing page")
	public void the_user_validate_the_column_names_in_promotion_landing_page() throws InterruptedException {
		TestContext.getPageObjectManager().getPromotionLandingPage().ValidatePromotionLandingPageColumns();
	}

	@And("the user click on search Icon")
	public void the_user_click_on_search_icon() {
		try {
			TestContext.getPageObjectManager().getPromotionLandingPage().clickonSearchIcon();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Search Icon"+e.getMessage());
		}
	}

	@And("^the user search with Promotion Name (.+) in search bar in Promotion landing page and click on Enter$")
	public void the_user_search_with_promotion_name_promotion_auto_in_search_bar_in_promotion_landing_page_and_click_on_enter(String PromotionName) {
		try {
			TestContext.getPageObjectManager().getPromotionLandingPage().searchwithPromotionName(PromotionName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while searching Promotion Name"+e.getMessage());
		}
	}

	@And("^I click on (.+) Promotion Name in table$")
	public void i_click_on_promotion_name_promotion_name_in_table() {
		
	}
	@And("^the user click on (.+) Promotion Name in table$")
	public void the_user_click_on_promotion_auto_promotion_name_in_table(String PromotionName) {
		try {
			TestContext.getPageObjectManager().getPromotionLandingPage().clickOnRequiredPromotionInTable(PromotionName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Promotion"+e.getMessage());
		}
	}
	}

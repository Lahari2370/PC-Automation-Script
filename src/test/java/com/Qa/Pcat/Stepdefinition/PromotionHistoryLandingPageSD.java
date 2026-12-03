package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionHistoryLandingPageSD {
	TestContextSetup TestContext;
	public PromotionHistoryLandingPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate back to Promotion landing page title {string}")
	public void the_user_should_navigate_back_to_promotion_landing_page_title(String ExPromotionHistoryTitle) throws InterruptedException {
		String ActualPromotionHistoryTitle=TestContext.getPageObjectManager().getPromotionHistoryLandingPage().ValidatePromoLandingTitlePage();
		if(ActualPromotionHistoryTitle.equals(ExPromotionHistoryTitle)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionHistoryTitle + ", Actual = " + ActualPromotionHistoryTitle);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionHistoryTitle + ", Actual = " + ActualPromotionHistoryTitle);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionHistoryTitle + ", Actual: " + ActualPromotionHistoryTitle);
		}
	}

	@And("the user validate the column Names in Promotion History landing page")
	public void the_user_validate_the_column_names_in_promotion_history_landing_page() throws InterruptedException {
		TestContext.getPageObjectManager().getPromotionHistoryLandingPage().ValidatePromotionHistoryLandingPageColumnsNames();
	}
	
	@And("^the user search with Promotion Name (.+) in search bar in Promotion history landing page and click on Enter$")
	public void the_user_search_with_promotion_name_promotion_name_in_search_bar_in_promotion_history_landing_page_and_click_on_enter(String PromoName) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionHistoryLandingPage().clickonHistoryPageSearchIcon();
			TestContext.getPageObjectManager().getPromotionHistoryLandingPage().searchWithPromotionNameInHistoryPage(PromoName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while searching Promotion Name"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on search icon in Promotion History landing page")
	public void the_user_click_on_search_icon_in_promotion_history_landing_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionHistoryLandingPage().clickonHistoryPageSearchIcon();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Search"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user click on (.+) Promotion Name in table in Promotion history landing page$")
	public void the_user_click_on_promotion_name_promotion_name_in_table_in_promotion_history_landing_page(String PromoName) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionHistoryLandingPage().clickOnRequiredPromotionInTable(PromoName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Promotion in Table"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should navigate to Promotion History List {string} table with columns")
	public void the_user_should_navigate_to_promotion_history_list_table_with_columns(String string) throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionHistoryLandingPage().validatePromotionHistoryListTableName();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while performing logout"+e.getMessage());
			throw e;
		}
	}
}

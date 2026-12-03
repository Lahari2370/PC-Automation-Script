package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductHistoryLandingPageSD {
	TestContextSetup TestContext;
	public ProductHistoryLandingPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should view Product Specification History {string} label in products history page")
	public void the_user_should_view_product_specification_history_label_in_products_history_page(String ExHistoryLabel) throws InterruptedException {
		String ActualHistoryLabel=TestContext.getPageObjectManager().getProductHistoryLandingPage().validateProductHistoryScreenHeaderLabel();
		if(ActualHistoryLabel.equals(ExHistoryLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExHistoryLabel + ", Actual = " + ActualHistoryLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExHistoryLabel + ", Actual = " + ActualHistoryLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExHistoryLabel + ", Actual: " + ActualHistoryLabel);
		}
	}

	@And("the user should validate all the columns in Product History page column Names")
	public void the_user_should_validate_all_the_columns_in_product_history_page_column_names() throws InterruptedException {
		TestContext.getPageObjectManager().getProductHistoryLandingPage().validateProductHistoryLandigPageColumnNames();
	}

	@And("^the user search with Product Name (.+) in search bar in product History landing page and click on Enter$")
	public void the_user_search_with_product_name_product_auto_in_search_bar_in_product_history_landing_page_and_click_on_enter(String ProductName) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductHistoryLandingPage().clickOnSearchIcon();
			TestContext.getPageObjectManager().getProductHistoryLandingPage().searchProductInProductHistoryLandingPage(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking the Search with Product Name"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on (.+) Product Name in product History landing page table$")
	public void the_user_click_on_product_auto_product_name_in_product_history_landing_page_table(String ProductName) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductHistoryLandingPage().clickOnRequiredProductNameInProductLandingPage(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Product Name in History landing Page"+e.getMessage());
			throw e;
		}
	}
}

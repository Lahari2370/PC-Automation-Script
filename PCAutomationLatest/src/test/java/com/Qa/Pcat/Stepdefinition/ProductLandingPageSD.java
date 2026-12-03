package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductLandingPageSD {
	TestContextSetup TestContext;
	public ProductLandingPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user validate the column Names in product landing page")
	public void the_user_validate_the_column_names_in_product_landing_page() throws InterruptedException {
		TestContext.getPageObjectManager().getProductLandingPage().validateColumnsNamesInProductLandingPage();
	}

	@And("^the user search with Product Name (.+) in search bar in product landing page and click on Enter$")
	public void the_user_search_with_product_name_product_name_in_search_bar_in_product_landing_page_and_click_on_enter(String ProductName) {
		try {
			TestContext.getPageObjectManager().getProductLandingPage().clickOnSearchIcon();
			TestContext.getPageObjectManager().getProductLandingPage().searchProductInSearchBar(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while searching the Nroduct Name"+e.getMessage());
		}
	}
	
	@And("^the user click on (.+) Product Name in table$")
	public void the_user_click_on_product_name_product_name_in_table(String ProductName) {
		try {
			TestContext.getPageObjectManager().getProductLandingPage().clickOnRequiredProductNameInProductLandingPage(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Product Name"+e.getMessage());
		}
	}
	
	@And("the user should navigate to product landing page title {string}")
	public void the_user_should_navigate_to_product_landing_page_title(String ExProductLandingTitle) throws InterruptedException {
		String ActualProductLandingTitle =TestContext.getPageObjectManager().getProductLandingPage().ValidateLandingPage(ExProductLandingTitle);
		if(ActualProductLandingTitle.equals(ExProductLandingTitle)) {
			System.out.println(
			        "PASS: Expected = " + ExProductLandingTitle + ", Actual = " + ActualProductLandingTitle);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductLandingTitle + ", Actual = " + ActualProductLandingTitle);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductLandingTitle + ", Actual: " + ActualProductLandingTitle);
		}
	}
	

//	@And("user should view Name {string} label in product landing page")
//	public void user_should_view_name_label_in_product_landing_page(String Name) {
//
//		TestContext.getPageObjectManager().getProductLandingPage().validateNameLabel(Name);
//	}

}

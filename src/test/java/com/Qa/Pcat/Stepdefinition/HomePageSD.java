package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSD {
	TestContextSetup TestContext;

	public HomePageSD(TestContextSetup TestContext) {
		this.TestContext = TestContext;
	}

	@When("the User should navigate to home page")
	public void the_user_should_navigate_to_home_page(String ExProductCatalogHomePage) throws InterruptedException {
		String ActualProductCatalogHomePage=TestContext.getPageObjectManager().getHomePage().HomePageValidation();
		if(ActualProductCatalogHomePage.equals(ExProductCatalogHomePage)) {
			System.out.println(
			        "PASS: Expected = " + ExProductCatalogHomePage + ", Actual = " + ActualProductCatalogHomePage);
		}
		else
		{
			 System.out.println(
				        "FAIL: Expected = " + ExProductCatalogHomePage + ", Actual = " + ActualProductCatalogHomePage);
		    TestContext.softAssert.fail(
				        "Mismatch → Expected: " + ExProductCatalogHomePage + ", Actual: " + ActualProductCatalogHomePage);
		}  
	}
	
	@And("the User click on + icon")
	public void the_user_click_on_icon() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnCreatePlusIcon();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on + icon"+e.getMessage());
			throw e;
		}
	}

	@And("the user clicks on the logout icon")
	public void the_user_clicks_on_the_logout_icon() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().logoutAction();
			//TestContext.testbase.TakeScreenshot("user clicked on logout icon", "logoutIcon");
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while performing logout"+e.getMessage());
			throw e;
		}
	}

	@And("the user click on segments folder from left navigation bar")
	public void the_user_click_on_segments_folder_from_left_navigation_bar() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnCreateSegment();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking the Segment Folder"+e.getMessage());
			throw e;
		}
	}
	@And("the user click on Products folder from left navigation bar")
	public void the_user_click_on_products_folder_from_left_navigation_bar() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnProductFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking on Product Folder"+e.getMessage());
			throw e;
		}
	}
	@And("the user click on Promotions folder from left navigation bar")
	public void the_user_click_on_promotions_folder_from_left_navigation_bar() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnPromotionFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Clicking on Promotion Folder"+e.getMessage());
			throw e;
		}
	}

	@And("the user expand the navigation button")
	public void the_user_expand_the_navigation_button() throws Exception {
		
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnExpandNavigationIcon();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while expanding the navigation button"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on Create Segment in Home page")
	public void the_user_click_on_create_segment_in_home_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickonSegmentFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking Create Segment "+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on Create Product in Home Page")
	public void the_user_click_on_create_product_in_home_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnCreateProduct();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking Create Product"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on Create Promotion in Home Page")
	public void the_user_click_on_create_promotion_in_home_page() throws Exception {
		
		try {
			TestContext.getPageObjectManager().getHomePage().clickOnCreatePromotion();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking Create Promotion"+e.getMessage());
			throw e;
		}
	}
	

}

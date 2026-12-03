package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class DeleteProduct {

	TestContextSetup TestContext;
	public DeleteProduct(TestContextSetup TestContext) {
		this.TestContext = TestContext;
	}
	
	@And("the user click on ProductFolder")
	public void the_user_click_on_product_folder() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteProduct().ClickonProductsFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while on Product Folder"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should see {string} Delete Product")
	public void the_user_should_see_delete_product(String ExDeleteProductLabel) throws InterruptedException {
	    String ActualDeleteProductLabel= TestContext.getPageObjectManager().getDeleteProduct().ValidateDeleteProductLabel();
	    if(ActualDeleteProductLabel.equals(ExDeleteProductLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExDeleteProductLabel + ", Actual = " + ActualDeleteProductLabel);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExDeleteProductLabel + ", Actual = " + ActualDeleteProductLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDeleteProductLabel + ", Actual: " + ActualDeleteProductLabel);
		}
	}
	
	@And("the user should see {string} befor delete product")
	public void the_user_should_see_befor_delete_product(String ExConfirmationProductDelete) throws InterruptedException {
	    String ActualConfirmationProductDelete=TestContext.getPageObjectManager().getDeleteProduct().ValidateProductConfirmonDelete();
	    if(ActualConfirmationProductDelete.equals(ExConfirmationProductDelete)) {
	    	System.out.println(
			        "PASS: Expected = " + ExConfirmationProductDelete + ", Actual = " + ActualConfirmationProductDelete);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExConfirmationProductDelete + ", Actual = " + ActualConfirmationProductDelete);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExConfirmationProductDelete + ", Actual: " + ActualConfirmationProductDelete);
		}
	}
	
	@And("the user click on Submit button to delete product")
	public void the_user_click_on_submit_button_to_delete_product() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeleteProduct().ClickonSubmitButtonforDelete();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Submit to delete Product"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user search with ProductName (.+) in search bar in Product landing page$")
	public void the_user_search_with_product_name_product_name_in_search_bar_in_product_landing_page(String ProductName) {
		try {
			TestContext.getPageObjectManager().getDeleteProduct().clickOnSearchIcon();
			TestContext.getPageObjectManager().getDeleteProduct().searchProductInSearchBar( ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while searching Product"+e.getMessage());
		}
	}
	
	@And("^the user click on (.+) ProductName in table$")
	public void the_user_click_on_product_name_product_name_in_table(String ProductName) {
		try {
			TestContext.getPageObjectManager().getDeleteProduct().clickOnRequiredProductNameInProductLandingPage(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on the Product"+e.getMessage());
		}
	}
	
	@And("the user click Delete button for Product")
	public void the_user_click_delete_button_for_product() {
		try {
			TestContext.getPageObjectManager().getDeleteProduct().ClickonDeleteProductButton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Delete Product button"+e.getMessage());
		}
	}
}

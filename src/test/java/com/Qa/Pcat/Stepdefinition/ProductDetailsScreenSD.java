package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
public class ProductDetailsScreenSD {
	TestContextSetup TestContext;
	public ProductDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	
	@And("the user should navigate to {string} Product details screen")
	public void the_user_should_navigate_to_product_details_screen(String ExpectedProductDetails) throws InterruptedException {
		String ActualProductDetails=TestContext.getPageObjectManager().getProductDetailsPage().validateProdDetailsHeading();
		if(ActualProductDetails.equals(ExpectedProductDetails)) {
			System.out.println(
			        "PASS: Expected = " + ExpectedProductDetails + ", Actual = " + ActualProductDetails);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExpectedProductDetails + ", Actual = " + ActualProductDetails);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExpectedProductDetails + ", Actual: " + ActualProductDetails);
		}
	}
	
	@And("the user select the All companies checkbox in Product details screen")
	public void the_user_select_the_all_companies_checkbox_in_product_details_screen() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnallCompaniesCheckBox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Companies"+e.getMessage());
			throw e;
		}
	}
	@And("the user select the All Service Type Classes checkbox in Product details screen")
	public void the_user_select_the_all_service_type_classes_checkbox_in_product_details_screen() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnAllserviceTypeClassesCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Service Type Class"+e.getMessage());
			throw e;
		}
	}
	@And("the user select the All Customer Interaction Type checkbox in product details screen")
	public void the_user_select_the_all_customer_interaction_type_checkbox_in_product_details_screen() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickAllCustomerInteractionTypeCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting All Customer Interaction Type "+e.getMessage());
			throw e;
		}
	    
	}
	@And("the user select the Standalone Product checkbox in product details page")
	public void the_user_select_the_standalone_product_checkbox_in_product_details_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().clickOnstandaloneProductCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Standalone"+e.getMessage());
			throw e;
		}
	    
	}
	@And("^the user enter Product Short Description (.+) in product details screen$")
	public void the_user_enter_product_short_description_example_description_in_product_details_screen(String ProductShortDescription) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().EnterproductShortTermDesData(ProductShortDescription);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Product Short Description"+e.getMessage());
		}
	}
	@And("^the user enter Product Name (.+) in product details screen$")
	public void the_user_enter_product_name_product_auto_in_product_details_screen(String ProductName) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().productName(ProductName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Entering Product Name"+e.getMessage());
			throw e;
		}
	    
	}
	@And("^the user enter Product Category (.+) in product details screen$")
	public void the_user_enter_product_category_internet_in_product_details_screen(String ProductCategory) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().selectProductCategory(ProductCategory);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while selecting Product Category "+e.getMessage());
		}
	}
	@And("^the user enter Product Description (.+) in product details screen$")
	public void the_user_enter_product_description_test_product_in_product_details_screen(String ProductDescription) throws Exception{
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterProdutDescription(ProductDescription);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Product Description "+e.getMessage());
		}
	}
	@And("^the user enter Min Network Speed (.+) in product details screen$")
	public void the_user_enter_min_network_speed_in_product_details_screen(String MinNetwork) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterMinNetworkSpeed(MinNetwork);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Min Network "+e.getMessage());
			throw e;
		}
	    
	}
	@And("^the user enter Legacy ID (.+) in product details screen$")
	public void the_user_enter_legacy_id_legacy123_in_product_details_screen(String LegacyID) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterLegacyID(LegacyID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Legacy ID"+e.getMessage());
			throw e;
		}
	}

	@And("^the user enter Partner ID (.+) in product details screen$")
	public void the_user_enter_partner_id_partner123_in_product_details_screen(String PartnerID) throws Exception {
		try {
			TestContext.getPageObjectManager().getProductDetailsPage().enterPartnerID(PartnerID);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering Partner ID"+e.getMessage());
			throw e;
		}
	}
	
	
	//Error Validation
	
	@And("the user should encounter an warning message {string} for ProductShortDescription")
	public void the_user_should_encounter_an_warning_message_for_product_short_description(String ExProductShortDescriptionError) throws InterruptedException {
	    String ActualProductShortDescriptionError= TestContext.getPageObjectManager().getProductDetailsPage().ValidateProductShortDescriptionError().replaceAll("\\s+", " ").trim();
	    if(ActualProductShortDescriptionError.equals(ExProductShortDescriptionError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductShortDescriptionError + ", Actual = " + ActualProductShortDescriptionError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductShortDescriptionError + ", Actual = " + ActualProductShortDescriptionError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductShortDescriptionError + ", Actual: " + ActualProductShortDescriptionError);
		}
	}

	@And("the user should encounter an warning message {string} for ProductName")
	public void the_user_should_encounter_an_warning_message_for_product_name(String ExProductNameError) throws InterruptedException {
	    String ActualProductNameError=TestContext.getPageObjectManager().getProductDetailsPage().ValidateProductNameError().replaceAll("\\s+", " ").trim();
	    if(ActualProductNameError.equals(ExProductNameError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductNameError + ", Actual = " + ActualProductNameError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductNameError + ", Actual = " + ActualProductNameError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductNameError + ", Actual: " + ActualProductNameError);
		}
	}
	
	@And("the user should encounter an warning message {string} for ProductCategory")
	public void the_user_should_encounter_an_warning_message_for_product_category(String ExProductCategoryError) throws InterruptedException {
	    String ActualProductCategoryError= TestContext.getPageObjectManager().getProductDetailsPage().ValidateProductCatogaryError().replaceAll("\\s+", " ").trim();
	    if(ActualProductCategoryError.equals(ExProductCategoryError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductCategoryError + ", Actual = " + ActualProductCategoryError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductCategoryError + ", Actual = " + ActualProductCategoryError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductCategoryError + ", Actual: " + ActualProductCategoryError);
		}
	}
	
	@And("the user should encounter an warning message {string} for ProductDescription")
	public void the_user_should_encounter_an_warning_message_for_product_description(String ExProductDescriptionError) throws InterruptedException {
	    String ActualProductDescriptionError=TestContext.getPageObjectManager().getProductDetailsPage().ValidateProductDescriptionError().replaceAll("\\s+", " ").trim();
	    if(ActualProductDescriptionError.equals(ExProductDescriptionError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductDescriptionError + ", Actual = " + ActualProductDescriptionError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductDescriptionError + ", Actual = " + ActualProductDescriptionError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductDescriptionError + ", Actual: " + ActualProductDescriptionError);
		}
	}
	
	@And("the user should encounter an warning message {string} for Product Legacy")
	public void the_user_should_encounter_an_warning_message_for_product_legacy(String ExProductLegacyError) throws InterruptedException {
	    String ActualProductLegacyError=TestContext.getPageObjectManager().getProductDetailsPage().ValidateProductLegacyIDError().replaceAll("\\s+", " ").trim();
	    if(ActualProductLegacyError.equals(ExProductLegacyError)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductLegacyError + ", Actual = " + ActualProductLegacyError);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductLegacyError + ", Actual = " + ActualProductLegacyError);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductLegacyError + ", Actual: " + ActualProductLegacyError);
		}
	}
	
}
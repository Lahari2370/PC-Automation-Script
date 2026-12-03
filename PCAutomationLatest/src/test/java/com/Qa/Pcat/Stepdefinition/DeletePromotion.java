package com.Qa.Pcat.Stepdefinition;

import org.openqa.selenium.By;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class DeletePromotion {
	TestContextSetup TestContext;

	public DeletePromotion(TestContextSetup TestContext) {
		this.TestContext = TestContext;
	}
	
	@And("the user click on PromotionFolder")
	public void the_user_click_on_promotion_folder() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeletePromotion().ClickonPromotionsFolder();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on PromotionFolder"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user should see {string} Delete Promotion")
	public void the_user_should_see_delete_promotion(String ExDeletePromotionLabel) throws InterruptedException {
	    String ActualDeletePromotionLabel = TestContext.getPageObjectManager().getDeletePromotion().validateDeletePromotionLabel();
	    if(ActualDeletePromotionLabel.equals(ExDeletePromotionLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExDeletePromotionLabel + ", Actual = " + ActualDeletePromotionLabel);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExDeletePromotionLabel + ", Actual = " + ActualDeletePromotionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDeletePromotionLabel + ", Actual: " + ActualDeletePromotionLabel);
		}
	}		
	
	@And("the user should see {string} befor delete promotion")
	public void the_user_should_see_befor_delete_promotion(String ExConfirmationDeletePromotion) throws InterruptedException {
	    String ActualConfirmationDeletePromotion= TestContext.getPageObjectManager().getDeletePromotion().validatePromotionConfirmonDelete();
	    if(ActualConfirmationDeletePromotion.equals(ExConfirmationDeletePromotion)) {
	    	System.out.println(
			        "PASS: Expected = " + ExConfirmationDeletePromotion + ", Actual = " + ActualConfirmationDeletePromotion);
	    }else {
			System.out.println(
			        "FAIL: Expected = " + ExConfirmationDeletePromotion + ", Actual = " + ActualConfirmationDeletePromotion);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExConfirmationDeletePromotion + ", Actual: " + ActualConfirmationDeletePromotion);
		}
	}
	
	@And("the user click on Submit button to delete promotion")
	public void the_user_click_on_submit_button_to_delete_promotion() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeletePromotion().ClickonSubmitButtonforDelete();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on submit for Promotion Delete"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user search with PromotionName (.+) in search bar in Promotion landing page$")
	public void the_user_search_with_promotion_name_promotion_qa_auto_in_search_bar_in_promotion_landing_page(String PromotionName) throws Exception {
		try {
			TestContext.getPageObjectManager().getDeletePromotion().clickonSearchIcon();
			TestContext.getPageObjectManager().getDeletePromotion().searchwithPromotionName(PromotionName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while entering the Promotion Name"+e.getMessage());
			throw e;
		}
	}
	
	@And("^the user click on (.+) PromotionName in table$")
	public void the_user_click_on_promotion_qa_auto_promotion_name_in_table(String PromotionName) throws Exception {
		try {
			TestContext.getPageObjectManager().getDeletePromotion().clickOnRequiredPromotionInTable(PromotionName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking the Promotion Name"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click Delete button for Promotion")
	public void the_user_click_delete_button_for_promotion() throws Exception {
		try {
			TestContext.getPageObjectManager().getDeletePromotion().ClickonDeletePromotionButtton();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Delete Promotion"+e.getMessage());
			throw e;
		}
	}
}

package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductRelatedProductsScreenSD {
	TestContextSetup TestContext;
	public ProductRelatedProductsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user  should Navigate to {string} Related Products section label")
	public void the_user_should_navigate_to_related_products_section_label(String ExRelatedProductSectionLabel) throws InterruptedException {
		String ActualRelatedProductSectionLabel=TestContext.getPageObjectManager().getProductRelatedPage().relatedProductSectionLabelValidation();
		if(ActualRelatedProductSectionLabel.equals(ExRelatedProductSectionLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExRelatedProductSectionLabel + ", Actual = " + ActualRelatedProductSectionLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRelatedProductSectionLabel + ", Actual = " + ActualRelatedProductSectionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelatedProductSectionLabel + ", Actual: " + ActualRelatedProductSectionLabel);
		}
	}

	@And("the user should see {string} Offer With Products sub-section in Related Products section label")
	public void the_user_should_see_offer_with_products_sub_section_in_related_products_section_label(String ExOfferWithProductsLabel) throws InterruptedException {
		  String ActualOfferWithProductsLabel=TestContext.getPageObjectManager().getProductRelatedPage().offerWithProductsLabelValidation();
		  if(ActualOfferWithProductsLabel.equals(ExOfferWithProductsLabel)) {
			  System.out.println(
				        "PASS: Expected = " + ExOfferWithProductsLabel + ", Actual = " + ActualOfferWithProductsLabel);
		  }
		  else {
				System.out.println(
				        "FAIL: Expected = " + ExOfferWithProductsLabel + ", Actual = " + ActualOfferWithProductsLabel);
		    TestContext.softAssert.fail(
				        "Mismatch → Expected: " + ExOfferWithProductsLabel + ", Actual: " + ActualOfferWithProductsLabel);
			}
	}

	@And("the user should see {string} Product in Related Products section label")
	public void the_user_should_see_product_in_related_products_section_label(String ExProductsLabel) throws InterruptedException {
		String ActualProductsLabel=TestContext.getPageObjectManager().getProductRelatedPage().ProductsLabelValidation();
		if(ActualProductsLabel.equals(ExProductsLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExProductsLabel + ", Actual = " + ActualProductsLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductsLabel + ", Actual = " + ActualProductsLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductsLabel + ", Actual: " + ActualProductsLabel);
		}
	}

	@And("the user should see {string} Relationship in Related Products section label")
	public void the_user_should_see_relationship_in_related_products_section_label(String ExRelationshipLabel) throws InterruptedException {
		String ActualRelationshipLabel=TestContext.getPageObjectManager().getProductRelatedPage().relationshipLabelValidation();
		if(ActualRelationshipLabel.equals(ExRelationshipLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExRelationshipLabel + ", Actual = " + ActualRelationshipLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRelationshipLabel + ", Actual = " + ActualRelationshipLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelationshipLabel + ", Actual: " + ActualRelationshipLabel);
		}
	}

	@And("the user should see {string} Add button in Related Products section")
	public void the_user_should_see_add_button_in_related_products_section(String ExAddButton) throws InterruptedException {
		String ActualAddButton= TestContext.getPageObjectManager().getProductRelatedPage().addButton_RelatedProductsLabelValidation();
		if(ActualAddButton.equals(ExAddButton)) {
			System.out.println(
			        "PASS: Expected = " + ExAddButton + ", Actual = " + ActualAddButton);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAddButton + ", Actual = " + ActualAddButton);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAddButton + ", Actual: " + ActualAddButton);
		}
	}
	
	@And("the user should see {string} Feature Disclaimer")
	public void the_user_should_see_feature_disclaimer(String ExFeatureDisclaimer) throws InterruptedException {
		String ActualFeatureDisclaimer= TestContext.getPageObjectManager().getProductRelatedPage().FeatureDisclaimerLabelValidation();
		if(ActualFeatureDisclaimer.equals(ExFeatureDisclaimer)) {
			System.out.println(
			        "PASS: Expected = " + ExFeatureDisclaimer + ", Actual = " + ActualFeatureDisclaimer);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFeatureDisclaimer + ", Actual = " + ActualFeatureDisclaimer);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFeatureDisclaimer + ", Actual: " + ActualFeatureDisclaimer);
		}
	}
	
	@And("the user should see {string} Promo Banner Text")
	public void the_user_should_see_promo_banner_text(String ExPromoBannerTextsLabel) throws InterruptedException {
	    String ActualPromoBannerTextsLabel= TestContext.getPageObjectManager().getProductRelatedPage().PromoBannerTextsLabelValidation();
	    if(ActualPromoBannerTextsLabel.equals(ExPromoBannerTextsLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExPromoBannerTextsLabel + ", Actual = " + ActualPromoBannerTextsLabel);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExPromoBannerTextsLabel + ", Actual = " + ActualPromoBannerTextsLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromoBannerTextsLabel + ", Actual: " + ActualPromoBannerTextsLabel);
		}
	}
	
	@And("the user should see {string} Highlighted Value Adds")
	public void the_user_should_see_highlighted_value_adds(String ExHighlightedValueAddsLabel) throws InterruptedException {
		 String ActualHighlightedValueAddsLabel= TestContext.getPageObjectManager().getProductRelatedPage().HighlightedValueAddsLabelValidation();
		 if(ActualHighlightedValueAddsLabel.equals(ExHighlightedValueAddsLabel)) {
			 System.out.println(
				        "PASS: Expected = " + ExHighlightedValueAddsLabel + ", Actual = " + ActualHighlightedValueAddsLabel);
		 }
		 else {
				System.out.println(
				        "FAIL: Expected = " + ExHighlightedValueAddsLabel + ", Actual = " + ActualHighlightedValueAddsLabel);
		    TestContext.softAssert.fail(
				        "Mismatch → Expected: " + ExHighlightedValueAddsLabel + ", Actual: " + ActualHighlightedValueAddsLabel);
			}
	}
	
	@And("the user should see {string} Price Disclaimer")
	public void the_user_should_see_price_disclaimer(String ExPriceDisclaimerLabel) throws InterruptedException {
		 String ActualPriceDisclaimerLabel= TestContext.getPageObjectManager().getProductRelatedPage().PriceDisclaimerLabelValidation();
		 if(ActualPriceDisclaimerLabel.equals(ExPriceDisclaimerLabel)) {
			 System.out.println(
				        "PASS: Expected = " + ExPriceDisclaimerLabel + ", Actual = " + ActualPriceDisclaimerLabel);
		 }
		 else {
				System.out.println(
				        "FAIL: Expected = " + ExPriceDisclaimerLabel + ", Actual = " + ActualPriceDisclaimerLabel);
		    TestContext.softAssert.fail(
				        "Mismatch → Expected: " + ExPriceDisclaimerLabel + ", Actual: " + ActualPriceDisclaimerLabel);
			}
	}
	
	@And("the user should Navigate to {string} Related Products section label Details")
	public void the_user_should_navigate_to_related_products_section_label_details(String ExRelatedProductssectionlabel) throws InterruptedException {
	    String ActualRelatedProductssectionlabel=TestContext.getPageObjectManager().getProductRelatedPage().RelatedProductsSectionDetailsLabelValidation();
	    if(ActualRelatedProductssectionlabel.equals(ExRelatedProductssectionlabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExRelatedProductssectionlabel + ", Actual = " + ActualRelatedProductssectionlabel);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExRelatedProductssectionlabel + ", Actual = " + ActualRelatedProductssectionlabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelatedProductssectionlabel + ", Actual: " + ActualRelatedProductssectionlabel);
		}
	}

}

package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductRelatedProductsScreenSD {
	TestContextSetup TestContext;
	public ProductRelatedProductsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	@And("I should Navigate to {string} Related Products section under define Product stage")
	public void i_should_navigate_to_related_products_section_under_define_product_stage(String string) {
		TestContext.getPageObjectManager().getProductRelatedPage().relatedProductSectionLabelValidation(string);
	}
	@And("I should see {string} Offer With Products sub-section in Related Products section under define Product stage")
	public void i_should_see_offer_with_products_sub_section_in_related_products_section_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductRelatedPage().offferWithProductsLabelValidation(string);
	}
	@And("I should see {string} Product in Related Products section under define Product stage")
	public void i_should_see_product_in_related_products_section_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductRelatedPage().ProductColumnLabelValidation(string);
	}
	@And("I should see {string} Relationship in Related Products section under define Product stage")
	public void i_should_see_relationship_in_related_products_section_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductRelatedPage().relationshipLabelValidation(string);
	}
	@And("I should see {string} Add button in Related Products section under define Product stage")
	public void i_should_see_add_button_in_related_products_section_under_define_product_stage(String string) {
	    TestContext.getPageObjectManager().getProductRelatedPage().addButton_RelatedProductsLabelValidation(string);
	}
	@And("I Click on Previous")
	public void i_click_on_previous() {
	  TestContext.getPageObjectManager().getProductRelatedPage().clickOnPrevious();
	}

}

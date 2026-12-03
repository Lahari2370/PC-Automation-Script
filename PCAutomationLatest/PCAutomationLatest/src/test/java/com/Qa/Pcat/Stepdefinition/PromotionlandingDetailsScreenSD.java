package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionlandingDetailsScreenSD {
	TestContextSetup TestContext;
	public PromotionlandingDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to Promotion details {string} screen in Promotion landing page")
	public void the_user_should_navigate_to_promotion_details_screen_in_promotion_landing_page(String ExDetailsLabel) throws InterruptedException {
		String ActualDetailsLabel=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDetailsScreen();
		if(ActualDetailsLabel.equals(ExDetailsLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExDetailsLabel + ", Actual = " + ActualDetailsLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDetailsLabel + ", Actual = " + ActualDetailsLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDetailsLabel + ", Actual: " + ActualDetailsLabel);
		}
	}

	@And("the user should view Promotion Details {string} section Label in Promotion landing page")
	public void the_user_should_view_promotion_details_section_label_in_promotion_landing_page(String ExPromotionDetails) throws InterruptedException {
		String ActualPromotionDetails=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionDetailsSectionLabel();
		if(ActualPromotionDetails.equals(ExPromotionDetails)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionDetails + ", Actual = " + ActualPromotionDetails);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionDetails + ", Actual = " + ActualPromotionDetails);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionDetails + ", Actual: " + ActualPromotionDetails);
		}
	}

	@And("the user should view Promotion Name {string} label in Promotion landing page")
	public void the_user_should_view_promotion_name_label_in_promotion_landing_page(String ExPromotionName) throws InterruptedException {
		String ActaulPromotionName =TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionNameLabel();
		if(ActaulPromotionName.equals(ExPromotionName)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionName + ", Actual = " + ActaulPromotionName);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionName + ", Actual = " + ActaulPromotionName);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionName + ", Actual: " + ActaulPromotionName);
		}
	}
	
	@And("the user should view Promotion Short Description {string} label in Promotion landing page")
	public void the_user_should_view_promotion_short_description_label_in_promotion_landing_page(String ExPromoShortDescription) throws InterruptedException {
		String ActualPromoShortDescription=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionShortDescriptionLable();
		if(ActualPromoShortDescription.equals(ExPromoShortDescription)) {
			System.out.println(
			        "PASS: Expected = " + ExPromoShortDescription + ", Actual = " + ActualPromoShortDescription);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromoShortDescription + ", Actual = " + ActualPromoShortDescription);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromoShortDescription + ", Actual: " + ActualPromoShortDescription);
		}
	}

	@And("the user should view Promotion ID {string} label in Promotion landing page")
	public void the_user_should_view_promotion_id_label_in_promotion_landing_page(String ExPromotionID) throws InterruptedException {
		String ActualPromotionID=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionIDLabel();
		if(ActualPromotionID.equals(ExPromotionID)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionID + ", Actual = " + ActualPromotionID);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionID + ", Actual = " + ActualPromotionID);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionID + ", Actual: " + ActualPromotionID);
		}
	}

	@And("the user should view All Companies {string} label in Promotion landing page")
	public void the_user_should_view_all_companies_label_in_promotion_landing_page(String ExAllCompaniesLabel) throws InterruptedException {
		String ActualAllCompaniesLabel=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllCompaniesLabel();
		if(ActualAllCompaniesLabel.equals(ExAllCompaniesLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExAllCompaniesLabel + ", Actual = " + ActualAllCompaniesLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllCompaniesLabel + ", Actual = " + ActualAllCompaniesLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllCompaniesLabel + ", Actual: " + ActualAllCompaniesLabel);
		}
	}

	@And("the user should view Company {string} label in Promotion landing page")
	public void the_user_should_view_company_label_in_promotion_landing_page(String ExCompany) throws InterruptedException {
		String ActualCompany=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateCompanyLabel();
		if(ActualCompany.equals(ExCompany)) {
			System.out.println(
			        "PASS: Expected = " + ExCompany + ", Actual = " + ActualCompany);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCompany + ", Actual = " + ActualCompany);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCompany + ", Actual: " + ActualCompany);
		}
	}

	@And("the user should view All Service Type Classes {string} label in Promotion landing page")
	public void the_user_should_view_all_service_type_classes_label_in_promotion_landing_page(String ExAllServiceClassType) throws InterruptedException {
		String ActualAllServiceClassType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllServiceTypeClassLabel();
		if(ActualAllServiceClassType.equals(ExAllServiceClassType)) {
			System.out.println(
			        "PASS: Expected = " + ExAllServiceClassType + ", Actual = " + ActualAllServiceClassType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllServiceClassType + ", Actual = " + ActualAllServiceClassType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllServiceClassType + ", Actual: " + ActualAllServiceClassType);
		}
	}

	@And("the user should view Service Type Class {string} label in Promotion landing page")
	public void the_user_should_view_service_type_class_label_in_promotion_landing_page(String ExServiceTypeClass) throws InterruptedException {
		String	ActualServiceTypeClass=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateServiceTypeClassLabel();
		if(ActualServiceTypeClass.equals(ExServiceTypeClass)) {
			System.out.println(
			        "PASS: Expected = " + ExServiceTypeClass + ", Actual = " + ActualServiceTypeClass);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExServiceTypeClass + ", Actual = " + ActualServiceTypeClass);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExServiceTypeClass + ", Actual: " + ActualServiceTypeClass);
		}
	}
	
	@And("the user should view All Customer Interaction Type {string} label in Promotion landing page")
	public void the_user_should_view_all_customer_interaction_type_label_in_promotion_landing_page(String ExAllCustomerInteractionType) throws InterruptedException {
		String ActualAllCustomerInteractionType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllCustomerInteractionTypeLabel();
		if(ActualAllCustomerInteractionType.equals(ExAllCustomerInteractionType)) {
			System.out.println(
			        "PASS: Expected = " + ExAllCustomerInteractionType + ", Actual = " + ActualAllCustomerInteractionType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllCustomerInteractionType + ", Actual = " + ActualAllCustomerInteractionType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllCustomerInteractionType + ", Actual: " + ActualAllCustomerInteractionType);
		}
	}

	@And("the user should view Customer Interaction Type {string} label in Promotion landing page")
	public void the_user_should_view_customer_interaction_type_label_in_promotion_landing_page(String ExCustomerInteractionType) throws InterruptedException {
		String ActualCustomerInteractionType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateCustomerInteractionTypeLabel();
		if(ActualCustomerInteractionType.equals(ExCustomerInteractionType)) {
			System.out.println(
			        "PASS: Expected = " + ExCustomerInteractionType + ", Actual = " + ActualCustomerInteractionType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCustomerInteractionType + ", Actual = " + ActualCustomerInteractionType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCustomerInteractionType + ", Actual: " + ActualCustomerInteractionType);
		}
	}

	@And("the user should view Product Type {string} label in Promotion landing page")
	public void the_user_should_view_product_type_label_in_promotion_landing_page(String ExProductType) throws InterruptedException {
		String ActualProductType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateProductTypeLabel();
		if(ActualProductType.equals(ExProductType)) {
			System.out.println(
			        "PASS: Expected = " + ExProductType + ", Actual = " + ActualProductType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductType + ", Actual = " + ActualProductType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductType + ", Actual: " + ActualProductType);
		}
	}

	@And("the user should view Display Priority {string} label in Promotion landing page")
	public void the_user_should_view_display_priority_label_in_promotion_landing_page(String ExDisplayPriority) throws InterruptedException {
		String ActualDisplayPriority=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDisplayPriorityLabel();
		if(ActualDisplayPriority.equals(ExDisplayPriority)) {
			System.out.println(
			        "PASS: Expected = " + ExDisplayPriority + ", Actual = " + ActualDisplayPriority);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDisplayPriority + ", Actual = " + ActualDisplayPriority);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDisplayPriority + ", Actual: " + ActualDisplayPriority);
		}
	}

	@And("the user should view Cart Priority {string} label in Promotion landing page")
	public void the_user_should_view_cart_priority_label_in_promotion_landing_page(String ExCartPriority) throws InterruptedException {
		String ActualCartPriority=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateCartPriorityLabel();
		if(ActualCartPriority.equals(ExCartPriority)) {
			System.out.println(
			        "PASS: Expected = " + ExCartPriority + ", Actual = " + ActualCartPriority);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCartPriority + ", Actual = " + ActualCartPriority);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCartPriority + ", Actual: " + ActualCartPriority);
		}
	}

	@And("the user should view Release {string} label in Promotion landing page")
	public void the_user_should_view_release_label_in_promotion_landing_page(String ExRelease) throws InterruptedException {
		String ActualRelease=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateReleaseLabel();
		if(ActualRelease.equals(ExRelease)) {
			System.out.println(
			        "PASS: Expected = " + ExRelease + ", Actual = " + ActualRelease);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRelease + ", Actual = " + ActualRelease);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelease + ", Actual: " + ActualRelease);
		}
	}

	@And("the user should view Miscellaneous Offer {string} section label in Promotion landing page")
	public void the_user_should_view_miscellaneous_offer_section_label_in_promotion_landing_page(String ExMiscellaneousOffer) throws InterruptedException {
		String ActualMiscellaneousOffer=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateMiscellenousLabel();
		if(ActualMiscellaneousOffer.equals(ExMiscellaneousOffer)) {
			System.out.println(
			        "PASS: Expected = " + ExMiscellaneousOffer + ", Actual = " + ActualMiscellaneousOffer);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMiscellaneousOffer + ", Actual = " + ActualMiscellaneousOffer);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMiscellaneousOffer + ", Actual: " + ActualMiscellaneousOffer);
		}
	}

	@And("the user should view Offer {string} label in Promotion landing page")
	public void the_user_should_view_offer_label_in_promotion_landing_page(String ExOffer) throws InterruptedException {
		String ActualOffer=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateOfferLabel();
		if(ActualOffer.equals(ExOffer)) {
			System.out.println(
			        "PASS: Expected = " + ExOffer + ", Actual = " + ActualOffer);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExOffer + ", Actual = " + ActualOffer);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExOffer + ", Actual: " + ActualOffer);
		}
	}

	@And("the user should view Value {string} label in Promotion landing page")
	public void the_user_should_view_value_label_in_promotion_landing_page(String ExValue) throws InterruptedException {
		String ActualValue=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateValueLabel();
		if(ActualValue.equals(ExValue)) {
			System.out.println(
			        "PASS: Expected = " + ExValue + ", Actual = " + ActualValue);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExValue + ", Actual = " + ActualValue);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExValue + ", Actual: " + ActualValue);
		}
	}

	@And("the user should view Promotion Type {string} label in Promotion landing page")
	public void the_user_should_view_promotion_type_label_in_promotion_landing_page(String ExPromotionType) throws InterruptedException {
		String ActualPromotionType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionTypeLabel();
		if(ActualPromotionType.equals(ExPromotionType)) {
			System.out.println(
			        "PASS: Expected = " + ExPromotionType + ", Actual = " + ActualPromotionType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionType + ", Actual = " + ActualPromotionType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionType + ", Actual: " + ActualPromotionType);
		}
	}

	@And("the user should view Is Term Promotion {string} label in Promotion landing page")
	public void the_user_should_view_is_term_promotion_label_in_promotion_landing_page(String ExTermPromotion) throws InterruptedException {
		String ActualTermPromotion=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateIsTermPromotionLabel();
		if(ActualTermPromotion.equals(ExTermPromotion)) {
			System.out.println(
			        "PASS: Expected = " + ExTermPromotion + ", Actual = " + ActualTermPromotion);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExTermPromotion + ", Actual = " + ActualTermPromotion);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExTermPromotion + ", Actual: " + ActualTermPromotion);
		}
	}

	@And("the user should view Discount Calculation {string} label in Promotion landing page")
	public void the_user_should_view_discount_calculation_label_in_promotion_landing_page(String ExDiscountCalculation) throws InterruptedException {
		String ActualDiscountCalculation=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDiscountCalculationLabel();
		if(ActualDiscountCalculation.equals(ExDiscountCalculation)) {
			System.out.println(
			        "PASS: Expected = " + ExDiscountCalculation + ", Actual = " + ActualDiscountCalculation);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDiscountCalculation + ", Actual = " + ActualDiscountCalculation);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDiscountCalculation + ", Actual: " + ActualDiscountCalculation);
		}
	}

	@And("the user should view Discount {string} label in Promotion landing page")
	public void the_user_should_view_discount_label_in_promotion_landing_page(String ExDiscount) throws InterruptedException {
		String ActualDiscount=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDiscountLabel();
		if(ActualDiscount.equals(ExDiscount)) {
			System.out.println(
			        "PASS: Expected = " + ExDiscount + ", Actual = " + ActualDiscount);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDiscount + ", Actual = " + ActualDiscount);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDiscount + ", Actual: " + ActualDiscount);
		}
	}

	@And("the user should view Description {string} label in Promotion landing page")
	public void the_user_should_view_description_label_in_promotion_landing_page(String ExDescription) throws InterruptedException {
		String ActualDescription=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDescriptionLabel();
		if(ActualDescription.equals(ExDescription)) {
			System.out.println(
			        "PASS: Expected = " + ExDescription + ", Actual = " + ActualDescription);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDescription + ", Actual = " + ActualDescription);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDescription + ", Actual: " + ActualDescription);
		}
	}

	@And("the user should view Start Date {string} label in Promotion landing page")
	public void the_user_should_view_start_date_label_in_promotion_landing_page(String ExStartDate) throws InterruptedException {
		String ActualStartDate=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateStartDateLabel();
		if(ActualStartDate.equals(ExStartDate)) {
			System.out.println(
			        "PASS: Expected = " + ExStartDate + ", Actual = " + ActualStartDate);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExStartDate + ", Actual = " + ActualStartDate);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExStartDate + ", Actual: " + ActualStartDate);
		}
	}

	@And("the user should view End Date {string} label in Promotion landing page")
	public void the_user_should_view_end_date_label_in_promotion_landing_page(String ExEndDate) throws InterruptedException {
		String ActualEndDate=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateEndDateLabel();
		if(ActualEndDate.equals(ExEndDate)) {
			System.out.println(
			        "PASS: Expected = " + ExEndDate + ", Actual = " + ActualEndDate);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExEndDate + ", Actual = " + ActualEndDate);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExEndDate + ", Actual: " + ActualEndDate);
		}
	}

	@And("the user should view All Channels {string} label in Promotion landing page")
	public void the_user_should_view_all_channels_label_in_promotion_landing_page(String ExAllChannels) throws InterruptedException {
		String ActualAllChannels=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllChannelsLabel();
		if(ActualAllChannels.equals(ExAllChannels)) {
			System.out.println(
			        "PASS: Expected = " + ExAllChannels + ", Actual = " + ActualAllChannels);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllChannels + ", Actual = " + ActualAllChannels);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllChannels + ", Actual: " + ActualAllChannels);
		}
	}

	@And("the user should view Channels {string} label in Promotion landing page")
	public void the_user_should_view_channels_label_in_promotion_landing_page(String ExChannels) throws InterruptedException {
		String ActualChannels=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateChannelsLabel();
		if(ActualChannels.equals(ExChannels)) {
			System.out.println(
			        "PASS: Expected = " + ExChannels + ", Actual = " + ActualChannels);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExChannels + ", Actual = " + ActualChannels);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExChannels + ", Actual: " + ActualChannels);
		}
	}

	@And("the user should view Legacy ID {string} label in Promotion landing page")
	public void the_user_should_view_legacy_id_label_in_promotion_landing_page(String ExLegacyID) throws InterruptedException {
		String ActualLegacyID=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateLegacyIdLabel();
		if(ActualLegacyID.equals(ExLegacyID)) {
			System.out.println(
			        "PASS: Expected = " + ExLegacyID + ", Actual = " + ActualLegacyID);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExLegacyID + ", Actual = " + ActualLegacyID);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExLegacyID + ", Actual: " + ActualLegacyID);
		}
	}

	@And("the user should view Partner ID {string} label in Promotion landing page")
	public void the_user_should_view_partner_id_label_in_promotion_landing_page(String ExPartnerID) throws InterruptedException {
		String ActualPartnerID=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePartnerIDLabel();
		if(ActualPartnerID.equals(ExPartnerID)) {
			System.out.println(
			        "PASS: Expected = " + ExPartnerID + ", Actual = " + ActualPartnerID);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPartnerID + ", Actual = " + ActualPartnerID);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPartnerID + ", Actual: " + ActualPartnerID);
		}
	}

	@And("the user should view Min Cardinality {string} label in Promotion landing page")
	public void the_user_should_view_min_cardinality_label_in_promotion_landing_page(String ExMinCardinality) throws InterruptedException {
		String ActualMinCardinality=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateMinCardinalityLabel();
		if(ActualMinCardinality.equals(ExMinCardinality)) {
			System.out.println(
			        "PASS: Expected = " + ExMinCardinality + ", Actual = " + ActualMinCardinality);
		}else {
			System.out.println(
			        "FAIL: Expected = " + ExMinCardinality + ", Actual = " + ActualMinCardinality);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMinCardinality + ", Actual: " + ActualMinCardinality);
		}
	}

	@And("the user should view Max Cardinality {string} label in Promotion landing page")
	public void the_user_should_view_max_cardinality_label_in_promotion_landing_page(String ExMaxCardinality) throws InterruptedException {
		String ActualMaxCardinality=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateMaxCardinality();
		if(ActualMaxCardinality.equals(ExMaxCardinality)) {
			System.out.println(
			        "PASS: Expected = " + ExMaxCardinality + ", Actual = " + ActualMaxCardinality);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMaxCardinality + ", Actual = " + ActualMaxCardinality);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMaxCardinality + ", Actual: " + ActualMaxCardinality);
		}
	}

	@And("the user should view Applies to {string} section label in Promotion landing page")
	public void the_user_should_view_applies_to_section_label_in_promotion_landing_page(String ExAppliesTO) throws InterruptedException {
		String ActualAppliesTO=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAppliesToLabel();
		if(ActualAppliesTO.equals(ExAppliesTO)) {
			System.out.println(
			        "PASS: Expected = " + ExAppliesTO + ", Actual = " + ActualAppliesTO);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAppliesTO + ", Actual = " + ActualAppliesTO);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAppliesTO + ", Actual: " + ActualAppliesTO);
		}
	}

	@And("the user should view All Products {string} label in Promotion landing page")
	public void the_user_should_view_all_products_label_in_promotion_landing_page(String ExAllProducts) throws InterruptedException {
		String ActualAllProducts=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllProductsLabel();
		if(ActualAllProducts.equals(ExAllProducts)) {
			System.out.println(
			        "PASS: Expected = " + ExAllProducts + ", Actual = " + ActualAllProducts);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllProducts + ", Actual = " + ActualAllProducts);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllProducts + ", Actual: " + ActualAllProducts);
		}
	}

	@And("the user should view Products {string} label in Promotion landing page")
	public void the_user_should_view_products_label_in_promotion_landing_page(String ExProducts) throws InterruptedException {
		String ActualProducts=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateProductsLabel();
		if(ActualProducts.equals(ExProducts)) {
			System.out.println(
			        "PASS: Expected = " + ExProducts + ", Actual = " + ActualProducts);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProducts + ", Actual = " + ActualProducts);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProducts + ", Actual: " + ActualProducts);
		}
	}

	@And("the user should view Apply Type {string} label in Promotion landing page")
	public void the_user_should_view_apply_type_label_in_promotion_landing_page(String ExApplyType) throws InterruptedException {
		String ActualApplyType=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateApplyTypeLabel();
		if(ActualApplyType.equals(ExApplyType)) {
			System.out.println(
			        "PASS: Expected = " + ExApplyType + ", Actual = " + ActualApplyType);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExApplyType + ", Actual = " + ActualApplyType);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExApplyType + ", Actual: " + ActualApplyType);
		}
	}

	@And("the user should view Incompatible Promotions {string} label in Promotion landing page")
	public void the_user_should_view_incompatible_promotions_label_in_promotion_landing_page(String ExIncompatible) throws InterruptedException {
		String ActualIncompatible=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateIncompatiblePromotionsLabel();
		if(ActualIncompatible.equals(ExIncompatible)) {
			System.out.println(
			        "PASS: Expected = " + ExIncompatible + ", Actual = " + ActualIncompatible);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExIncompatible + ", Actual = " + ActualIncompatible);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExIncompatible + ", Actual: " + ActualIncompatible);
		}
	}

	@And("the user should view Related\\/Combined Promotions {string} label in Promotion landing page")
	public void the_user_should_view_related_combined_promotions_label_in_promotion_landing_page(String ExRelated) throws InterruptedException {
		String ActualRelated=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateRelatedCombinedPromotionsLabel();
		if(ActualRelated.equals(ExRelated)) {
			System.out.println(
			        "PASS: Expected = " + ExRelated + ", Actual = " + ActualRelated);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExRelated + ", Actual = " + ActualRelated);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExRelated + ", Actual: " + ActualRelated);
		}
	}

	@And("the user should view Drop Promotion {string} label in Promotion landing page")
	public void the_user_should_view_drop_promotion_label_in_promotion_landing_page(String ExDropPromotion) throws InterruptedException {
		String ActualDropPromotion=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDropPromotionsLabel();
		if(ActualDropPromotion.equals(ExDropPromotion)) {
			System.out.println(
			        "PASS: Expected = " + ExDropPromotion + ", Actual = " + ActualDropPromotion);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDropPromotion + ", Actual = " + ActualDropPromotion);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDropPromotion + ", Actual: " + ActualDropPromotion);
		}
	}

	@And("the user should view Depends On {string} section label in Promotion landing page")
	public void the_user_should_view_depends_on_section_label_in_promotion_landing_page(String ExDependsOnSection) throws InterruptedException {
		String ActualDependsOnSection=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDependsOnSectionLabel();
		if(ActualDependsOnSection.equals(ExDependsOnSection)) {
			System.out.println(
			        "PASS: Expected = " + ExDependsOnSection + ", Actual = " + ActualDependsOnSection);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDependsOnSection + ", Actual = " + ActualDependsOnSection);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDependsOnSection + ", Actual: " + ActualDependsOnSection);
		}
	}

	@And("the user should view No product dependency {string} label in Promotion landing page")
	public void the_user_should_view_no_product_dependency_label_in_promotion_landing_page(String ExNoProductDependency) throws InterruptedException {
		String ActualNoProductDependency=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateNoProductDependencyLabel();
		if(ActualNoProductDependency.equals(ExNoProductDependency)) {
			System.out.println(
			        "PASS: Expected = " + ExNoProductDependency + ", Actual = " + ActualNoProductDependency);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExNoProductDependency + ", Actual = " + ActualNoProductDependency);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExNoProductDependency + ", Actual: " + ActualNoProductDependency);
		}
	}

	@And("the user should view Depends On Products {string} label in Promotion landing page")
	public void the_user_should_view_depends_on_products_label_in_promotion_landing_page(String ExDependsOnProducts) throws InterruptedException {
		String ActualDependsOnProducts=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateDependsOnProductsLabel();
		if(ActualDependsOnProducts.equals(ExDependsOnProducts)) {
			System.out.println(
			        "PASS: Expected = " + ExDependsOnProducts + ", Actual = " + ActualDependsOnProducts);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDependsOnProducts + ", Actual = " + ActualDependsOnProducts);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDependsOnProducts + ", Actual: " + ActualDependsOnProducts);
		}
	}

	@And("the user should view Segments {string} section label in Promotion landing page")
	public void the_user_should_view_segments_section_label_in_promotion_landing_page(String ExSegments) throws InterruptedException {
		String ActualSegments=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateLocationsLabel();
		if(ActualSegments.equals(ExSegments)) {
			System.out.println(
			        "PASS: Expected = " + ExSegments + ", Actual = " + ActualSegments);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegments + ", Actual = " + ActualSegments);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegments + ", Actual: " + ActualSegments);
		}
	}

	@And("the user should view All Segments {string} label in Promotion landing page")
	public void the_user_should_view_all_segments_label_in_promotion_landing_page(String ExAllSegments) throws InterruptedException {
		String ActualAllSegments=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAllSegmentsLabel();
		if(ActualAllSegments.equals(ExAllSegments)) {
			System.out.println(
			        "PASS: Expected = " + ExAllSegments + ", Actual = " + ActualAllSegments);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllSegments + ", Actual = " + ActualAllSegments);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllSegments + ", Actual: " + ActualAllSegments);
		}
	}

	@And("the user should view Applies To Segments {string} label in Promotion landing page")
	public void the_user_should_view_applies_to_segments_label_in_promotion_landing_page(String ExAppliesToSegments) throws InterruptedException {
		String ActualAppliesToSegments=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validateAppliesToSegmentLabel();
		if(ActualAppliesToSegments.equals(ExAppliesToSegments)) {
			System.out.println(
			        "PASS: Expected = " + ExAppliesToSegments + ", Actual = " + ActualAppliesToSegments);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAppliesToSegments + ", Actual = " + ActualAppliesToSegments);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAppliesToSegments + ", Actual: " + ActualAppliesToSegments);
		}
	}
	@And("the user should view Promotion Data Override {string} label in Promotion landing page")
	public void the_user_should_view_promotion_data_override_label_in_promotion_landing_page(String ExPromotionDataOverride) throws InterruptedException {
	    String ActualPromotionDataOverride=TestContext.getPageObjectManager().getPromotionLandingDetailsPage().validatePromotionOverrideSection();
	    if(ActualPromotionDataOverride.equals(ExPromotionDataOverride)) {
	    	System.out.println(
			        "PASS: Expected = " + ExPromotionDataOverride + ", Actual = " + ActualPromotionDataOverride);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExPromotionDataOverride + ", Actual = " + ActualPromotionDataOverride);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPromotionDataOverride + ", Actual: " + ActualPromotionDataOverride);
		}
	}
}

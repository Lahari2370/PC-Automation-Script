package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionHistoryLandingDetailsScreenSD {
	TestContextSetup TestContext;
	public PromotionHistoryLandingDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
//	@And("I should navigate to Promotion details {string} screen in Promotion landing page")
//	public void i_should_navigate_to_promotion_details_screen_in_promotion_landing_page(String Details) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDetailsScreen(Details);
//	}
//
//	@And("I should view Promotion Details {string} section Label in Promotion landing page")
//	public void i_should_view_promotion_details_section_label_in_promotion_landing_page(String PromotionDetails) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePromotionDetailsSectionLabel(PromotionDetails);
//	}
//
//	@And("I should view Promotion Name {string} label in Promotion landing page")
//	public void i_should_view_promotion_name_label_in_promotion_landing_page(String PromotionName) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePromotionNameLabel(PromotionName);
//	}
//
//	@And("I should view Promotion Short Description {string} label in Promotion landing page")
//	public void i_should_view_promotion_short_description_label_in_promotion_landing_page(String ShortDescription) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePromotionShortDescriptionLable(ShortDescription);
//	}
//
//	@And("I should view Promotion ID {string} label in Promotion landing page")
//	public void i_should_view_promotion_id_label_in_promotion_landing_page(String PromotionID) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePromotionIDLabel(PromotionID);
//	}
//
//	@And("I should view All Companies {string} label in Promotion landing page")
//	public void i_should_view_all_companies_label_in_promotion_landing_page(String AllCompaniesLabel) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllCompaniesLabel(AllCompaniesLabel);
//	}
//
//	@And("I should view Company {string} label in Promotion landing page")
//	public void i_should_view_company_label_in_promotion_landing_page(String Company) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateCompanyLabel(Company);
//	}
//
//	@And("I should view All Service Type Classes {string} label in Promotion landing page")
//	public void i_should_view_all_service_type_classes_label_in_promotion_landing_page(String AllServiceType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllServiceTypeClassLabel(AllServiceType);
//	}
//
//	@And("I should view Service Type Class {string} label in Promotion landing page")
//	public void i_should_view_service_type_class_label_in_promotion_landing_page(String ServiceTypeClass) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateServiceTypeClassLabel(ServiceTypeClass);
//	}
//
//	@And("I should view All Customer Interaction Type {string} label in Promotion landing page")
//	public void i_should_view_all_customer_interaction_type_label_in_promotion_landing_page(
//			String AllCustomerInteractionType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllCustomerInteractionTypeLabel(AllCustomerInteractionType);
//	}
//
//	@And("I should view Customer Interaction Type {string} label in Promotion landing page")
//	public void i_should_view_customer_interaction_type_label_in_promotion_landing_page(
//			String CustomerInteractionType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateCustomerInteractionTypeLabel(CustomerInteractionType);
//	}
//
//	@And("I should view Product Type {string} label in Promotion landing page")
//	public void i_should_view_product_type_label_in_promotion_landing_page(String ProductType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateConversionTypeLabel(ProductType);
//	}
//
//	@And("I should view Display Priority {string} label in Promotion landing page")
//	public void i_should_view_display_priority_label_in_promotion_landing_page(String DisplayPriority) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDisplayPriorityLabel(DisplayPriority);
//	}
//
//	@And("I should view Cart Priority {string} label in Promotion landing page")
//	public void i_should_view_cart_priority_label_in_promotion_landing_page(String CartPriority) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateCartPriorityLabel(CartPriority);
//	}
//
//	@And("I should view Release {string} label in Promotion landing page")
//	public void i_should_view_release_label_in_promotion_landing_page(String Release) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateReleaseLabel(Release);
//	}
//
//	@And("I should view Miscellaneous Offer {string} section label in Promotion landing page")
//	public void i_should_view_miscellaneous_offer_section_label_in_promotion_landing_page(String MiscellaneousOffer) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateMiscellenousLabel(MiscellaneousOffer);
//	}
//
//	@And("I should view Offer {string} label in Promotion landing page")
//	public void i_should_view_offer_label_in_promotion_landing_page(String Offer) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateOfferLabel(Offer);
//	}
//
//	@And("I should view Value {string} label in Promotion landing page")
//	public void i_should_view_value_label_in_promotion_landing_page(String Value) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateValueLabel(Value);
//	}
//
//	@And("I should view Promotion Type {string} label in Promotion landing page")
//	public void i_should_view_promotion_type_label_in_promotion_landing_page(String PromotionType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePromotionTypeLabel(PromotionType);
//	}
//
//	@And("I should view Is Term Promotion {string} label in Promotion landing page")
//	public void i_should_view_is_term_promotion_label_in_promotion_landing_page(String TermPromotion) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateIsTermPromotionLabel(TermPromotion);
//	}
//
//	@And("I should view Discount Calculation {string} label in Promotion landing page")
//	public void i_should_view_discount_calculation_label_in_promotion_landing_page(String DiscountCalculation) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDiscountCalculationLabel(DiscountCalculation);
//	}
//
////	@And("I should view Discount {string} label in Promotion landing page")
////	public void i_should_view_discount_label_in_promotion_landing_page(String Discount) {
////		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDiscountLabel(Discount);
////	}
//
//	@And("I should view Description {string} label in Promotion landing page")
//	public void i_should_view_description_label_in_promotion_landing_page(String Description) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDescriptionLabel(Description);
//	}
//
//	@And("I should view Start Date {string} label in Promotion landing page")
//	public void i_should_view_start_date_label_in_promotion_landing_page(String StartDate) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateStartDateLabel(StartDate);
//	}
//
//	@And("I should view End Date {string} label in Promotion landing page")
//	public void i_should_view_end_date_label_in_promotion_landing_page(String EndDate) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateEndDateLabel(EndDate);
//	}
//
//	@And("I should view All Channels {string} label in Promotion landing page")
//	public void i_should_view_all_channels_label_in_promotion_landing_page(String AllChannels) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllChannelsLabel(AllChannels);
//	}
//
//	@And("I should view Channels {string} label in Promotion landing page")
//	public void i_should_view_channels_label_in_promotion_landing_page(String Channels) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateChannelsLabel(Channels);
//	}
//
//	@And("I should view Legacy ID {string} label in Promotion landing page")
//	public void i_should_view_legacy_id_label_in_promotion_landing_page(String LegacyID) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateLegacyIdLabel(LegacyID);
//	}
//
//	@And("I should view Partner ID {string} label in Promotion landing page")
//	public void i_should_view_partner_id_label_in_promotion_landing_page(String PartnerID) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validatePartnerID(PartnerID);
//	}
//
//	@And("I should view Min Cardinality {string} label in Promotion landing page")
//	public void i_should_view_min_cardinality_label_in_promotion_landing_page(String MinCardinality) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateMinCardinalityLabel(MinCardinality);
//	}
//
//	@And("I should view Max Cardinality {string} label in Promotion landing page")
//	public void i_should_view_max_cardinality_label_in_promotion_landing_page(String MaxCardinality) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateMaxCardinality(MaxCardinality);
//	}
//
//	@And("I should view Applies to {string} section label in Promotion landing page")
//	public void i_should_view_applies_to_section_label_in_promotion_landing_page(String AppliesTO) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAppliesToLabel(AppliesTO);
//	}
//
//	@And("I should view All Products {string} label in Promotion landing page")
//	public void i_should_view_all_products_label_in_promotion_landing_page(String AllProducts) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllProductsLabel(AllProducts);
//	}
//
//	@And("I should view Products {string} label in Promotion landing page")
//	public void i_should_view_products_label_in_promotion_landing_page(String Products) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateProductsLabel(Products);
//	}
//
//	@And("I should view Apply Type {string} label in Promotion landing page")
//	public void i_should_view_apply_type_label_in_promotion_landing_page(String ApplyType) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateApplyTypeLabel(ApplyType);
//	}
//
//	@And("I should view Incompatible Promotions {string} label in Promotion landing page")
//	public void i_should_view_incompatible_promotions_label_in_promotion_landing_page(String Incompatible) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateIncompatiblePromotionsLabel(Incompatible);
//	}
//
//	@And("I should view Related\\/Combined Promotions {string} label in Promotion landing page")
//	public void i_should_view_related_combined_promotions_label_in_promotion_landing_page(String Related) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateRelatedCombinedPromotionsLabel(Related);
//	}
//
//	@And("I should view Drop Promotion {string} label in Promotion landing page")
//	public void i_should_view_drop_promotion_label_in_promotion_landing_page(String DropPromotion) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDropPromotionsLabel(DropPromotion);
//	}
//
//	@And("I should view Depends On {string} section label in Promotion landing page")
//	public void i_should_view_depends_on_section_label_in_promotion_landing_page(String DependsOnSection) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDependsOnSectionLabel(DependsOnSection);
//	}
//
//	@And("I should view No product dependency {string} label in Promotion landing page")
//	public void i_should_view_no_product_dependency_label_in_promotion_landing_page(String NoProductDependency) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateNoProductDependencyLabel(NoProductDependency);
//	}
//
//	@And("I should view Depends On Products {string} label in Promotion landing page")
//	public void i_should_view_depends_on_products_label_in_promotion_landing_page(String DependsOnProducts) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateDependsOnProductsLabel(DependsOnProducts);
//	}
//
//	@And("I should view Segments {string} section label in Promotion landing page")
//	public void i_should_view_locations_section_label_in_promotion_landing_page(String Segments) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateLocationsLabel(Segments);
//	}
//
//	@And("I should view All Segments {string} label in Promotion landing page")
//	public void i_should_view_all_segments_label_in_promotion_landing_page(String AllSegments) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAllSegmentsLabel(AllSegments);
//	}
//
//	@And("I should view Applies To Segments {string} label in Promotion landing page")
//	public void i_should_view_applies_to_segments_label_in_promotion_landing_page(String AppliesToSegments) {
//		TestContext.getPageObjectManager().getPromotionHistoryLandingDetailsPage().validateAppliesToSegmentLabel(AppliesToSegments);
//	}
}

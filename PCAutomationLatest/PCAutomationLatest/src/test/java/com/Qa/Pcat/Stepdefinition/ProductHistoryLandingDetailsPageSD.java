package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductHistoryLandingDetailsPageSD {
	TestContextSetup TestContext;
	public ProductHistoryLandingDetailsPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
		
		
		//Sense we use same method from Product Landing Details Page so no need to create separate Methods for Product History Landing Details Page  
	/*}
	@And("I should navigate to Product Details {string} screen")
	public void i_should_navigate_to_product_details_screen(String Details) {

		TestContext.getPageObjectManager().getProductLandingDetailsPage().navigateAndValidateDetailsScreen(Details);
	}

	@And("user should view Product Details {string} section")
	public void user_should_view_product_details_section(String ProductDetails) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductDetailsLabel(ProductDetails);
	}

	@And("user should view Product Name {string} label")
	public void user_should_view_product_name_label(String ProductNameLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductNameLabel(ProductNameLabel);
	}

	@And("user should view Product Short Description {string} label")
	public void user_should_view_product_short_description_label(String ProductShortDescriptionLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductShortDescriptionLabel(ProductShortDescriptionLabel);
	}

	@And("user should view Product ID {string} label")
	public void user_should_view_product_id_label(String ProductIDLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductIDLabel(ProductIDLabel);
	}

	@And("user should view Company {string} label")
	public void user_should_view_company_label(String CompanyLabelLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCompanyLabel(CompanyLabelLabel);
	}

	@And("user should view Customer Interaction Type {string} label")
	public void user_should_view_customer_interaction_type_label(String InteractionTypeLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCustomerInteractionTypeLabel(InteractionTypeLabel);
	}

	@And("user should view Conversion Type {string} label")
	public void user_should_view_conversion_type_label(String ConversionTypeLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateConversionTypeLabel(ConversionTypeLabel);
	}

	@And("user should view Standalone Product {string} label")
	public void user_should_view_standalone_product_label(String StandaloneProductLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateStandaloneProductLabel(StandaloneProductLabel);
	}

	@And("user should view Product Category {string} label")
	public void user_should_view_product_category_label(String ProductCategoryLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductCategoryLabel(ProductCategoryLabel);
	}

	@And("user should view Product Description {string} label")
	public void user_should_view_product_description_label(String ProductCategoryLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductDescriptionLabel(ProductCategoryLabel);
	}

	@And("user should view Min Network Speed {string} label")
	public void user_should_view_min_network_speed_label(String MinNetworkSpeedLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMinNetworkSpeedLabel(MinNetworkSpeedLabel);
	}

	@And("user should view Min Cardinality {string} label")
	public void user_should_view_min_cardinality_label(String MinCardinalityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMinCardinalityLabel(MinCardinalityLabel);
	}

	@And("user should view Max Cardinality {string} label")
	public void user_should_view_max_cardinality_label(String MaxCardinalityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMaxCardinalityLabel(MaxCardinalityLabel);
	}

	@And("user should view Legacy ID {string} label")
	public void user_should_view_legacy_id_label(String LegacyID) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateLegacyIDLabel(LegacyID);
	}

	@And("user should view Partner ID {string} label")
	public void user_should_view_partner_id_label(String PartnerID) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validatePartnerIDLabel(PartnerID);
	}

	@And("user should view Product Availability {string} section label")
	public void user_should_view_product_availability_section_label(String ProductAvailabilityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductAvailabilityLabel(ProductAvailabilityLabel);
	}

	@And("user should view All Segments {string} label")
	public void user_should_view_all_segments_label(String AllSegments) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAllSegmentsLabel(AllSegments);
	}

	@And("user should view Segments {string} label")
	public void user_should_view_segments_label(String Segments) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSegmentsLabel(Segments);
	}

	@And("user should view All Channels {string} label")
	public void user_should_view_all_channels_label(String AllChannels) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAllChannelsLabel(AllChannels);
	}

	@And("user should view Channel\\(s) {string} label")
	public void user_should_view_channel_s_label(String viewChannel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateChannelsLabel(viewChannel);
	}

	@And("user should view Product Pricing {string} section label")
	public void user_should_view_product_pricing_section_label(String ProductPricingLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateproductPricingLabel(ProductPricingLabel);
	}

	@And("user should view Pricing Type {string} label")
	public void user_should_view_pricing_type_label(String PricingTypeLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validatePricingTypeLabel(PricingTypeLabel);
	}

	@And("user should view Amount {string} label")
	public void user_should_view_amount_label(String AmountLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAmountLabel(AmountLabel);
	}

	@And("user should view Floor Price {string} label")
	public void user_should_view_floor_price_label(String floorpricelabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFloorPriceLabel(floorpricelabel);
	}

	@And("user should view UI Component {string} section label")
	public void user_should_view_ui_component_section_label(String UIComponentSectionLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUiComponentLabel(UIComponentSectionLabel);
	}

	@And("user should view Display Priority {string} label")
	public void user_should_view_display_priority_label(String DisplayPriorityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDisplayPriorityLabel(DisplayPriorityLabel);
	}

	@And("user should view Cart Priority {string} label")
	public void user_should_view_cart_priority_label(String CartPriorityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCartPriorityLabel(CartPriorityLabel);
	}

	@And("user should view Eyebrow {string} label")
	public void user_should_view_eyebrow_label(String EyebrowLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateEyebrowLabel(EyebrowLabel);
	}

	@And("user should view Tooltip {string} label")
	public void user_should_view_tooltip_label(String TooltipLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateToolTipLabel(TooltipLabel);
	}

	@And("user should view Sub-Price Text {string} label")
	public void user_should_view_sub_price_text_label(String SubPriceTextLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSubPriceTextLabel(SubPriceTextLabel);
	}

	@And("user should view Show Badge {string} label")
	public void user_should_view_show_badge_label(String ShowBadgeLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateShowBadgeLabel(ShowBadgeLabel);
	}

	@And("user should view Badge Text {string} label")
	public void user_should_view_badge_text_label(String BadgeTextLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBadgeTextLabel(BadgeTextLabel);
	}

	@And("user should view Badge Priority {string} label")
	public void user_should_view_badge_priority_label(String BadgePriorityLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBadgePriorityLabel(BadgePriorityLabel);
	}

	@And("user should view Recommended {string} label")
	public void user_should_view_recommended_label(String RecommendedLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateRecommendedLabel(RecommendedLabel);
	}

	@And("user should view Feature Body {string} label")
	public void user_should_view_feature_body_label(String FeatureBodyLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureBodyLabel(FeatureBodyLabel);
	}

	@And("user should view Feature Topics {string} label")
	public void user_should_view_feature_topics_label(String FeatureTopicsLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureTopicLabel(FeatureTopicsLabel);
	}

	@And("user should view Feature Disclaimer {string} label")
	public void user_should_view_feature_disclaimer_label(String FeatureDisclaimerLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureDisclaimerLabel(FeatureDisclaimerLabel);
	}

	@And("user should view Offer Length {string} label")
	public void user_should_view_offer_length_label(String OfferLengthLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateOfferLengthLabel(OfferLengthLabel);
	}

	@And("user should view Broadband Label {string} section label")
	public void user_should_view_broadband_label_section_label(String BroadbandLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBroadbandLabel(BroadbandLabel);
	}

	@And("user should view Monthly Price {string} label")
	public void user_should_view_monthly_price_label(String MonthlyPriceLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMonthlyPriceLabel(MonthlyPriceLabel);
	}

	@And("user should view Monthly Price Disclaimer {string} label")
	public void user_should_view_monthly_price_disclaimer_label(String MonthlyPriceDisclaimerLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMontlyPriceDisclaimerLabel(MonthlyPriceDisclaimerLabel);
	}

	@And("user should view Provider Monthly Charges Fees {string} section label")
	public void user_should_view_provider_monthly_charges_fees_section_label(String MonthlyChargesFeesLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProviderMontlyChargesLabel(MonthlyChargesFeesLabel);
	}

	@And("user should view Fee Description {string} label")
	public void user_should_view_fee_description_label(String FeeDescriptionLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeeDescriptionLabel(FeeDescriptionLabel);
	}

	@And("user should view One Time Fees {string} section label")
	public void user_should_view_one_time_fees_section_label(String OneTimeFeeSectionLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateOneTimeFeeLabel(OneTimeFeeSectionLabel);
	}

	@And("user should view Early Term Fee {string} label")
	public void user_should_view_early_term_fee_label(String EarlyTermFeeLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateEarlyTermFeeLabel(EarlyTermFeeLabel);
	}

	@And("user should view Speed Tier {string} label")
	public void user_should_view_speed_tier_label(String SpeedTierLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSpeedTierLabel(SpeedTierLabel);
	}

	@And("user should view Down Speed {string} label")
	public void user_should_view_down_speed_label(String DownSpeedLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDownSpeedLabel(DownSpeedLabel);
	}

	@And("user should view Up Speed {string} label")
	public void user_should_view_up_speed_label(String UpSpeedLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUpspeedLabel(UpSpeedLabel);
	}

	@And("user should view Latency {string} label")
	public void user_should_view_latency_label(String LatencyLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateLatencyLabel(LatencyLabel);
	}

	@And("user should view Data Cap {string} label")
	public void user_should_view_data_cap_label(String DataCapLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDataCapLabel(DataCapLabel);
	}

	@And("user should view Unique Plan ID {string} label")
	public void user_should_view_unique_plan_id_label(String UniquePlanIDLabel) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUniquePlanIDLabel(UniquePlanIDLabel);
	}
	@And("user should view Product Data Override {string} label")
	public void user_should_view_product_data_override_label(String override) {
		TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductOverrideSection(override);
	}*/
}
	}

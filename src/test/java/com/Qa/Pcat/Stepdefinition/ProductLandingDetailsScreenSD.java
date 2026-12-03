package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class ProductLandingDetailsScreenSD {
	TestContextSetup TestContext;
	public ProductLandingDetailsScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to Product Details {string} screen")
	public void the_user_should_navigate_to_product_details_screen(String ExProductDetails) throws InterruptedException {
		String ActualProductDetails= TestContext.getPageObjectManager().getProductLandingDetailsPage().navigateAndValidateDetailsScreen();
		if(ActualProductDetails.equals(ExProductDetails)) {
			System.out.println(
			        "PASS: Expected = " + ExProductDetails + ", Actual = " + ActualProductDetails);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductDetails + ", Actual = " + ActualProductDetails);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductDetails + ", Actual: " + ActualProductDetails);
		}
	}

	@And("the user should view Product Details {string} section")
	public void the_user_should_view_product_details_section(String ExProductDetailsSection) throws InterruptedException {
		String ActualProductDetailsSection=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductDetailsLabel();
		if(ActualProductDetailsSection.equals(ExProductDetailsSection)) {
			System.out.println(
			        "PASS: Expected = " + ExProductDetailsSection + ", Actual = " + ActualProductDetailsSection);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductDetailsSection + ", Actual = " + ActualProductDetailsSection);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductDetailsSection + ", Actual: " + ActualProductDetailsSection);
		}
	}

	@And("the user should view Product Name {string} label")
	public void the_user_should_view_product_name_label(String ExNameLabel) throws InterruptedException {
		String ActualNameLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductNameLabel();
		if(ActualNameLabel.equals(ExNameLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExNameLabel + ", Actual: " + ActualNameLabel);
		}
	}

	@And("the user should view Product Short Description {string} label")
	public void the_user_should_view_product_short_description_label(String EdxProductShortDescriptionLabel) throws InterruptedException {
		String ActualProductShortDescriptionLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductShortDescriptionLabel();
		if(ActualProductShortDescriptionLabel.equals(EdxProductShortDescriptionLabel)) {
			System.out.println(
			        "PASS: Expected = " + EdxProductShortDescriptionLabel + ", Actual = " + ActualProductShortDescriptionLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + EdxProductShortDescriptionLabel + ", Actual = " + ActualProductShortDescriptionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + EdxProductShortDescriptionLabel + ", Actual: " + ActualProductShortDescriptionLabel);
		}
	}
	
	@And("the user should view Product ID {string} label")
	public void the_user_should_view_product_id_label(String ExProductID) throws InterruptedException {
		String ActualProductID= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductIDLabel();
		if(ActualProductID.equals(ExProductID)) {
			System.out.println(
			        "PASS: Expected = " + ExProductID + ", Actual = " + ActualProductID);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductID + ", Actual = " + ActualProductID);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductID + ", Actual: " + ActualProductID);
		}
	}

	@And("the user should view Company {string} label")
	public void the_user_should_view_company_label(String ExCompanyLabel) throws InterruptedException {
		String ActualCompanyLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCompanyLabel();
		if(ActualCompanyLabel.equals(ExCompanyLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExCompanyLabel + ", Actual = " + ActualCompanyLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCompanyLabel + ", Actual = " + ActualCompanyLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCompanyLabel + ", Actual: " + ActualCompanyLabel);
		}
	}

	@And("the user should view Customer Interaction Type {string} label")
	public void the_user_should_view_customer_interaction_type_label(String ExCustomerInteractionTypeLabel) throws InterruptedException {
		String ActualCustomerInteractionTypeLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCustomerInteractionTypeLabel();
		if(ActualCustomerInteractionTypeLabel.equals(ExCustomerInteractionTypeLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExCustomerInteractionTypeLabel + ", Actual = " + ActualCustomerInteractionTypeLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCustomerInteractionTypeLabel + ", Actual = " + ActualCustomerInteractionTypeLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCustomerInteractionTypeLabel + ", Actual: " + ActualCustomerInteractionTypeLabel);
		}
	}

	@And("the user should view Standalone Product {string} label")
	public void the_user_should_view_standalone_product_label(String ExStandaloneLabel) throws InterruptedException {
		String ActualStandaloneLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateStandaloneProductLabel();
		if(ActualStandaloneLabel.equals(ExStandaloneLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExStandaloneLabel + ", Actual = " + ActualStandaloneLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExStandaloneLabel + ", Actual = " + ActualStandaloneLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExStandaloneLabel + ", Actual: " + ActualStandaloneLabel);
		}
	}

	@And("the user should view Product Category {string} label")
	public void the_user_should_view_product_category_label(String ExProductCategoryLabel) throws InterruptedException {
		String ActualProductCategoryLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductCategoryLabel();
		if(ActualProductCategoryLabel.equals(ExProductCategoryLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExProductCategoryLabel + ", Actual = " + ActualProductCategoryLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExProductCategoryLabel + ", Actual = " + ActualProductCategoryLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductCategoryLabel + ", Actual: " + ActualProductCategoryLabel);
		}
	}
 	
	@And("the user should view Product Description {string} label")
	public void the_user_should_view_product_description_label(String ExProductDescriptionLabel) throws InterruptedException {
	   String ActualProductDescriptionLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductDescriptionLabel();
	    if(ActualProductDescriptionLabel.equals(ExProductDescriptionLabel)) {
	    	System.out.println(
			        "PASS: Expected = " + ExProductDescriptionLabel + ", Actual = " + ActualProductDescriptionLabel);
	    }
	    else {
			System.out.println(
			        "FAIL: Expected = " + ExProductDescriptionLabel + ", Actual = " + ActualProductDescriptionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExProductDescriptionLabel + ", Actual: " + ActualProductDescriptionLabel);
		}
	}
	
	@And("the user should view Min Network Speed {string} label")
	public void the_user_should_view_min_network_speed_label(String ExMinNetworkSpeedLabel) throws InterruptedException {
		String ActualMinNetworkSpeedLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMinNetworkSpeedLabel();
		if(ActualMinNetworkSpeedLabel.equals(ExMinNetworkSpeedLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExMinNetworkSpeedLabel + ", Actual = " + ActualMinNetworkSpeedLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMinNetworkSpeedLabel + ", Actual = " + ActualMinNetworkSpeedLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMinNetworkSpeedLabel + ", Actual: " + ActualMinNetworkSpeedLabel);
		}
	}

	@And("the user should view Min Cardinality {string} label")
	public void the_user_should_view_min_cardinality_label(String ExMinCardinality) throws InterruptedException {
		String ActualMinCardinality=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMinCardinalityLabel();
		if(ActualMinCardinality.equals(ExMinCardinality)) {
			System.out.println(
			        "PASS: Expected = " + ExMinCardinality + ", Actual = " + ActualMinCardinality);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMinCardinality + ", Actual = " + ActualMinCardinality);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMinCardinality + ", Actual: " + ActualMinCardinality);
		}
	}

	@And("the user should view Max Cardinality {string} label")
	public void the_user_should_view_max_cardinality_label(String ExMaxCardinality) throws InterruptedException {
		String ActualMaxCardinality=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMaxCardinalityLabel();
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

	@And("the user should view Legacy ID {string} label")
	public void the_user_should_view_legacy_id_label(String ExLegancyID) throws InterruptedException {
		String ActualLegancyID= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateLegacyIDLabel();
		if(ActualLegancyID.equals(ExLegancyID)) {
			System.out.println(
			        "PASS: Expected = " + ExLegancyID + ", Actual = " + ActualLegancyID);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExLegancyID + ", Actual = " + ActualLegancyID);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExLegancyID + ", Actual: " + ActualLegancyID);
		}
	}

	@And("the user should view Partner ID {string} label")
	public void the_user_should_view_partner_id_label(String ExPartnerID) throws InterruptedException {
		String ActualPartnerID=TestContext.getPageObjectManager().getProductLandingDetailsPage().validatePartnerIDLabel();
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

	@And("the user should view Product Availability {string} section label")
	public void the_user_should_view_product_availability_section_label(String ExAvailabilitySection) throws InterruptedException {
		String ActualAvailabilitySection=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductAvailabilityLabel();
		if(ActualAvailabilitySection.equals(ExAvailabilitySection)) {
			System.out.println(
			        "PASS: Expected = " + ExAvailabilitySection + ", Actual = " + ActualAvailabilitySection);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAvailabilitySection + ", Actual = " + ActualAvailabilitySection);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAvailabilitySection + ", Actual: " + ActualAvailabilitySection);
		}
	}

	@And("the user should view All Segments {string} label")
	public void the_user_should_view_all_segments_label(String ExAllSegmentLabel) throws InterruptedException {
		String ActualAllSegmentLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAllSegmentsLabel();
		if(ActualAllSegmentLabel.equals(ExAllSegmentLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExAllSegmentLabel + ", Actual = " + ActualAllSegmentLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAllSegmentLabel + ", Actual = " + ActualAllSegmentLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAllSegmentLabel + ", Actual: " + ActualAllSegmentLabel);
		}
	}

	@And("the user should view Segments {string} label")
	public void the_user_should_view_segments_label(String ExSegments) throws InterruptedException {
		String ActualSegments= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSegmentsLabel();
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

	@And("the user should view All Channels {string} label")
public void the_user_should_view_all_channels_label(String ExAllChannels) throws InterruptedException {
	String ActualAllChannels= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAllChannelsLabel();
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

	@And("the user should view Channel\\(s) {string} label")
	public void the_user_should_view_channel_s_label(String ExChannelLabel) throws InterruptedException {
		String ActualChannelLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateChannelsLabel();
		if(ActualChannelLabel.equals(ExChannelLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExChannelLabel + ", Actual = " + ActualChannelLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExChannelLabel + ", Actual = " + ActualChannelLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExChannelLabel + ", Actual: " + ActualChannelLabel);
		}
	}

	@And("the user should view Product Pricing {string} section label")
	public void the_user_should_view_product_pricing_section_label(String ExPricingLabel) throws InterruptedException {
		String ActualPricingLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateproductPricingLabel();
		if(ActualPricingLabel.equals(ExPricingLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExPricingLabel + ", Actual = " + ActualPricingLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPricingLabel + ", Actual = " + ActualPricingLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPricingLabel + ", Actual: " + ActualPricingLabel);
		}
	}

	@And("the user should view Pricing Type {string} label")
	public void the_user_should_view_pricing_type_label(String ExPricingTypeLabel) throws InterruptedException {
		String ActualPricingTypeLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validatePricingTypeLabel();
		if(ActualPricingTypeLabel.equals(ExPricingTypeLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExPricingTypeLabel + ", Actual = " + ActualPricingTypeLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExPricingTypeLabel + ", Actual = " + ActualPricingTypeLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExPricingTypeLabel + ", Actual: " + ActualPricingTypeLabel);
		}
	}

	@And("the user should view Amount {string} label")
	public void the_user_should_view_amount_label(String ExAmountLabel) throws InterruptedException {
		String ActualAmountLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateAmountLabel();
		if(ActualAmountLabel.equals(ExAmountLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExAmountLabel + ", Actual = " + ActualAmountLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExAmountLabel + ", Actual = " + ActualAmountLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExAmountLabel + ", Actual: " + ActualAmountLabel);
		}
	}
//	@And("user should view Floor Price {string} label")
//	public void user_should_view_floor_price_label(String floorpricelabel) {
//		
//	}
	@And("the user should view Floor Price {string} label")
	public void the_user_should_view_floor_price_label(String ExFloorPriceLabel) throws InterruptedException {
		String ActualFloorPriceLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFloorPriceLabel();
		if(ActualFloorPriceLabel.equals(ExFloorPriceLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExFloorPriceLabel + ", Actual = " + ActualFloorPriceLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFloorPriceLabel + ", Actual = " + ActualFloorPriceLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFloorPriceLabel + ", Actual: " + ActualFloorPriceLabel);
		}
	}
//	@And("user should view UI Component {string} section label")
//	public void user_should_view_ui_component_section_label(String UIComponentSectionLabel) {
//		
//	}
	@And("the user should view UI Component {string} section label")
	public void the_user_should_view_ui_component_section_label(String ExUIComponent) throws InterruptedException {
		String ActualUIComponent= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUiComponentLabel();
		if(ActualUIComponent.equals(ExUIComponent)) {
			System.out.println(
			        "PASS: Expected = " + ExUIComponent + ", Actual = " + ActualUIComponent);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExUIComponent + ", Actual = " + ActualUIComponent);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExUIComponent + ", Actual: " + ActualUIComponent);
		}
	}
//	@And("user should view Display Priority {string} label")
//	public void user_should_view_display_priority_label(String DisplayPriorityLabel) {
//		
//	}
	@And("the user should view Display Priority {string} label")
	public void the_user_should_view_display_priority_label(String ExDisplayPriority) throws InterruptedException {
		String ActualDisplayPriority= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDisplayPriorityLabel();
		if(ActualDisplayPriority.equals(ExDisplayPriority))  {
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

	@And("the user should view Cart Priority {string} label")
	public void the_user_should_view_cart_priority_label(String ExCartPriorityLabel) throws InterruptedException {
		String ActrualCartPriorityLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateCartPriorityLabel();
		if(ActrualCartPriorityLabel.equals(ExCartPriorityLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExCartPriorityLabel + ", Actual = " + ActrualCartPriorityLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExCartPriorityLabel + ", Actual = " + ActrualCartPriorityLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExCartPriorityLabel + ", Actual: " + ActrualCartPriorityLabel);
		}
	}

	@And("the user should view Eyebrow {string} label")
	public void the_user_should_view_eyebrow_label(String ExEyeBrowLabel) throws InterruptedException {
		String ActualEyeBrowLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateEyebrowLabel();
		if(ActualEyeBrowLabel.equals(ExEyeBrowLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExEyeBrowLabel + ", Actual = " + ActualEyeBrowLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExEyeBrowLabel + ", Actual = " + ActualEyeBrowLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExEyeBrowLabel + ", Actual: " + ActualEyeBrowLabel);
		}
	}

	@And("the user should view Tooltip {string} label")
	public void the_user_should_view_tooltip_label(String ExTooltipLabel) throws InterruptedException {
		String ActualTooltipLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateToolTipLabel();
		if(ActualTooltipLabel.equals(ExTooltipLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExTooltipLabel + ", Actual = " + ActualTooltipLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExTooltipLabel + ", Actual = " + ActualTooltipLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExTooltipLabel + ", Actual: " + ActualTooltipLabel);
		}
	}

	@And("the user should view Sub-Price Text {string} label")
	public void the_user_should_view_sub_price_text_label(String ExSubPriceTextLabel) throws InterruptedException {
		String ActualSubPriceTextLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSubPriceTextLabel();
		if(ActualSubPriceTextLabel.equals(ExSubPriceTextLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExSubPriceTextLabel + ", Actual = " + ActualSubPriceTextLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSubPriceTextLabel + ", Actual = " + ActualSubPriceTextLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSubPriceTextLabel + ", Actual: " + ActualSubPriceTextLabel);
		}
	}

	@And("the user should view Show Badge {string} label")
	public void the_user_should_view_show_badge_label(String ExShowBadgeLabel) throws InterruptedException {
		String ActualShowBadgeLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateShowBadgeLabel();
		if(ActualShowBadgeLabel.equals(ExShowBadgeLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExShowBadgeLabel + ", Actual = " + ActualShowBadgeLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExShowBadgeLabel + ", Actual = " + ActualShowBadgeLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExShowBadgeLabel + ", Actual: " + ActualShowBadgeLabel);
		}
	}

	@And("the user should view Badge Text {string} label")
	public void the_user_should_view_badge_text_label(String ExBadgeText) throws InterruptedException {
		String ActualBadgeText= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBadgeTextLabel();
		if(ActualBadgeText.equals(ExBadgeText)) {
			System.out.println(
			        "PASS: Expected = " + ExBadgeText + ", Actual = " + ActualBadgeText);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExBadgeText + ", Actual = " + ActualBadgeText);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExBadgeText + ", Actual: " + ActualBadgeText);
		}
	}
//	@And("user should view Badge Priority {string} label")
//	public void user_should_view_badge_priority_label(String BadgePriorityLabel) {
//		
//	}
	@And("the user should view Badge Priority {string} label")
	public void the_user_should_view_badge_priority_label(String ExBadgePriority) throws InterruptedException {
		String ActualBadgePriority= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBadgePriorityLabel();
		if(ActualBadgePriority.equals(ExBadgePriority)) {
			System.out.println(
			        "PASS: Expected = " + ExBadgePriority + ", Actual = " + ActualBadgePriority);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExBadgePriority + ", Actual = " + ActualBadgePriority);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExBadgePriority + ", Actual: " + ActualBadgePriority);
		}
	}
//	@And("user should view Recommended {string} label")
//	public void user_should_view_recommended_label(String RecommendedLabel) {
//		
//	}	
	@And("the user should view Recommended {string} label")
	public void the_user_should_view_recommended_label(String ExRecommendedLabel) throws InterruptedException {
	String	ActualRecommendedLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateRecommendedLabel();
	if(ActualRecommendedLabel.equals(ExRecommendedLabel)) {
		System.out.println(
		        "PASS: Expected = " + ExRecommendedLabel + ", Actual = " + ActualRecommendedLabel);
	}
	else {
		System.out.println(
		        "FAIL: Expected = " + ExRecommendedLabel + ", Actual = " + ActualRecommendedLabel);
    TestContext.softAssert.fail(
		        "Mismatch → Expected: " + ExRecommendedLabel + ", Actual: " + ActualRecommendedLabel);
	}
	}
	@And("the user should view ProductName {string} label in product landing page")
	public void the_user_should_view_product_name_label_in_product_landing_page(String ExNameLabel) throws InterruptedException {
		String	ActualNameLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateNameLabel();
		if(ActualNameLabel.equals(ExNameLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExNameLabel + ", Actual = " + ActualNameLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExNameLabel + ", Actual: " + ActualNameLabel);
		}
	}

	@And("the user should view Feature Body {string} label")
	public void the_user_should_view_feature_body_label(String ExFeatureBodyLabel) throws InterruptedException {
		String ActualFeatureBodyLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureBodyLabel();
		if(ActualFeatureBodyLabel.equals(ExFeatureBodyLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExFeatureBodyLabel + ", Actual = " + ActualFeatureBodyLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFeatureBodyLabel + ", Actual = " + ActualFeatureBodyLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFeatureBodyLabel + ", Actual: " + ActualFeatureBodyLabel);
		}
	}

	@And("the user should view Feature Topics {string} label")
	public void the_user_should_view_feature_topics_label(String ExFeatureTopicsLabel) throws InterruptedException {
		String ActualFeatureTopicsLabel =TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureTopicLabel();
		if(ActualFeatureTopicsLabel.equals(ExFeatureTopicsLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExFeatureTopicsLabel + ", Actual = " + ActualFeatureTopicsLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFeatureTopicsLabel + ", Actual = " + ActualFeatureTopicsLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFeatureTopicsLabel + ", Actual: " + ActualFeatureTopicsLabel);
		}
	}
	
	@And("the user should view Feature Disclaimer {string} label")
	public void the_user_should_view_feature_disclaimer_label(String ExFeatureDisclaimerLabel) throws InterruptedException {
		String ActualFeatureDisclaimerLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeatureDisclaimerLabel();
		if(ActualFeatureDisclaimerLabel.equals(ExFeatureDisclaimerLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExFeatureDisclaimerLabel + ", Actual = " + ActualFeatureDisclaimerLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFeatureDisclaimerLabel + ", Actual = " + ActualFeatureDisclaimerLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFeatureDisclaimerLabel + ", Actual: " + ActualFeatureDisclaimerLabel);
		}
	}

	@And("the user should view Offer Length {string} label")
	public void the_user_should_view_offer_length_label(String ExOfferLengthLabel) throws InterruptedException {
		String ActualOfferLengthLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateOfferLengthLabel();
		if(ActualOfferLengthLabel.equals(ExOfferLengthLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExOfferLengthLabel + ", Actual = " + ActualOfferLengthLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExOfferLengthLabel + ", Actual = " + ActualOfferLengthLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExOfferLengthLabel + ", Actual: " + ActualOfferLengthLabel);
		}
	}

	@And("the user should view Broadband Label {string} section label")
	public void the_user_should_view_broadband_label_section_label(String ExBroadbandLabel) throws InterruptedException {
		String ActualBroadbandLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateBroadbandLabel();
		if(ActualBroadbandLabel.equals(ExBroadbandLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExBroadbandLabel + ", Actual = " + ActualBroadbandLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExBroadbandLabel + ", Actual = " + ActualBroadbandLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExBroadbandLabel + ", Actual: " + ActualBroadbandLabel);
		}
	}

	@And("the user should view Monthly Price {string} label")
	public void the_user_should_view_monthly_price_label(String ExMonthlyPriceLabel) throws InterruptedException {
		String ActualMonthlyPriceLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMonthlyPriceLabel();
		if(ActualMonthlyPriceLabel.equals(ExMonthlyPriceLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExMonthlyPriceLabel + ", Actual = " + ActualMonthlyPriceLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMonthlyPriceLabel + ", Actual = " + ActualMonthlyPriceLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMonthlyPriceLabel + ", Actual: " + ActualMonthlyPriceLabel);
		}
	}

	@And("the user should view Monthly Price Disclaimer {string} label")
	public void the_user_should_view_monthly_price_disclaimer_label(String ExMonthlyPriceDisclaimerLabel) throws InterruptedException {
		String ActualMonthlyPriceDisclaimerLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateMontlyPriceDisclaimerLabel();
		if(ActualMonthlyPriceDisclaimerLabel.equals(ExMonthlyPriceDisclaimerLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExMonthlyPriceDisclaimerLabel + ", Actual = " + ActualMonthlyPriceDisclaimerLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMonthlyPriceDisclaimerLabel + ", Actual = " + ActualMonthlyPriceDisclaimerLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMonthlyPriceDisclaimerLabel + ", Actual: " + ActualMonthlyPriceDisclaimerLabel);
		}
	}

	@And("the user should view Provider Monthly Charges Fees {string} section label")
	public void the_user_should_view_provider_monthly_charges_fees_section_label(String ExMonthlyChargesFeesLabel) throws InterruptedException {
		String ActualMonthlyChargesFeesLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProviderMontlyChargesLabel();
		if(ActualMonthlyChargesFeesLabel.equals(ExMonthlyChargesFeesLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExMonthlyChargesFeesLabel + ", Actual = " + ActualMonthlyChargesFeesLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExMonthlyChargesFeesLabel + ", Actual = " + ActualMonthlyChargesFeesLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExMonthlyChargesFeesLabel + ", Actual: " + ActualMonthlyChargesFeesLabel);
		}
	}

	@And("the user should view Fee Description {string} label")
	public void the_user_should_view_fee_description_label(String ExFeeDescriptionLabel) throws InterruptedException {
		String ActualFeeDescriptionLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateFeeDescriptionLabel();
		if(ActualFeeDescriptionLabel.equals(ExFeeDescriptionLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExFeeDescriptionLabel + ", Actual = " + ActualFeeDescriptionLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExFeeDescriptionLabel + ", Actual = " + ActualFeeDescriptionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExFeeDescriptionLabel + ", Actual: " + ActualFeeDescriptionLabel);
		}
 	}

	@And("the user should view One Time Fees {string} section label")
	public void the_user_should_view_one_time_fees_section_label(String ExOneTimeFeeSectionLabel) throws InterruptedException {
		String ActualOneTimeFeeSectionLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateOneTimeFeeLabel();
		if(ActualOneTimeFeeSectionLabel.equals(ExOneTimeFeeSectionLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExOneTimeFeeSectionLabel + ", Actual = " + ActualOneTimeFeeSectionLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExOneTimeFeeSectionLabel + ", Actual = " + ActualOneTimeFeeSectionLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExOneTimeFeeSectionLabel + ", Actual: " + ActualOneTimeFeeSectionLabel);
		}
	}

	@And("the user should view Early Term Fee {string} label")
	public void the_user_should_view_early_term_fee_label(String ExEarlyTermFeeLabel) throws InterruptedException {
		String ActualEarlyTermFeeLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateEarlyTermFeeLabel();
		if(ActualEarlyTermFeeLabel.equals(ExEarlyTermFeeLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExEarlyTermFeeLabel + ", Actual = " + ActualEarlyTermFeeLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExEarlyTermFeeLabel + ", Actual = " + ActualEarlyTermFeeLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExEarlyTermFeeLabel + ", Actual: " + ActualEarlyTermFeeLabel);
		}
	}

	@And("the user should view Speed Tier {string} label")
	public void the_user_should_view_speed_tier_label(String ExSpeedTierLabel) throws InterruptedException {
		String ActualSpeedTierLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateSpeedTierLabel();
		if(ActualSpeedTierLabel.equals(ExSpeedTierLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExSpeedTierLabel + ", Actual = " + ActualSpeedTierLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSpeedTierLabel + ", Actual = " + ActualSpeedTierLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSpeedTierLabel + ", Actual: " + ActualSpeedTierLabel);
		}
	}

	@And("the user should view Down Speed {string} label")
	public void the_user_should_view_down_speed_label(String ExDownSpeedLabel) throws InterruptedException {
		String ActualDownSpeedLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDownSpeedLabel();
		if(ActualDownSpeedLabel.equals(ExDownSpeedLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExDownSpeedLabel + ", Actual = " + ActualDownSpeedLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDownSpeedLabel + ", Actual = " + ActualDownSpeedLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDownSpeedLabel + ", Actual: " + ActualDownSpeedLabel);
		}
	}

	@And("the user should view Up Speed {string} label")
	public void the_user_should_view_up_speed_label(String ExUpSpeedLabel) throws InterruptedException {
		String ActualUpSpeedLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUpspeedLabel();
		if(ActualUpSpeedLabel.equals(ExUpSpeedLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExUpSpeedLabel + ", Actual = " + ActualUpSpeedLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExUpSpeedLabel + ", Actual = " + ActualUpSpeedLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExUpSpeedLabel + ", Actual: " + ActualUpSpeedLabel);
		}
	}

	@And("the user should view Latency {string} label")
	public void the_user_should_view_latency_label(String ExLatencyLabel) throws InterruptedException {
		String ActualLatencyLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateLatencyLabel();
		if(ActualLatencyLabel.equals(ExLatencyLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExLatencyLabel + ", Actual = " + ActualLatencyLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExLatencyLabel + ", Actual = " + ActualLatencyLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExLatencyLabel + ", Actual: " + ActualLatencyLabel);
		}
	}

	@And("the user should view Data Cap {string} label")
	public void the_user_should_view_data_cap_label(String ExDataCapLabel) throws InterruptedException {
		String ActualDataCapLabel=TestContext.getPageObjectManager().getProductLandingDetailsPage().validateDataCapLabel();
		if(ActualDataCapLabel.equals(ExDataCapLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExDataCapLabel + ", Actual = " + ActualDataCapLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDataCapLabel + ", Actual = " + ActualDataCapLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDataCapLabel + ", Actual: " + ActualDataCapLabel);
		}
	}

	@And("the user should view Unique Plan ID {string} label")
	public void the_user_should_view_unique_plan_id_label(String ExUniquePlanIDLabel) throws InterruptedException {
		String ActualUniquePlanIDLabel= TestContext.getPageObjectManager().getProductLandingDetailsPage().validateUniquePlanIDLabel();
		if(ActualUniquePlanIDLabel.equals(ExUniquePlanIDLabel)) {
			System.out.println(
			        "PASS: Expected = " + ExUniquePlanIDLabel + ", Actual = " + ActualUniquePlanIDLabel);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExUniquePlanIDLabel + ", Actual = " + ActualUniquePlanIDLabel);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExUniquePlanIDLabel + ", Actual: " + ActualUniquePlanIDLabel);
		}
	}

	@And("the user should view Product Data Override {string} label")
	public void the_user_should_view_product_data_override_label(String Exoverride) throws InterruptedException {
		String Actualoverride =TestContext.getPageObjectManager().getProductLandingDetailsPage().validateProductOverrideSection();
		if(Actualoverride.equals(Exoverride)) {
			System.out.println(
			        "PASS: Expected = " + Exoverride + ", Actual = " + Actualoverride);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + Exoverride + ", Actual = " + Actualoverride);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + Exoverride + ", Actual: " + Actualoverride);
		}
	}
}

package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductHistoryLandingDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductHistoryLandingDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext)
	{
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public static By UpdatedByLabel=By.xpath("//span[text()='Updated By']");
	 public static By DetailsScreen=By.xpath("//h2[text()='Details']");
	 public static By ProductDetailsLabel=By.xpath("//h3[text()='Product Details']");
	 public static By ProductNameLabel1=By.xpath("(//dt[text()='Product Name'])[1]");
	 public static By ProductNameLabel2=By.xpath("(//dt[text()='Product Name'])[1]");
	 public static By ProductShortDescriptionLabel=By.xpath("//dt[text()='Product Short Description']");
	 public static By ProductIdLabel=By.xpath("//dt[text()='Product ID']");
	 public static By AllCompaniesLabel=By.xpath("//dt[text()='All Companies']");
	 public static By CompanyLabel=By.xpath("//dt[text()='Company']");
	 public static By AllServiceTypeClassesLabel=By.xpath("//dt[text()='All Service Type Classes']");
	 public static By ServiceTypeClassLabel=By.xpath("//dt[text()='Service Type Class']");
	 public static By CustomerInteractionTypeLabel=By.xpath("//dt[text()='Customer Interaction Type']");
	 public static By AllCustomerInteractionTypeLabel=By.xpath("//dt[text()='All Customer Interaction Type']");
	 public static By ConversionTypeLabel=By.xpath("//dt[text()='Conversion Type']");
	 public static By StandaloneProductLabel=By.xpath("//dt[text()='Standalone Product']");
	 public static By ReleaseLabel=By.xpath("//dt[text()='Release']");
	 public static By ProductCategoryLabel=By.xpath("//dt[text()='Product Category']");
	 public static By ProductDescriptionLabel=By.xpath("//dt[text()='Product Description']");
	 public static By StartDateLabel=By.xpath("//dt[text()='Start Date']");
	 public static By EndDateLabel=By.xpath("//dt[text()='End Date']");
	 public static By MinNetworkSpeedLabel=By.xpath("//dt[text()='Min Network Speed']");
	 public static By MinCadinalitryLabel=By.xpath("//dt[text()='Min Cardinality']");
	 public static By MaxCardinalityLabel=By.xpath("//dt[text()='Max Cardinality']");
	 public static By LegacyIdLabel=By.xpath("//dt[text()='Legacy ID']");
	 public static By PartnerIDLabel=By.xpath("//dt[text()='Partner ID']");
	 public static By AvailabilityLabel=By.xpath("//h3[text()='Availability']");
	 public static By AllSegmentsLabel=By.xpath("//dt[text()='All Segments']");
	 public static By SegmentsLabel=By.xpath("//dt[text()='Segments']");
	 public static By pricingLabel=By.xpath("//h3[text()='Pricing']");
	 public static By PricingTypeLabel=By.xpath("//dt[text()='Pricing Type']");
	 public static By AmountLabel=By.xpath("//dt[text()='Amount']");
	 public static By FloorPriceLabel=By.xpath("//dt[text()='Floor Price']");
	 public static By WebsiteUILabel=By.xpath("//h3[text()='Website UI']");
	 public static By DisplayPriorityLabel=By.xpath("//dt[text()='Display Priority']");
	 public static By CartPriorityLabel=By.xpath("//dt[text()='Cart Priority']");
	 public static By EyebrowLabel=By.xpath("//dt[text()='Eyebrow']");
	 public static By TooltipLabel=By.xpath("//dt[text()='Tooltip']");
	 public static By SubPriceTextLabel=By.xpath("//dt[text()='Sub-Price Text ']");
	 public static By ShowBadgeLabel=By.xpath("//dt[text()='Show Badge']");
	 public static By BadgeTextLabel=By.xpath("//dt[text()='Badge Text']");
	 public static By BadgePriorityLabel=By.xpath("//dt[text()='Badge Priority']");
	 public static By RecommendedLabel=By.xpath("//dt[text()='Recommended']");
	 public static By FeatureBodyLabel=By.xpath("//dt[text()='Feature Body']");
	 public static By FeatureTopicsLabel=By.xpath("//h3[text()='Feature Topics']");
	 public static By NameLabel=By.xpath("//span[text()='Name']");
	 public static By FeatureDisclaimerLabel=By.xpath("//dt[text()='Feature Disclaimer']");
	 public static By OfferLengthLabel=By.xpath("//dt[text()='Offer Length']");
	 public static By BroadbandlabelLabel=By.xpath("//h4[text()='Broadband Label']");
	 public static By MonthlypriceLabel=By.xpath("//dt[text()='Monthly Price']");
	 public static By MonthlyPriceDisclaimerLabel=By.xpath("//dt[text()='Monthly Price Disclaimer']");
	 public static By ProviderMonthlyChargesFeesLabel=By.xpath("//h3[text()='Provider Monthly Charges Fees']");
	 public static By FeeDescriptionLabel=By.xpath("(//span[text()='Fee Description'])[1]");
	 public static By OneTimeFeesLabel=By.xpath("//h3[text()='One TIme Fees']");
	 public static By EarlyTermFeeLabel=By.xpath("//dt[text()='Early Term Fee']");
	 public static By SpeedTierLabel=By.xpath("//dt[text()='Speed Tier']");
	 public static By DownSpeedLabel=By.xpath("//dt[text()='Down Speed']");
	 public static By UpSpeedLabel=By.xpath("//dt[text()='Up Speed']");
	 public static By LatencyLabel=By.xpath("//dt[text()='Latency']");
	 public static By DataCapLabel=By.xpath("//dt[text()='Data Cap']");
	 public static By UniquePlanIdLabel=By.xpath("//dt[text()='Unique Plan ID']");
	 public static By AllChannels=By.xpath("//dt[text()='All Channels']");
	 public static By Channels=By.xpath("//dt[text()='Channel(s)']");
	 public static By ProductPricing=By.xpath("//h3[text()='Product Pricing']");
	 public static By ProductSpecificationHistoryLabel=By.xpath("//h3[text()='Product Specification History']");
	 public static By ProductdataOverrideLandingpageLabel=By.xpath("//h3[text()='Product Data Override']");
	 
	 //Action Methods
	 public String navigateAndValidateDetailsScreen() {

		 return reusableMethods.getText(DetailsScreen);
		}

		public String validateProductDetailsLabel() {
			
			return reusableMethods.getText(ProductDetailsLabel);
		}

		public String validateProductNameLabel() {
			
			return reusableMethods.getText(ProductNameLabel1);
		}

		public String validateProductShortDescriptionLabel() {
			
			return reusableMethods.getText(ProductShortDescriptionLabel);
		}

		public String validateProductIDLabel() {
			
			return reusableMethods.getText(ProductIdLabel);
		}

		public String validateAllCompaniesLabel() {
			
			return reusableMethods.getText(AllCompaniesLabel);
		}

		public String validateCompanyLabel() {
			
			return reusableMethods.getText(CompanyLabel);
		}

		public String validateAllServiceTypeClassesLabel() {
			
			return reusableMethods.getText(AllServiceTypeClassesLabel);
		}

		public String validateServiceTypeClassLabel() {
			
			return reusableMethods.getText(ServiceTypeClassLabel);
		}

		public String validateCustomerInteractionTypeLabel() {
			
			return reusableMethods.getText(AllCustomerInteractionTypeLabel);
		}

		public String validateConversionTypeLabel() {
			
			return reusableMethods.getText(ConversionTypeLabel);
		}

		public String validateStandaloneProductLabel() {
			
			return reusableMethods.getText(StandaloneProductLabel);
		}

		public String validateReleaseLabel() {
			
			return reusableMethods.getText(ReleaseLabel);
		}

		public String validateProductCategoryLabel() {
			
			return reusableMethods.getText(ProductCategoryLabel);
		}

		public String validateProductDescriptionLabel() {
			
			return reusableMethods.getText(ProductDescriptionLabel);
		}

		public String validateStartDateLabel() {
			
			return reusableMethods.getText(StartDateLabel);
		}

		public String validateEndDateLabel() {

			return reusableMethods.getText(EndDateLabel);
		}

		public String validateMinNetworkSpeedLabel() {
			
			return reusableMethods.getText(MinNetworkSpeedLabel);
		}

		public String validateMinCardinalityLabel() {
			
			return reusableMethods.getText(MinCadinalitryLabel);
		}

		public String validateMaxCardinalityLabel() {
			
			return reusableMethods.getText(MaxCardinalityLabel);
		}

		public String validateLegacyIDLabel() {
			
			return reusableMethods.getText(LegacyIdLabel);
		}

		public String validatePartnerIDLabel() {
			
			return reusableMethods.getText(PartnerIDLabel);
		}

		public String validateProductAvailabilityLabel() {
			reusableMethods.ScrollParticularElement(AvailabilityLabel);
			return reusableMethods.getText(AvailabilityLabel);
		}

		public String validateAllSegmentsLabel() {
			
			return reusableMethods.getText(AllSegmentsLabel);
		}

		public String validateSegmentsLabel() {
			
			return reusableMethods.getText(SegmentsLabel);
		}

		public String validateAllChannelsLabel() {
			
			return reusableMethods.getText(AllChannels);
		}

		public String validateChannelsLabel() {
			
			return reusableMethods.getText(Channels);
		}

		public String validateproductPricingLabel() {
			
			return reusableMethods.getText(pricingLabel);
		}

		public String validatePricingTypeLabel() {
			
			return reusableMethods.getText(PricingTypeLabel);
		}

		public String validateAmountLabel() {
			
			return reusableMethods.getText(AmountLabel);
		}

		public String validateFloorPriceLabel() {
			
			return reusableMethods.getText(FloorPriceLabel);
		}

		public String validateUiComponentLabel() {
			
			return reusableMethods.getText(WebsiteUILabel);
		}

		public String validateDisplayPriorityLabel() {
			return reusableMethods.getText(DisplayPriorityLabel);
		}

		public String validateCartPriorityLabel() {
			return reusableMethods.getText(CartPriorityLabel);
		}

		public String validateEyebrowLabel() {
			
			return reusableMethods.getText(EyebrowLabel);
		}

		public String validateToolTipLabel() {
			
			return reusableMethods.getText(TooltipLabel);
		}

		public String validateSubPriceTextLabel() {
			
			return reusableMethods.getText(SubPriceTextLabel);
		}

		public String validateShowBadgeLabel() {
			return reusableMethods.getText(ShowBadgeLabel);
		}

		public String validateBadgeTextLabel() {
			return reusableMethods.getText(BadgeTextLabel);
		}

		public String validateBadgePriorityLabel() {
			
			return reusableMethods.getText(BadgePriorityLabel);
		}

		public String validateRecommendedLabel() {
			
			return reusableMethods.getText(RecommendedLabel);
		}

		public String validateFeatureBodyLabel() {
			
			return reusableMethods.getText(FeatureBodyLabel);
		}

		public String validateFeatureTopicLabel() {
		
			return reusableMethods.getText(FeatureTopicsLabel);
		}

		public String validateNameLabel() {
			reusableMethods.ScrollParticularElement(NameLabel);
			
			return reusableMethods.getText(NameLabel);
		}

		public String validateFeatureDisclaimerLabel() {
			
			return reusableMethods.getText(FeatureDisclaimerLabel);
		}

		public String validateOfferLengthLabel() {
			
			return reusableMethods.getText(OfferLengthLabel);
		}

		public String validateBroadbandLabel() {
			
			return reusableMethods.getText(BroadbandlabelLabel);
		}

		public String validateProductName2Label() {
			
			return reusableMethods.getText(ProductNameLabel2);
		}

		public String validateMonthlyPriceLabel() {
		
			return reusableMethods.getText(MonthlypriceLabel);
		}

		public String validateMontlyPriceDisclaimerLabel() {
			
			return reusableMethods.getText(MonthlyPriceDisclaimerLabel);
		}

		public String validateProviderMontlyChargesLabel() {
			return reusableMethods.getText(ProviderMonthlyChargesFeesLabel);
		}

		public String validateFeeDescriptionLabel() {
			
			return reusableMethods.getText(FeeDescriptionLabel);
		}

		public String validateOneTimeFeeLabel() {
			return reusableMethods.getText(OneTimeFeesLabel);
		}

		public String validateEarlyTermFeeLabel() {
			
			return reusableMethods.getText(EarlyTermFeeLabel);
		}

		public String validateSpeedTierLabel() {
			return reusableMethods.getText(SpeedTierLabel);
		}

		public String validateDownSpeedLabel() {
			return reusableMethods.getText(DownSpeedLabel);
		}

		public String validateUpspeedLabel() {
			
			return reusableMethods.getText(UpSpeedLabel);
		}

		public String validateLatencyLabel() {
			return reusableMethods.getText(LatencyLabel);
		}

		public String validateDataCapLabel() {
			
			return reusableMethods.getText(DataCapLabel);
		}

		public String validateUniquePlanIDLabel(String UniqPlanID) {
			
			return reusableMethods.getText(UniquePlanIdLabel);
		}
		public String validateProductOverrideSection(String Override) {
			return reusableMethods.getText(ProductdataOverrideLandingpageLabel);
		}
}

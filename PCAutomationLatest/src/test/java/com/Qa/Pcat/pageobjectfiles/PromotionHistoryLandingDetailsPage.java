package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionHistoryLandingDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
public PromotionHistoryLandingDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
	this.driver=driver;
	this.reusableMethods=reusableMethods;
	this.testcontext=testcontext;
}

public final By ProductTypeLabel=By.xpath("//dt[text()='Product Type']");
public final By SegmentsLabel=By.xpath("//h3[text()='Segments']");
public final By PromotionsTitle=By.xpath("//h1[text()='Promotions']");
public final By DetailsScreen=By.xpath("//h2[text()='Details']");
public final By PromotionDetailsSectionLabel=By.xpath("//h3[text()='Promotion Details']");
public final By PromotionName=By.xpath("//dt[text()='Promotion Name']");
public final By PromotionShortDescriptionLabel=By.xpath("//dt[text()='Promotion Short Description']");
public final By PromotionID=By.xpath("//dt[text()='Promotion ID']");
public final By AllCompanies=By.xpath("//dt[text()='All Companies']");
public final By Company=By.xpath("//dt[text()='Company']");
public final By AllServiceTypeClasses=By.xpath("//dt[text()='All Service Type Classes']");
public final By ServiceTypeClass=By.xpath("//dt[text()='Service Type Class']");
public final By AllCustomerInteractionType=By.xpath("//dt[text()='All Customer Interaction Type']");
public final By CustomerInteractionType=By.xpath("//dt[text()='Customer Interaction Type']");
public final By ProductType=By.xpath("//dt[text()='Product Type']");
public final By DisplayPriority=By.xpath("//dt[text()='Display Priority']");
public final By CartPriority=By.xpath("//dt[text()='Cart Priority']");
public final By Release=By.xpath("//dt[text()='Release']");
public final By miscellenousOfferSection=By.xpath("//h3[text()='Miscellaneous Offer']");
public final By Offer=By.xpath("//span[text()='Offer']");
public final By Value=By.xpath("//span[text()='Value']");
public final By PromotionType=By.xpath("//dt[text()='Promotion Type']");
public final By IsTermPromotion=By.xpath("//dt[text()='Is Term Promotion']");
public final By DiscountCalculation=By.xpath("//dt[text()='Discount Calculation']");
public final By Discount=By.xpath("//dt[text()='Discount']");
public final By Description=By.xpath("//dt[text()='Description']");
public final By startDate=By.xpath("//dt[text()='Start Date']");
public final By EndDate=By.xpath("//dt[text()='End Date']");
public final By AllChannels=By.xpath("//dt[text()='All Channels']");
public final By Channels=By.xpath("//dt[text()='Channels']");
public final By LegacyID=By.xpath("//dt[text()='Legacy ID']");
public final By PartnerID=By.xpath("//dt[text()='Partner ID']");
public final By MinCardinality=By.xpath("//dt[text()='Min Cardinality']");
public final By MaxCardinality=By.xpath("//dt[text()='Max Cardinality']");
public final By AppliesToSection=By.xpath("//h3[text()='Applies To']");
public final By AllProducts=By.xpath("//dt[text()='All Products']");
public final By Products=By.xpath("//dt[text()='Products']");
public final By ApplyType=By.xpath("//dt[text()='Apply Type']");
public final By IncompatiblePromotions=By.xpath("//dt[text()='Incompatible Promotions']");
public final By RelatedOrCombinedPromotions=By.xpath("//dt[text()='Related/Combined Promotions']");
public final By DropPromtion=By.xpath("//dt[text()='Drop Promotion']");
public final By Dependencies=By.xpath("//h3[text()='Dependencies']");
public final By NoProductDependency=By.xpath("//dt[text()='No product dependency']");
public final By DependsOnProducts=By.xpath("//dt[text()='Depends On Products']");
public final By Segments=By.xpath("//h3[text()='Segments']");
public final By AllSegments=By.xpath("//dt[text()='All Segments']");
public final By AppliesToSegments=By.xpath("//dt[text()='Applies To Segments']");
public final By PromotionOverrideSectionLaningpageLabel=By.xpath("//h3[text()='Promotion Data Override']");


    public String validateProductTypeLabel() {
		return reusableMethods.getText(ProductTypeLabel);
	}

	public String validateSegmentsSection() {
		return reusableMethods.getText(SegmentsLabel);
	}


	public String validateDetailsScreen() {
		return reusableMethods.getText(DetailsScreen);
	}

	public String validatePromotionDetailsSectionLabel() {
		return reusableMethods.getText(PromotionDetailsSectionLabel);
	}

	public String validatePromotionNameLabel() {
		return reusableMethods.getText(PromotionName);
	}

	public String validatePromotionShortDescriptionLable() {
		return reusableMethods.getText(PromotionShortDescriptionLabel);
	}

	public String validatePromotionIDLabel() {
		return reusableMethods.getText(PromotionID);
	}

	public String validateAllCompaniesLabel() {
		return reusableMethods.getText(AllCompanies);
	}

	public String validateCompanyLabel() {
		return reusableMethods.getText(Company);
	}

	public String validateAllServiceTypeClassLabel() {
		return reusableMethods.getText(AllServiceTypeClasses);
	}

	public String validateServiceTypeClassLabel() {
		return reusableMethods.getText(ServiceTypeClass);
	}

	public String validateAllCustomerInteractionTypeLabel() {
		return reusableMethods.getText(AllCustomerInteractionType);
	}

	public String validateCustomerInteractionTypeLabel() {
		return reusableMethods.getText(CustomerInteractionType);
	}
	public String validateCartPriorityLabel() {
		return reusableMethods.getText(CartPriority);
	}

	public String validateDisplayPriorityLabel() {
		return reusableMethods.getText(DisplayPriority);
	}

	public String validateReleaseLabel() {
		return reusableMethods.getText(Release);
	}

	public String validateMiscellenousLabel() {
	
		return reusableMethods.getText(miscellenousOfferSection);
	}

	public String validateOfferLabel() {
		
		return reusableMethods.getText(Offer);
	}

	public String validateValueLabel() {
		return reusableMethods.getText(Value);
	}

	public String validatePromotionTypeLabel() {
		
		return reusableMethods.getText(PromotionType);
	}

	public String validateIsTermPromotionLabel() {
		return reusableMethods.getText(IsTermPromotion);
	}

	public String validateDiscountCalculationLabel() {
		reusableMethods.ScrollParticularElement(DiscountCalculation);
		return reusableMethods.getText(DiscountCalculation);
	}

	public String validateDiscountLabel() {
		return reusableMethods.getText(Discount);
	}

	public String validateDescriptionLabel() {
		return reusableMethods.getText(Description);
	}

	public String validateStartDateLabel() {
		
		return reusableMethods.getText(startDate);
	}

	public String validateEndDateLabel() {
		return reusableMethods.getText(EndDate);
	}

	public String validateAllChannelsLabel() {
		
		return reusableMethods.getText(AllChannels);
	}

	public String validateChannelsLabel() {
				return reusableMethods.getText(Channels);
	}

	public String validateLegacyIdLabel() {
		
		return reusableMethods.getText(LegacyID);
	}

	public String validatePartnerIDLabel() {
		
		return reusableMethods.getText(PartnerID);
	}

	public String validateMinCardinalityLabel() {
		
		return reusableMethods.getText(MinCardinality);
	}

	public String validateMaxCardinality() {
		
		return reusableMethods.getText(MaxCardinality);
	}

	public String validateAppliesToLabel() {
		
		return reusableMethods.getText(AppliesToSection);
	}

	public String validateAllProductsLabel() {
		
		return reusableMethods.getText(AllProducts);
	}

	public String validateProductsLabel() {
		
		return reusableMethods.getText(Products);
	}

	public String validateApplyTypeLabel() {
		
		return reusableMethods.getText(ApplyType);
	}

	public String validateIncompatiblePromotionsLabel() {
		return reusableMethods.getText(IncompatiblePromotions);
	}

	public String validateRelatedCombinedPromotionsLabel() {
		
		return reusableMethods.getText(RelatedOrCombinedPromotions);
	}

	public String validateDropPromotionsLabel() {
		return reusableMethods.getText(DropPromtion);
	}

	public String validateDependsOnSectionLabel() {
		return reusableMethods.getText(Dependencies);
	}

	public String validateNoProductDependencyLabel() {
		return reusableMethods.getText(NoProductDependency);
	}

	public String validateDependsOnProductsLabel() {
		
		return reusableMethods.getText(DependsOnProducts);
	}

	public String validateLocationsLabel() {
		
		return reusableMethods.getText(Segments);
	}

	public String validateAllSegmentsLabel() {
		
		return reusableMethods.getText(AllSegments);
	}

	public String validateAppliesToSegmentLabel() {
		
		return reusableMethods.getText(AppliesToSegments);
	}
	
	public String validatePromotionOverrideSection() {
		
		return reusableMethods.getText(PromotionOverrideSectionLaningpageLabel);
	}
	
}

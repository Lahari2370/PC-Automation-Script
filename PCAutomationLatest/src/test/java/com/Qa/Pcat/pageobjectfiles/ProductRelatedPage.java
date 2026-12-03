package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductRelatedPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductRelatedPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext)
	{
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}

//Related Products Page
	public final By RelatedProductsSection = By.xpath("//h4[text()='Related Products']");
	public final By OfferWithProductsSubSection = By.xpath("//h3[text()='Offer With Prodcts']");
	public final By ProductColumn = By.xpath("//span[text()='Product']");
	public final By RelationshipColumn = By.xpath("//span[text()='Relationship']");
	public final By AddButton_RelatedProducts = By.xpath("//button[text()='Add']");
	public final By CommentsLabelGetApprovalScreen = By.xpath("//label[text()='Approve / Reject Comments']");
	public final By PleaseAorRLabel = By.xpath("//p[text()='Please approve or reject this product']");
	public final By FeatureDisclaimer= By.xpath("//span[text()='Feature Disclaimer']");
	public final By PromoBannerText= By.xpath("//span[text()='Promo Banner Text']");
	public final By HighlightedValueAdds= By.xpath("//span[text()='Highlighted Value Adds']");
	public final By PriceDisclaimer= By.xpath("//span[text()='Price Disclaimer']");
	
	
	//Action Pages
	public String offferWithProductsLabelValidation() {
		return reusableMethods.getText(OfferWithProductsSubSection);
	}

	public String ProductColumnLabelValidation() {
		return reusableMethods.getText(ProductColumn);
	}

	public String relatedProductSectionLabelValidation() {
		return reusableMethods.getText(RelatedProductsSection);
	}

	public String relationshipLabelValidation() {
		return reusableMethods.getText(RelationshipColumn);
	}

	public String FeatureDisclaimerLabelValidation() {
		return reusableMethods.getText(FeatureDisclaimer);
	}
	public String PromoBannerTextsLabelValidation() {
		return reusableMethods.getText(PromoBannerText);
	}
	public String addButton_RelatedProductsLabelValidation() {
		return reusableMethods.getText(AddButton_RelatedProducts);
	}
	public String HighlightedValueAddsLabelValidation() {
		return reusableMethods.getText(HighlightedValueAdds);
	}
}
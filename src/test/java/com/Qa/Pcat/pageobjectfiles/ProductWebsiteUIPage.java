package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductWebsiteUIPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	
	public ProductWebsiteUIPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	public final By WebsiteUIScreen = By.xpath("//h4[text()='Website UI']");
	public final By DisplayPriority = By.xpath("//input[@data-testid='Display Priority:number-input:control']");
	public final By CartPriority = By.xpath("//input[@data-testid='Cart Priority:number-input:control']");
	public final By Eyebrow = By.xpath("//input[@data-testid='Eyebrow:input:control']");
	public final By Tooltip = By.xpath("//input[@data-testid='Tooltip:input:control']");
	public final By SubPriceText = By.xpath("//input[@data-testid='Sub-price Text:input:control']");
	public final By ShowBadge = By.xpath("//label[text()='Show Badge']");
	public final By Recommended = By.xpath("//label[text()='Recommended']");
	public final By Feature_Disclaimerframe = By.xpath("//iframe[contains(@id,'_j341sqqag_ifr')]");
	public final By FeatureDisclaimer = By.xpath("//iframe[contains(@id,'_j341sqqag_ifr')]");
	public final By Feature_BodyFrame = By.xpath("//iframe[contains(@id,'_3pagiqvv8_ifr')]");
	public final By FeatureBody = By.xpath("//body[contains(@data-id,'_3pagiqvv8')]");
	public final By Monthly_Price_Disclaimer = By.xpath("//textarea[@data-testid='Monthly Price Disclaimer:text-area:control']");
	public final By Early_Term_Fee = By.xpath("//input[@data-testid='Early Term Fee:input:control']");
	public final By speed_Tier = By.xpath("//input[@data-testid='Speed Tier:input:control']");
	public final By Downspeed = By.xpath("//input[@data-testid='DownSpeed:input:control']");
	public final By UpSpeed = By.xpath("//input[@data-testid='UpSpeed:input:control']");
	public final By Latency = By.xpath("//input[@data-testid='Latency:input:control']");
	public final By DataCap = By.xpath("//input[@data-testid='Data Cap:input:control']");
	public final By BadgeTextField = By.xpath("//input[@data-testid='Badge Text:input:control']");
	public final By BadgeTextPriority = By.xpath("//select[@data-testid='Badge Priority:select:control']");
	public final By AddFeatureButton = By.xpath("//button[text()='Add Feature']");
	public final By FeatureTopicBodyFrame = By.xpath("//iframe[@id='_mzw7yg63j_ifr']");
	public final By FeatureTopicBody = By.xpath("//body[@data-id='_mzw7yg63j']");
	public final By OfferLength = By.xpath("//input[@data-testid='Offer Length:input:control']");
	public final By clickonShowBadge = By.xpath(" //label[text()='Show Badge']");
	public final By ClickOnAddOTF = By.xpath("//button[@class=\\\"sc-bqWxrE fcyclL\\\" and text()='Add One Time Fees']");
	public final By ClickOnAddPMC = By.xpath("//button[@class=\\\"sc-bqWxrE fcyclL\\\" and text()='Add Provider Monthly Charges & Fees']");
	public final By FeeDescPMC = By.xpath("//div[contains(@aria-label,'Provider Monthly Charges & Fees')] //input[@data-testid='Fee Description:input:control']");
	public final By pricePMC = By.xpath("//div[contains(@aria-label,'Provider Monthly Charges & Fees')]//div//input[@data-testid='Price:currency-input:control']");
	public final By FeeDescOTF = By.xpath("//div[contains(@aria-label,'One Time Fees')] //div//input[@data-testid='Fee Description:input:control']");
	public final By priceOTF = By.xpath("//div[contains(@aria-label,'One Time Fees')] //span//input[@data-testid='Price:currency-input:control']");
	// Override Section
	public final By AddOfferDataOverridePro = By.xpath("//button[text()='Add Offer Data Override']");
	public final By PriorityOverridePro = By.xpath("//input[@data-testid='Priority:number-input:control']");
	public final By TypeDropdownpro = By.xpath("//select[@data-testid='Type:select:control']");
	public final By TypeDropdownValuespro = By.xpath("//select[@data-testid='Type:select:control']//option");
	public final By FieldDropdownpro = By.xpath("//select[@data-testid='Field:select:control']");
	public final By FieldDropdownValuespro = By.xpath("//select[@label='Field']//option");
	public final By ValueforValuepro = By.xpath("//textarea[@data-testid='Value:text-area:control']");
	public final By SegmentDropdownOverridepro = By.xpath("//input[@data-testid='Applies To Segments:combo-box:control']");
	public final By SegmentLists = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOf
	public final By SubmitOverridepro = By.xpath("//button[text()='Submit']");
	public final By GoToReviewButton = By.xpath("//button[text()='Go to Review']");
	
	
	//Labels Locators 
	public final By DisplayPriorityLabel = By.xpath("//label[text()='Display Priority']");
	public final By CartPriorityLabel = By.xpath("//label[text()='Cart Priority']");
	public final By EyebrowLabel = By.xpath("//label[text()='Eyebrow']");
	public final By TooltipLabel = By.xpath("//label[text()='Tooltip']");
	public final By SubpricetextLabel = By.xpath(" //label[text()='Sub-price Text']");
	public final By ShowBadgeCheckBoxLabel = By.xpath(" //label[text()='Show Badge']");
	public final By BadgeTextLabel = By.xpath(" //label[text()='Badge Text']");
	public final By BadgePriorityDropdownLabel = By.xpath(" //label[text()='Badge Priority']");
	public final By RecommendedCheckboxLabel = By.xpath(" //label[text()='Recommended']");
	public final By FeatureTopicsLabel = By.xpath("//h3[text()='Feature Topics']");
	public final By FeatureBodyLabel = By.xpath(" //span[text()='Feature Body']");
	public final By AddfeatureforTopicbodyLabel = By.xpath(" //button[text()='Add Feature']");
	public final By OfferLengthLabel = By.xpath(" //label[text()='Offer Length']");
	public final By FeatureDisclaimerLabel = By.xpath("//span[text()='Feature Disclaimer']");
	public final By BoardbandLabel = By.xpath("//span[text()='Broadband Label']");
	public final By ProductnameLabel = By.xpath("//label[text()='Product Name']");
	public final By MonthlyPriceLabel = By.xpath("//label[text()='Monthly Price']");
	public final By MonthlyPriceDisclaimerLabel = By.xpath("//label[text()='Monthly Price Disclaimer']");
	public final By ProviderMonthlyChargeLabel = By.xpath("//h3[text()='Provider Monthly Charges & Fees']");
	public final By AddProviderMonthlyChargeButtonLabel = By.xpath("//button[text()='Add Provider Monthly Charges & Fees']");
	public final By FeeDescriptionLAbelPMC = By.xpath("//span[text()='Fee Description']");
	public final By PricePMC = By.xpath("//span[text()='Price']");
	public final By OneTimeFeesLabel = By.xpath("//h3[text()='One Time Fees'");
	public final By AddOneTimeFeesButtonLabel = By.xpath("//button[text()='Add One Time Fees']");
	public final By FeeDescriptionLAbelOTF = By.xpath("(//span[text()='Fee Description'])[2]");
	public final By PriceOTF = By.xpath("(//span[text()='Price'])[2]");
	public final By EarlyTermFeeLabel = By.xpath("//label[text()='Early Term Fee']");
	public final By SpeedTierLabel = By.xpath("//label[text()='Speed Tier']");
	public final By DownSpeedLabel = By.xpath("//label[text()='DownSpeed']");
	public final By UpSpeedLabel = By.xpath("//label[text()='UpSpeed']");
	public final By LatencyLabel = By.xpath("//label[text()='Latency']");
	public final By DatacapLabel = By.xpath("//label[text()='Data Cap']");
	public final By UniquePlanIDLabel = By.xpath("//label[text()='Unique Plan ID']");
	public final By gotoreviewLabel = By.xpath("//button[text()='Go to Review']");
	public final By ProductOverrideSectionLabel = By.xpath("//h3[text()='Product Data Override']");
	public final By PrioityOverrideLabel = By.xpath("//label[text()='Priority']");
	
	
	//Error Validation 
	public final By CartPriorityErrorMge = By.xpath("//div[@data-testid='Cart Priority:number-input:info' and text()='Cannot be blank']");
	public final By DisplayPriorityErrorMge = By.xpath("//div[@data-testid='Display Priority:number-input:info' and text()='Cannot be blank']");
	
	//Action Methods
	public void clickonShowBadgeCheckbox() throws IOException {
		reusableMethods.clickOnButton(clickonShowBadge);
	}

	public void clickOnOTF() throws IOException {
		reusableMethods.clickOnButton(ClickOnAddOTF);
	}

	public void clickOnAddPMC() throws IOException {
		reusableMethods.clickOnButton(ClickOnAddPMC);
	}

	public void enterValueFeeDesPMC(String des) throws IOException {
		reusableMethods.sendKeysWithJavaScript(driver, FeeDescPMC, des);
	}

	public void enterValuepricePMC(String des) throws IOException {
		reusableMethods.sendKeysWithJavaScript(driver, pricePMC, des);
	}

	public void enterValueFeeDesOTF(String des) throws IOException {
		reusableMethods.ScrollParticularElement(FeeDescOTF);
		reusableMethods.waitForElementVisible(FeeDescOTF);
		reusableMethods.sendKeysWithJavaScript(driver, FeeDescOTF, des);
	}

	public void enterValuepriceOTF(String price) throws IOException {
		reusableMethods.waitForElementVisible(priceOTF);
		reusableMethods.sendKeysWithJavaScript(driver, priceOTF, price);
	}
	/*
	 * public void EnterValuetoFeatureBody(String featureBody) {
	 * 
	 * cm_Utls.handleFrame(driver, CreateProduct_Locators.Feature_BodyFrame);
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * js.executeScript("arguments[0].scrollIntoView();",
	 * CreateProduct_Locators.Feature_BodyFrame);
	 * CreateProduct_Locators.FeatureBody.sendKeys(featureBody);
	 * cm_Utls.switchToDefaultContent(driver); }
	 */
//    public void clickOnAddFrameButton()
//    {
//    	CreateProduct_Locators.AddFeatureButton.click();
//    }
//     
//    public void EnterValuetoFeatureTopics(String featureTopics)
//    {
//    	cm_Utls.handleFrame(driver,CreateProduct_Locators.FeatureTopicBodyFrame);
//    	CreateProduct_Locators.FeatureTopicBody.sendKeys(featureTopics);
//    	cm_Utls.switchToDefaultContent(driver);
//    }
	public void enterOfferLength(String offer_length) throws IOException {
		reusableMethods.enterText(OfferLength, offer_length);
		reusableMethods.clickOnButton(OfferLength);
	}

	/*
	 * public void featureDisclaimer(String featureDisclaimer) {
	 * cm_Utls.handleFrame(driver,CreateProduct_Locators.Feature_Disclaimerframe);
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * js.executeScript("arguments[0].scrollIntoView();",
	 * CreateProduct_Locators.Feature_Disclaimerframe);
	 * CreateProduct_Locators.FeatureDisclaimer.sendKeys(featureDisclaimer);
	 * cm_Utls.switchToDefaultContent(driver); }
	 */
	public void enterEarlyTermFee(String earlyTermFee) throws IOException {
		reusableMethods.enterText(Early_Term_Fee, earlyTermFee);
	}

	public void enterSpeedTier(String speedtier) throws IOException {
		reusableMethods.enterText(speed_Tier, speedtier);
	}

	public void enterDownSpeed(String downSpeed) throws IOException {
		reusableMethods.enterText(Downspeed, downSpeed);
	}

	public void enterUpSpeed(String upSpeed) throws IOException {
		reusableMethods.enterText(UpSpeed, upSpeed);
	}

	public void enterDataCap(String dataCap) throws IOException {
		
		reusableMethods.enterText(DataCap, dataCap);
	}

	public void enterLatency(String latency) throws IOException {
		reusableMethods.enterText(Latency, latency);
	}

	public void enterCartpriority(String cartpriority) throws IOException {
		reusableMethods.enterText(CartPriority, cartpriority);
	}

	public void enterDisplaypriority(String displaypriority) throws IOException {
		reusableMethods.enterText(DisplayPriority, displaypriority);
	}

	public void enterEyebrow(String eyebrow) throws IOException {
		reusableMethods.enterText(Eyebrow, eyebrow);
	}

	public void enterTooltip(String tooltip) throws IOException {
		reusableMethods.enterText(Tooltip, tooltip);
	}

	public void enterSubtextprice(String subtextprice) throws IOException {
		reusableMethods.enterText(SubPriceText, subtextprice);
	}

	public void clickonrecommended() throws IOException {
		reusableMethods.clickOnButton(Recommended);
	}
	public void clickonShowBadge() throws IOException {
		reusableMethods.clickOnButton(ShowBadge);
	}
	public void goToReviewButton() throws IOException {
		reusableMethods.clickOnButton(GoToReviewButton);
	}
	public void ClickonAddOfferDataOverride() {
		reusableMethods.ScrollParticularElement(AddOfferDataOverridePro);
		reusableMethods.clickOnButton(AddOfferDataOverridePro);
	}

	public void EnterPriorityOR(String Priority) throws IOException {
		reusableMethods.enterText(PriorityOverridePro, Priority);
	}

	public void selectTypeValueFromDropdown(String Type) {
		reusableMethods.clickOnButton(TypeDropdownpro);
		reusableMethods.handleDynamicDropdown(driver, TypeDropdownValuespro, Type);
		//reusableMethods.Escape(driver);
		reusableMethods.clickOnButton(TypeDropdownpro);
	}

	public void EnterValue(String value) {
		reusableMethods.enterText(ValueforValuepro, value);
	}

	public void selectFieldValue(String Field) throws InterruptedException {
		reusableMethods.waitForElementToBeClickable(FieldDropdownpro);
		reusableMethods.clickOnButton(FieldDropdownpro);
		Thread.sleep(2000);
		reusableMethods.handleDynamicDropdown(driver, FieldDropdownValuespro, Field);
	}
	public void selectSegmentOverrideSession(String segmentName) throws InterruptedException, AWTException {
		reusableMethods.waitForElementVisible(SegmentDropdownOverridepro);
		reusableMethods.clickOnButton(SegmentDropdownOverridepro);
		if(testcontext.SegmentNameWithDate==null) {
			String SegmentWithDate = reusableMethods.appendCurrentDate(segmentName);
			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, segmentName);
		}
		else {
			reusableMethods.handleDynamicDropdownWithTyping(SegmentDropdownOverridepro, SegmentLists, testcontext.SegmentNameWithDate);
		}
		reusableMethods.clickOnTab();
	}

	public void ClickonSubmitPro() throws IOException, InterruptedException {
		reusableMethods.clickOnButton(SubmitOverridepro);
	Thread.sleep(3000);
	}
	public String websiteUILabelValidation() {
		return reusableMethods.getText(WebsiteUIScreen);
	}

	public String displayPriorityLabelValidation() {
		return reusableMethods.getText(DisplayPriorityLabel);
	}

	public String cartPriorityLabelValidation(String cp) {
		return reusableMethods.getText(CartPriorityLabel);
	}

	public String eyebrowLabelValidation(String eb) {
		return reusableMethods.getText(EyebrowLabel);
	}

	public String toolTipLabelValidation() {
		return reusableMethods.getText(TooltipLabel);
	}

	public String subPriceTextLabelValidation() {
		return reusableMethods.getText(SubpricetextLabel);
	}

	public String showBadgeCheckboxLabelValidation() {
		return reusableMethods.getText(ShowBadgeCheckBoxLabel);
	}

	public String badgeTextLabelValidation() {
		return reusableMethods.getText(BadgeTextLabel);
	}

	public String badgePriorityLabelValidation() {
		return reusableMethods.getText(BadgePriorityDropdownLabel);
	}

	public String recommendedCheckboxLabelValidation() {
		return reusableMethods.getText(RecommendedCheckboxLabel);
	}

	public String featureBodyLabelValidation() {
		return reusableMethods.getText(FeatureBodyLabel);
	}

	public String FeatureTopicLabelValidation() {
		return reusableMethods.getText(FeatureTopicsLabel);
	}

	public String addfeatureforTopicbodyButtonLabelValidation() {
		return reusableMethods.getText(AddfeatureforTopicbodyLabel);
	}

	public String offerLengthLabelValidation() {
		return reusableMethods.getText(OfferLengthLabel);
	}

	public String productnameLabelValidation() {
		return reusableMethods.getText(ProductnameLabel);
	}

	public String featureDisclaimerLabelValidation() {
		return reusableMethods.getText(FeatureDisclaimerLabel);
	}

	public String BroadbandLabelValidation() {

		return reusableMethods.getText(BoardbandLabel);
	}

	public String monthlyPriceLabelValidation() {
		return reusableMethods.getText(MonthlyPriceLabel);
	}

	public String monthlyPriceDisclaimerLabelValidation() {
		return reusableMethods.getText(MonthlyPriceDisclaimerLabel);
	}

	public String providerMonthlyChargerAndFeesLabelValidation() {

		return reusableMethods.getText(ProviderMonthlyChargeLabel);
	}

	public String addbuttonproviderMonthlyChargerAndFeesLabelValidation() {
		return reusableMethods.getText(AddProviderMonthlyChargeButtonLabel);
	}

	public String descriptionProviderMonthlyChargerAndFeesLabelValidation() {
		return reusableMethods.getText(FeeDescriptionLAbelPMC);
	}

	public String priceProviderMonthlyChargerAndFeesLabelValidation() {
		return reusableMethods.getText(PricePMC);
	}

	public String oneTimeFeesLabelValidation() {
		return reusableMethods.getText(OneTimeFeesLabel);
	}

	public String decriptionOneTimeFeesLabelValidation() {
		return reusableMethods.getText(FeeDescriptionLAbelOTF);
	}

	public String priceOneTimeFeesLabelValidation() {
		return reusableMethods.getText(PriceOTF);
	}

	public String earlyTermFeeLabelValidation() {
		return reusableMethods.getText(EarlyTermFeeLabel);
	}

	public String speedTierLabelValidation() {
		return reusableMethods.getText(SpeedTierLabel);
	}

	public String downSpeedLabelValidation() {
		return reusableMethods.getText(DownSpeedLabel);
	}

	public String upSpeedLabelValidation() {
		return reusableMethods.getText(UpSpeedLabel);
	}

	public String lagencyLabelValidation() {
		
		return reusableMethods.getText(LatencyLabel);
	}

	public String dataCapLabelValidation() {
		return reusableMethods.getText(DatacapLabel);
	}

	public String uniquePlanIDLabelValidation() {
		return reusableMethods.getText(UniquePlanIDLabel);
	}

	public String goToReviewLabelValidation() {
		return reusableMethods.getText(gotoreviewLabel);
	}
	public String validateOverrideSectionforProduct() {
		reusableMethods.ScrollParticularElement(ProductOverrideSectionLabel);
		return reusableMethods.getText(ProductOverrideSectionLabel);
	}
	
	//Error Validation
	public String validateCartPriorityErrorMge() {
		reusableMethods.ScrollParticularElement(CartPriority);
		return reusableMethods.getText(CartPriorityErrorMge);
	}
	public String validateDisplayPriorityErrorMge() {
		return reusableMethods.getText(DisplayPriorityErrorMge);
	}
	
}

package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ElementActions;
import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class ProductDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public ProductDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	// CreateProduct_Locators
		
		public final By ProdDetailsSreen = By.xpath("//h4[contains(text(),'Product Details')]");
		public final By Allcompanies = By.xpath("//label[text()='All Companies']");
		public final By Companydropdownbutton = By.xpath("//div[@id='_ps7w4kfxm-combobox']/..//button[@class='sc-bqWxrE ccEyAO']");
		public final By AllServiceTypeClasses = By.xpath("//label[text()='All Service Type Classes']");
		public final By CustomerInteractionTypeDropdown = By.xpath("//select[@data-testid='Customer Interaction Type:select:control']");
		public final By AllCustomerInteractionTypeCB = By.xpath("//label[text()='All Customer Interaction Type']");
		public final By ProductTypeDrowpdown = By.xpath("//label[@data-testid='Product Type:combo-box:label']");
		public final By ProductTypeDrowpdownlabel = By.xpath("//label[text()='Product Type']");
		public final By StandaloneProduct = By.xpath("//label[contains(text(),'Standalone Product')]");
		public final By ProductShortTermDescription = By.xpath("//label[text()='Product Short Description']/parent::div/following-sibling::input");
		public final By ProductNameField = By.xpath("//input[@data-testid='Product Name:input:control']");
		public final By ProductName = By.xpath("//label[text()='Product Name']/parent::div/following-sibling::input");
		public final By ProductDescriptionBox = By.cssSelector("iframe.tox-edit-area__iframe");
		public final By ProductDescription = By.cssSelector("#tinymce");
		public final By NextButton = By.xpath("//button[text()='Next']");
		public final By MinNetworkSpeed = By.xpath("//input[@data-testid='Min Network Speed:number-input:control']");
		public final By LegacyID = By.xpath("//input[@data-testid='Legacy ID:input:control']");
		public final By PartnerID = By.xpath("//input[@data-testid='Partner ID:input:control']");
		public final By ProductCategory=By.xpath("//input[@data-testid='Product Category:combo-box:control']");
		public final By ProductCategoryDropdownvalues=By.xpath("//li[@mode='single-select']");
		
		
		//Product Details page Label locators
		public final By DefineProductStageLabel = By.xpath("//span[text()='Define Product']");
		public final By AllCompaniesCheckboxLabel = By.xpath("//label[text()='All Companies']");
		public final By CompanydropdownLabel = By.xpath("//label[text()='Company']");
		public final By AllserviceCheckboxLabel = By.xpath("//label[text()='All Service Type Classes']");
		public final By ServiceTypedropdownLabel = By.xpath("//label[text()='Service Type Class']");
		public final By CustomerInteractionTypeLabel = By.xpath("//label[text()='Customer Interaction Type']");
		public final By AllCustomer_InteractionType_Checkbox_label = By.xpath("//label[text()='All Customer Interaction Type']");
		public final By Customer_InteractionType_Drowpdown_Values = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']");
		public final By StandaloneCheckboxlabel = By.xpath("//label[text()='Standalone Product']");
		public final By ProductIDLabel = By.xpath("//label[text()='Product ID']");
		public final By ProductShortDescriptionLabel = By.xpath("//label[text()='Product Short Description']");
		public final By ProductNameLabel = By.xpath("//label[text()='Product Name']");
		public final By ProductCategorylabel = By.xpath("//label[text()='Product Category']");
		public final By ReleaseLabel = By.xpath("//label[text()='Release']");
		public final By ProductDescriptionLabel = By.xpath("//span[text()='Product Description']");
		public final By StartdateLabel = By.xpath("//legend[text()='Start Date']");
		public final By EndDateLabel = By.xpath("//legend[text()='End Date']");
		public final By MinNetworkSpeedLabel = By.xpath("//label[text()='Min Network Speed']");
		public final By MinCardinalityLabel = By.xpath("//label[text()='Min Cardinality']");
		public final By MaxCardinalityLabel = By.xpath("//label[text()='Max Cardinality']");
		public final By LegacyIDLabel = By.xpath("//label[text()='Legacy ID']");
		public final By PartnerIDLabel = By.xpath("//label[text()='Partner ID']");
		public final By CloseWithoutSavingLabel = By.xpath("//button[text()='Close without Saving']");
		public final By SaveForLaterLabel = By.xpath("//button[text()='Save for later']");
		
		//Action Methods
		public String validateProdDetailsHeading() {
		return reusableMethods.getText(ProdDetailsSreen);
		}

		public void clickOnallCompaniesCheckBox() {
			reusableMethods.ClickByJavaScript_Executor(Allcompanies);
		}

		public void clickOnAllserviceTypeClassesCheckbox() throws IOException {
			// CreateProduct_Locators.AllServiceTypeClasses.click();
			//ElementActions.click(driver, AllServiceTypeClasses, StepTracker.getStep(), env);
			reusableMethods.clickOnButton(AllServiceTypeClasses);
		}

		public void selectCustomerInteractionType(String drop_Value) {
			/*
			 * WebElement dropdownElement = CustomerInteractionType; Select select = new
			 * Select(dropdownElement); select.selectByVisibleText(drop_Value);
			 */
			reusableMethods.selectTextOnDropDown(CustomerInteractionTypeDropdown, drop_Value);
		}

		public void clickAllCustomerInteractionTypeCheckbox() throws IOException {
			// CreateProduct_Locators.AllCustomerInteractionTypeCB.click();
			//ElementActions.click(driver, ProductRelatedPage.AllCustomerInteractionTypeCB, StepTracker.getStep(), env);
			reusableMethods.clickOnButton(AllCustomerInteractionTypeCB);
		}

		public void clickOnstandaloneProductCheckbox() throws IOException {
			/*
			 * StandaloneProduct.click(); ElementActions.click(driver,
			 * ProductRelatedPage.StandaloneProduct, StepTracker.getStep(), env);
			 */
			reusableMethods.clickOnButton(StandaloneProduct);
		}

		public void EnterproductShortTermDesData(String ProductShortDescription) throws IOException {
			// CreateProduct_Locators.ProductShortTermDescription.sendKeys(string);
			/*
			 * ElementActions.sendKeys(driver,
			 * ProductRelatedPage.ProductShortTermDescription, string,
			 * StepTracker.getStep(), string);
			 */
			reusableMethods.enterText(ProductShortTermDescription, ProductShortDescription);
		}

		public void productName(String productName) throws IOException {
			// CreateProduct_Locators.ProductName.sendKeys(ProductName);
			// Take the value of Product Name and store it attach the current date at the
			 String ProductNameWithCurrentDate= reusableMethods.appendCurrentDate(productName);
			 testcontext.ProductNameWithDate =ProductNameWithCurrentDate;
			reusableMethods.enterText(ProductName, testcontext.ProductNameWithDate);
		}
		
//		String SegmentNameWithCurrentDate = reusableMethods.appendCurrentDate(segmentname);
//		testcontext.SegmentNameWithDate = SegmentNameWithCurrentDate;
//		reusableMethods.enterText(SegmentNameField, testcontext.SegmentNameWithDate);
		
		public void enterProdutDescription(String productDescription) throws IOException {
			reusableMethods.handleFrame(driver, ProductDescriptionBox);
			/*
			 * cm_Utls.handleFrame(driver, ProductRelatedPage.ProductDescriptionBox); //
			 * CreateProduct_Locators.ProductDescription.sendKeys(ProductDescription);
			 * ElementActions.sendKeys(driver, ProductRelatedPage.ProductDescription,
			 * ProductDescription, StepTracker.getStep(), ProductDescription);
			 */
			//reusableMethods.clickOnButton(ProductDescription);
			reusableMethods.enterText(ProductDescription, productDescription);
			reusableMethods.switchToParentFrame(driver);
		}

		public void enterMinNetworkSpeed(String networkspeed) throws IOException {
			// CreateProduct_Locators.MinNetworkSpeed.sendKeys(networkspeed);
			/*
			 * ElementActions.sendKeys(driver, ProductRelatedPage.MinNetworkSpeed,
			 * networkspeed, StepTracker.getStep(), networkspeed);
			 */
			reusableMethods.enterText(MinNetworkSpeed, networkspeed);
		}

		public void enterLegacyID(String legacyID) throws IOException {
			// CreateProduct_Locators.LegacyID.sendKeys(legacyID);
			//ElementActions.sendKeys(driver, ProductRelatedPage.LegacyID, legacyID, StepTracker.getStep(), legacyID);
			reusableMethods.enterText(LegacyID, legacyID);
		}

		public void enterPartnerID(String partnerID) throws IOException {
			// CreateProduct_Locators.PartnerID.sendKeys(partnerID);
			//ElementActions.sendKeys(driver, ProductRelatedPage.PartnerID, partnerID, StepTracker.getStep(), partnerID);
			reusableMethods.enterText(PartnerID, partnerID);
		}

		public void selectProductCategory(String Productcategory) throws InterruptedException, AWTException {
			/*
			 * ProductRelatedPage.Productcategory.click();
			 * cm_Utls.handleDynamicDropdown(ProductRelatedPage.productCategoryValues,
			 * ProductCategory); ElementActions.highlightElement(driver,
			 * ProductRelatedPage.Productcategory);
			 */
			reusableMethods.clickOnButton(ProductCategory);
			reusableMethods.handleDynamicDropdownWithTyping(ProductCategory,ProductCategoryDropdownvalues,Productcategory);
			//reusableMethods.clickOnTab();
		}
		public void clickOnNext() throws IOException {
			// CreateProduct_Locators.NextButton.click();
			//ElementActions.click(driver, ProductRelatedPage.NextButton, StepTracker.getStep(), env);
			reusableMethods.clickOnButton(NextButton);
		}
		
		// Field Validations Assertion
		public String companyDropdownLabelValidation() {
			/*
			 * Assert.assertTrue(ProductRelatedPage.CompanydropdownLabel.isDisplayed(),
			 * com); Assert.assertEquals(ProductRelatedPage.CompanydropdownLabel.getText(),
			 * com);
			 */
			return reusableMethods.getText(CompanydropdownLabel);
		}

		public String AllServiceTypeClassCheckboxLabelValidation() {
			/*
			 * Assert.assertTrue(ProductRelatedPage.AllserviceCheckboxLabel.isDisplayed(),
			 * astc);
			 * Assert.assertEquals(ProductRelatedPage.AllserviceCheckboxLabel.getText(),
			 * astc);
			 */
			return reusableMethods.getText(AllserviceCheckboxLabel);
		}

		public String productTypeDropdownLabelValidation() {
			/*
			 * Assert.assertTrue(ProductRelatedPage.ProductTypeDrowpdownlabel.isDisplayed(),
			 * contype);
			 * Assert.assertEquals(ProductRelatedPage.ProductTypeDrowpdownlabel.getText(),
			 * contype);
			 */
			return reusableMethods.getText(ProductTypeDrowpdownlabel);
		}

		public String allcompaniesLabelValidation() {
			/*
			 * Assert.assertTrue(ProductRelatedPage.AllCompaniesCheckboxLabel.isDisplayed(),
			 * ac);
			 * Assert.assertEquals(ProductRelatedPage.AllCompaniesCheckboxLabel.getText(),
			 * ac);
			 */
			return reusableMethods.getText(Allcompanies);
		}

		public String validateAllCustomerInteractionTypeLabel() {
			//Assert.assertTrue(ProductRelatedPage.AllCustomer_InteractionType_Checkbox_label.isDisplayed());
			//Assert.assertEquals(ProductRelatedPage.AllCustomer_InteractionType_Checkbox_label.getText(),AllCustomerInteraction);
			return reusableMethods.getText(AllCustomer_InteractionType_Checkbox_label);
		}

		public String ServiceTypeClassDropdownLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ServiceTypedropdownLabel.isDisplayed(), stcdd);
			//Assert.assertEquals(ProductRelatedPage.ServiceTypedropdownLabel.getText(), stcdd);
			return reusableMethods.getText(ServiceTypedropdownLabel);
		}

		public void selectInteractionValue(String InteractionType) throws InterruptedException {
			//ProductRelatedPage.CustomerInteractionTypeDrowpdown.click();
			//cm_Utls.handleDynamicDropdown(ProductRelatedPage.Customer_InteractionType_Drowpdown_Values,InteractionType);
			reusableMethods.clickOnButton(CustomerInteractionTypeDropdown);
			reusableMethods.handleDynamicDropdownWithTyping(CustomerInteractionTypeDropdown, Customer_InteractionType_Drowpdown_Values, InteractionType);
		}

		public String customerInteractionTypeDropdownLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.CustomerInteractionTypeDrowpdown.isDisplayed(), citdd);
			//Assert.assertEquals(ProductRelatedPage.CustomerInteractionTypeDrowpdown.getText(), citdd);
			 return reusableMethods.getText(CustomerInteractionTypeLabel);
		}

		public String standaloneCheckboxLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.StandaloneCheckboxlabel.isDisplayed(), sac);
			//Assert.assertEquals(ProductRelatedPage.StandaloneCheckboxlabel.getText(), sac);
			return reusableMethods.getText(StandaloneCheckboxlabel);
		}

		public String productIDLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ProductIDLabel.isDisplayed(), proID);
			//Assert.assertEquals(ProductRelatedPage.ProductIDLabel.getText(), proID);
			return reusableMethods.getText(ProductIDLabel);
		}

		public String productShortDescripLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ProductShortDescriptionLabel.isDisplayed(), shortdes);
			//Assert.assertEquals(ProductRelatedPage.ProductShortDescriptionLabel.getText(), shortdes);
			return reusableMethods.getText(ProductShortDescriptionLabel);
		}

		public String productNameLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ProductNameLabel.isDisplayed(), Name);
			//Assert.assertEquals(ProductRelatedPage.ProductNameLabel.getText(), Name);
			return reusableMethods.getText(ProductNameLabel);
		}

		public String releaseLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ReleaseLabel.isDisplayed(), citdd);
			//Assert.assertEquals(ProductRelatedPage.ReleaseLabel.getText(), citdd);
			return reusableMethods.getText(ReleaseLabel);
		}

		public String productCategoryLabelValidation() {
			//cm_Utls.ScrollToView(ProductRelatedPage.ProductCategorylabel);
			reusableMethods.ScrollParticularElement(ProductCategorylabel);
			//Assert.assertTrue(ProductRelatedPage.ProductCategorylabel.isDisplayed(), procate);
			//Assert.assertEquals(ProductRelatedPage.ProductCategorylabel.getText(), procate);
			return reusableMethods.getText(ProductCategorylabel);
		}

		public String productdescripLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.ProductDescriptionLabel.isDisplayed(), citdd);
			//Assert.assertEquals(ProductRelatedPage.ProductDescriptionLabel.getText(), citdd);
			return reusableMethods.getText(ProductDescriptionLabel);
		}

		public String startDateLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.StartdateLabel.isDisplayed(), date);
			//Assert.assertEquals(ProductRelatedPage.StartdateLabel.getText(), date);
			return reusableMethods.getText(StartdateLabel);
		}

		public String endDateLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.EndDateLabel.isDisplayed(), date);
			//Assert.assertEquals(ProductRelatedPage.EndDateLabel.getText(), date);
			return reusableMethods.getText(EndDateLabel);
		}

		public String minNetworkSpeedLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.MinNetworkSpeedLabel.isDisplayed(), netspeed);
			//Assert.assertEquals(ProductRelatedPage.MinNetworkSpeedLabel.getText(), netspeed);
			return reusableMethods.getText(MinNetworkSpeedLabel);
		}

		public String minCardinalityLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.MinCardinalityLabel.isDisplayed(), min);
			//Assert.assertEquals(ProductRelatedPage.MinCardinalityLabel.getText(), min);
			return reusableMethods.getText(MinCardinalityLabel);
		}

		public String maxCardinalityLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.MaxCardinalityLabel.isDisplayed(), max);
			//Assert.assertEquals(ProductRelatedPage.MaxCardinalityLabel.getText(), max);
			return reusableMethods.getText(MaxCardinalityLabel);
		}

		public String legacyIDLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.LegacyIDLabel.isDisplayed(), id);
			//Assert.assertEquals(ProductRelatedPage.LegacyIDLabel.getText(), id);
			return reusableMethods.getText(LegacyIDLabel);
		}

		public String partnerIDLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.PartnerIDLabel.isDisplayed(), id);
			//Assert.assertEquals(ProductRelatedPage.PartnerIDLabel.getText(), id);
			return reusableMethods.getText(PartnerIDLabel);
		}

		public String closeWithoutSavingLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.CloseWithoutSavingLabel.isDisplayed(), cws);
			//Assert.assertEquals(ProductRelatedPage.CloseWithoutSavingLabel.getText(), cws);
			return reusableMethods.getText(CloseWithoutSavingLabel);
		}

		public String saveForLaterLabelValidation() {
			//Assert.assertTrue(ProductRelatedPage.SaveforlaterbuttonLabel.isDisplayed(), sfl);
			//Assert.assertEquals(ProductRelatedPage.SaveforlaterbuttonLabel.getText(), sfl);
			return reusableMethods.getText(SaveForLaterLabel);
		}

		public String nextButtonLabel() {
			//Assert.assertTrue(ProductRelatedPage.DefineScreenNextButtonLabel.isDisplayed(), nb);
			//Assert.assertEquals(ProductRelatedPage.DefineScreenNextButtonLabel.getText(), nb);
			return reusableMethods.getText(NextButton);
		}

}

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
		
		
		//Error Validationa
		public final By ProductNameErrorMge = By.xpath("//div[@data-testid='Product Name:input:info' and text()='Cannot be blank']");
		public final By ProductShortDescriptionErrorMge = By.xpath("//div[@data-testid='Product Short Description:input:info' and text()='Cannot be blank']");
		public final By ProductCategoryErrorMge = By.xpath("//div[@data-testid='Product Category:combo-box:info' and text()='Cannot be blank']");
		public final By ProductDescriptionErrorMge = By.xpath("//div[@data-testid=':editor:info' and text()='Cannot be blank']");
		public final By ProductLegacyIDErrorMge = By.xpath("//div[@data-testid='Legacy ID:input:info' and text()='Cannot be blank']");
		
		
		//Action Methods
		public String validateProdDetailsHeading() {
		return reusableMethods.getText(ProdDetailsSreen);
		}

		public void clickOnallCompaniesCheckBox() {
			reusableMethods.ClickByJavaScript_Executor(Allcompanies);
		}

		public void clickOnAllserviceTypeClassesCheckbox() throws IOException {
			reusableMethods.clickOnButton(AllServiceTypeClasses);
		}

		public void selectCustomerInteractionType(String drop_Value) {
			reusableMethods.selectTextOnDropDown(CustomerInteractionTypeDropdown, drop_Value);
		}

		public void clickAllCustomerInteractionTypeCheckbox() throws IOException {
			reusableMethods.clickOnButton(AllCustomerInteractionTypeCB);
		}

		public void clickOnstandaloneProductCheckbox() throws IOException {
			reusableMethods.clickOnButton(StandaloneProduct);
		}

		public void EnterproductShortTermDesData(String ProductShortDescription) throws IOException {
			reusableMethods.enterText(ProductShortTermDescription, ProductShortDescription);
		}

		public void productName(String productName) throws IOException {
			 String ProductNameWithCurrentDate= reusableMethods.appendCurrentDate(productName);
			 testcontext.ProductNameWithDate =ProductNameWithCurrentDate;
			reusableMethods.enterText(ProductName, testcontext.ProductNameWithDate);
		}
				
		public void enterProdutDescription(String productDescription) throws IOException {
			reusableMethods.handleFrame(driver, ProductDescriptionBox);
			reusableMethods.enterText(ProductDescription, productDescription);
			reusableMethods.switchToParentFrame(driver);
		}

		public void enterMinNetworkSpeed(String networkspeed) throws IOException {
			reusableMethods.enterText(MinNetworkSpeed, networkspeed);
		}

		public void enterLegacyID(String legacyID) throws IOException {
			reusableMethods.enterText(LegacyID, legacyID);
		}

		public void enterPartnerID(String partnerID) throws IOException {
			reusableMethods.enterText(PartnerID, partnerID);
		}

		public void selectProductCategory(String Productcategory) throws InterruptedException, AWTException {
			reusableMethods.clickOnButton(ProductCategory);
			reusableMethods.handleDynamicDropdownWithTyping(ProductCategory,ProductCategoryDropdownvalues,Productcategory);
			//reusableMethods.clickOnTab();
		}
		public void clickOnNext() throws IOException {
			reusableMethods.clickOnButton(NextButton);
		}
		
		// Field Validations Assertion
		public String companyDropdownLabelValidation() {
			return reusableMethods.getText(CompanydropdownLabel);
		}

		public String AllServiceTypeClassCheckboxLabelValidation() {
			return reusableMethods.getText(AllserviceCheckboxLabel);
		}

		public String productTypeDropdownLabelValidation() {
			return reusableMethods.getText(ProductTypeDrowpdownlabel);
		}

		public String allcompaniesLabelValidation() {
			return reusableMethods.getText(Allcompanies);
		}

		public String validateAllCustomerInteractionTypeLabel() {;
			return reusableMethods.getText(AllCustomer_InteractionType_Checkbox_label);
		}

		public String ServiceTypeClassDropdownLabelValidation() {
			return reusableMethods.getText(ServiceTypedropdownLabel);
		}

		public void selectInteractionValue(String InteractionType) throws InterruptedException {
			reusableMethods.clickOnButton(CustomerInteractionTypeDropdown);
			reusableMethods.handleDynamicDropdownWithTyping(CustomerInteractionTypeDropdown, Customer_InteractionType_Drowpdown_Values, InteractionType);
		}

		public String customerInteractionTypeDropdownLabelValidation() {
			 return reusableMethods.getText(CustomerInteractionTypeLabel);
		}

		public String standaloneCheckboxLabelValidation() {
			return reusableMethods.getText(StandaloneCheckboxlabel);
		}

		public String productIDLabelValidation() {
			return reusableMethods.getText(ProductIDLabel);
		}

		public String productShortDescripLabelValidation() {
			return reusableMethods.getText(ProductShortDescriptionLabel);
		}

		public String productNameLabelValidation() {
			return reusableMethods.getText(ProductNameLabel);
		}

		public String releaseLabelValidation() {
			return reusableMethods.getText(ReleaseLabel);
		}

		public String productCategoryLabelValidation() {
			reusableMethods.ScrollParticularElement(ProductCategorylabel);
			return reusableMethods.getText(ProductCategorylabel);
		}

		public String productdescripLabelValidation() {
			return reusableMethods.getText(ProductDescriptionLabel);
		}

		public String startDateLabelValidation() {
			return reusableMethods.getText(StartdateLabel);
		}

		public String endDateLabelValidation() {
			return reusableMethods.getText(EndDateLabel);
		}

		public String minNetworkSpeedLabelValidation() {
			return reusableMethods.getText(MinNetworkSpeedLabel);
		}

		public String minCardinalityLabelValidation() {
			return reusableMethods.getText(MinCardinalityLabel);
		}

		public String maxCardinalityLabelValidation() {
			return reusableMethods.getText(MaxCardinalityLabel);
		}

		public String legacyIDLabelValidation() {
			return reusableMethods.getText(LegacyIDLabel);
		}

		public String partnerIDLabelValidation() {
			return reusableMethods.getText(PartnerIDLabel);
		}

		public String closeWithoutSavingLabelValidation() {
			return reusableMethods.getText(CloseWithoutSavingLabel);
		}

		public String saveForLaterLabelValidation() {
			return reusableMethods.getText(SaveForLaterLabel);
		}

		public String nextButtonLabel() {
			return reusableMethods.getText(NextButton);
		}
		
		
		//Error Validation
		
		public String ValidateProductNameError() {
			return reusableMethods.getText(ProductNameErrorMge);
		}
		
		public String ValidateProductShortDescriptionError() {
			return reusableMethods.getText(ProductShortDescriptionErrorMge);
		}
		
		public String ValidateProductDescriptionError() {
			return reusableMethods.getText(ProductDescriptionErrorMge);
		}
		
		public String ValidateProductCatogaryError() {
			return reusableMethods.getText(ProductCategoryErrorMge);
		}
		
		public String ValidateProductLegacyIDError() {
			return reusableMethods.getText(ProductLegacyIDErrorMge);
		}
		
		//Clear Method
		public void ClearProductName() {
			reusableMethods.clearText(ProductName);
		}
		
		public void ClearProductShortDescription() {
			 reusableMethods.clearText(ProductShortTermDescription);
		}
		
		public void ClearProductDescription() {
			 reusableMethods.clearText(ProductDescription);
		}
		
		public void ClearProductLegacyID() {
			 reusableMethods.clearText(LegacyID);
		}
		
		public void DeselectProductCategory(String Productcategory) throws InterruptedException {
			reusableMethods.clickOnButton(ProductCategory);
			reusableMethods.handleDynamicDropdownWithTyping(ProductCategory,ProductCategoryDropdownvalues,Productcategory);
		}
		
}

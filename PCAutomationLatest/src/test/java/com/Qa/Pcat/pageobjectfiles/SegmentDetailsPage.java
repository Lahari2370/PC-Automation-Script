package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext)
	{
		this.reusableMethods=reusableMethods;
		this.driver=driver;
		this.testcontext=testcontext;
	}
	// Segment Details Page
	public static By SegmentDetails = By.xpath("//h4[text()='Segment Details']");
	public static By AllCompaniesCheckbox= By.xpath("//label[text()='All Companies']");
	public static By AllServiceTypeClassesCheckBox= By.xpath("//label[text()='All Service Type Classes']");
	public static By CompaniesDropdown = By.xpath("//input[@data-testid='Companies:combo-box:control']");
	public static By companiesDropdownValues = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOff
	public static By ServiceTypeClassDropdown = By.xpath("//input[@data-testid='Service Type Class:combo-box:control']");
	public static By serviceTypeClassDropdownValues = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOff
	public static By ReleaseDropdown = By.xpath("//input[@data-testid='Release:combo-box:control']");
	public static By releaseDropdownValues = By.xpath("//ul[@role='listbox'] //li[@mode='single-select']"); // ListOff
	public static By SegmentNameField = By.xpath("//input[@data-testid='Name:input:control']");
	public static By SegmentDescription = By.xpath("//textarea[@data-testid='Description:text-area:control']");
	public static By NameValidation = By.xpath("(//span[@class='sc-jIRcFI dLOVLa'])[1]");
	public static By DescriptionValidation = By.xpath("(//span[@class='sc-jIRcFI dLOVLa'])[2]");
	public static By SaveforlaterbuttonLabel = By.xpath("//button[text()='Save for later']");
	public final By CloseWithoutSavingLabel = By.xpath("//button[text()='Close without Saving']");
	// public static By
	// StartDate=By.xpath("(//input[@data-testid=':date-input:control-month'])[1]");
	// public static By
	// EndDate=By.xpath("(//input[@data-testid=':date-input:control-month'])[2]");
	public static By StartDatePicker = By.xpath("(//button[@data-testid=':date-input:open-close-picker'])[1]");
	public static By EndDatePicker = By.xpath("(//button[@data-testid=':date-input:open-close-picker'])[2]");
	public static By Release = By.xpath("//input[@data-testid='Release:combo-box:control']");
	public static By alldates = By.xpath("button[class*='sc-bqWxrE dTCeUL sc-hYzpey sc-VFtFE jBaUwn']"); // ListOf
	public static By YearDropdown = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-year']");
	public static By yearvalues = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-year']/option"); // ListOf
	public static By MonthDropdown = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-month']");
	public static By monthvalues = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-month']/option"); // ListOf
	public static By releasevalues = By.xpath("//li[@mode='single-select']");
	public static By NextButton = By.xpath("//button[text()='Next']");

	// Field label locators
	public static By AllCompaniesCheckboxlabel = By.xpath("//label[text()='All Companies']");
	public static By AllServiceTypeClassesCheckBoxlabel= By.xpath("//label[text()='All Service Type Classes']");
	public static By companiesDropdownLabel = By.xpath("//label[text()='Companies']");
	public static By AllServiceTypeClassesCheckboxlabel = By.xpath("//label[text()='All Service Type Classes']");
	public static By ServiceTypeClassLabelDropdown = By.xpath("//label[text()='Service Type Class']");
	public static By NameFieldLabel = By.xpath("//label[text()='Name']");
	public static By DescriptionLable = By.xpath("//label[text()='Description']");
	public static By StartDateLabel = By.xpath("//legend[text()='Start Date']");
	public static By EndDateLabel = By.xpath("//legend[text()='End Date']");
	public static By ReleaseDropdownLabel = By.xpath("//label[text()='Release']");
	public final By SaveForLaterLabel = By.xpath("//button[text()='Save for later']");
	
	//Action Methods
	public void segmentName(String segmentname) throws IOException {
		// Taking the SegmentName with current date
		String SegmentNameWithCurrentDate = reusableMethods.appendCurrentDate(segmentname);
		testcontext.SegmentNameWithDate = SegmentNameWithCurrentDate;
//		ElementActions.sendKeys(driver, CreateSegment_Locators.SegmentNameField, TestDataStore.segmentNameWithDate,
//				StepTracker.getStep(), scenario);
		reusableMethods.enterText(SegmentNameField, testcontext.SegmentNameWithDate);
	}
	public String saveForLaterLabelValidation() {
		//Assert.assertTrue(ProductRelatedPage.SaveforlaterbuttonLabel.isDisplayed(), sfl);
		//Assert.assertEquals(ProductRelatedPage.SaveforlaterbuttonLabel.getText(), sfl);
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}

	public String segmentDetailsScreenValidation() {
//		boolean text = CreateSegment_Locators.SegmentDetails.isDisplayed();
//		if (text) {
//			Assert.assertTrue(CreateSegment_Locators.SegmentDetails.getText().equals("Segment Details"));
//			Assert.assertEquals(CreateSegment_Locators.SegmentDetails.getText(), "Segment Details");
//		} else {
//			Assert.assertTrue(false);
//		}
		return reusableMethods.getText(SegmentDetails);
	}

	public void AddsegmentDescription(String segmentDescription) throws IOException {
//		ElementActions.sendKeys(driver, CreateSegment_Locators.SegmentDescription, segmentDescription,
//				StepTracker.getStep(), segmentDescription);
//		CreateSegment_Locators.SegmentDescription.sendKeys(segmentDescription);
		reusableMethods.enterText(SegmentDescription, segmentDescription);
	}

	public void startDate() {
		//CreateSegment_Locators.StartDatePicker.click();
		//reusableMethods.enterText(, null);
	}

	public void endDate() {
		//CreateSegment_Locators.EndDatePicker.click();
	}

	public void release(String release) {
//		CreateSegment_Locators.Release.click();
//		
//		List<WebElement> releaseValues = CreateSegment_Locators.releasevalues;
//		for (int i = 0; i <= releaseValues.size(); i++) {
//			String dropdownvalues = releaseValues.get(i).getText();
//			if (dropdownvalues.equals(release)) {
//				releaseValues.get(i).click();
//			}
//		}
		reusableMethods.clickOnButton(Release);

	}

	public void datePicker(String Year, String month, String Day) {
//		CreateSegment_Locators.StartDatePicker.click();
//		WebElement yeardropdown = CreateSegment_Locators.YearDropdown;
//		CreateSegment_Locators.YearDropdown.click();
	}
	
	public void Next() throws IOException {
		// CreateSegment_Locators.NextButton.click();
		//ElementActions.click(driver, CreateSegment_Locators.NextButton, StepTracker.getStep(), env);
		reusableMethods.clickOnButton(NextButton);

	}
	public String nameFieldValidation() {
//		utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.NameValidation);
//		Assert.assertEquals(CreateSegment_Locators.NameValidation.getText(), nameFieldValidation);
		return reusableMethods.getText(NameValidation);
	}

	public String segmentDescriptionFieldValidation() {
//		utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.DescriptionValidation);
//		Assert.assertEquals(CreateSegment_Locators.DescriptionValidation.getText(), DescriptionfieldValidation);
		return reusableMethods.getText(SegmentDescription);
	}
	
	public void allCompaniesCheckboxValidation() {
//		Assert.assertTrue(CreateSegment_Locators.AllCompaniesCheckbox.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.AllCompaniesCheckbox.getText(), AllCompanies);
		 reusableMethods.clickOnButton(AllCompaniesCheckbox);
		
	}
	public String allCompaniesCheckboxLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.AllCompaniesCheckbox.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.AllCompaniesCheckbox.getText(), AllCompanies);
		return reusableMethods.getText(AllCompaniesCheckboxlabel);
	}
	public void allServiceTypeClassesValidation() {
//		Assert.assertTrue(CreateSegment_Locators.AllServiceTypeClassesCheckbox.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.AllServiceTypeClassesCheckbox.getText(), AllServiceTypeClass);
		 reusableMethods.clickOnButton(AllServiceTypeClassesCheckBox);
	}

	public String AllserviceTypeClassLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.ServiceTypeClassLabelDropdown.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.ServiceTypeClassLabelDropdown.getText(), serviceTypeClass);
		return reusableMethods.getText(AllServiceTypeClassesCheckBoxlabel);
	}

	public String nameLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.NameFieldLabel.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.NameFieldLabel.getText(), NameField);
		return reusableMethods.getText(NameFieldLabel);
	}

	public String DescriptionLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.DescriptionLable.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.DescriptionLable.getText(), Description);
		return reusableMethods.getText(DescriptionLable);
	}

	public String startDateLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.StartDateLabel.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.StartDateLabel.getText(), StartDate);
		return reusableMethods.getText(StartDateLabel);
	}

	public String endDateLabelFieldValidation() {
//		Assert.assertTrue(CreateSegment_Locators.EndDateLabel.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.EndDateLabel.getText(), EndDate);
		return reusableMethods.getText(EndDateLabel);
	}

	public String releaseDropdownFieldLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.ReleaseDropdownLabel.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.ReleaseDropdownLabel.getText(), Release);
		return reusableMethods.getText(ReleaseDropdownLabel);
	}

	public String closeWithoutSaveButtonLabelValidation() {
//		Assert.assertTrue(CreateSegment_Locators.ServiceTypeClassLabelDropdown.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.CloseWithoutSavingButtonLable.getText(), CloseWithoutSaveButton);
		return reusableMethods.getText(CloseWithoutSavingLabel);
	}

	public String saveforLaterValidation() {
//		Assert.assertTrue(CreateSegment_Locators.SaveForLaterButtonLable.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.SaveForLaterButtonLable.getText(), saveForLater);
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}

	public String nextButtonValidation() {
//		Assert.assertTrue(CreateSegment_Locators.NextButton.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.NextButton.getText(), nextButton);
		return reusableMethods.getText(NextButton);
	}
	public void companiesdropdownvaluesValidation() {
		// CreateSegment_Locators.CompaniesDropdown.click();
		String[] companies = { "CCI", "Fidium" };
		List<String> expectedCompanies = Arrays.asList(companies);
		reusableMethods.clickOnButton(CompaniesDropdown);
		System.out.println(driver.findElements(companiesDropdownValues).size());
		for (int i = 0; i < driver.findElements(companiesDropdownValues).size(); i++) {
			String Actualcompaniesvalues = driver.findElements(companiesDropdownValues).get(i).getText();
			if (expectedCompanies.contains(Actualcompaniesvalues)) {
				Assert.assertTrue(true);
				System.out.println("Validated companies dropdown values are: " + Actualcompaniesvalues);
			} else {

				System.out.println("Validated Failed for companies dropdown values: " + Actualcompaniesvalues);
				Assert.assertTrue(false);
			}

		}
	}

	public void serviceTypedropdownvaluesValidation() {
		// CreateSegment_Locators.ServiceTypeClassLabelDropdown.click();
		String[] serviceType = { "Commercial", "Micro Business", "Residential" };
		List<String> expectedServiceTypeValues = Arrays.asList(serviceType);
		reusableMethods.clickOnButton(ServiceTypeClassDropdown);
		for (int i = 0; i < driver.findElements(serviceTypeClassDropdownValues).size(); i++) {
			String ActualServiceTypeValues = driver.findElements(serviceTypeClassDropdownValues).get(i).getText();
			if (expectedServiceTypeValues.contains(ActualServiceTypeValues)) {
				Assert.assertTrue(true);
				System.out.println("Validated Service Type dropdown values are: " + ActualServiceTypeValues);
			} else {

				Assert.assertTrue(false);
				System.out.println("Validation Failed for Service Type dropdown values: " + ActualServiceTypeValues);
			}

		}
	}

	public void releaseDropdownValuesValidation() {
		String[] releasevalues = { "Release 1", "Release 2" };
		List<String> expectedReleaseValues = Arrays.asList(releasevalues);
		reusableMethods.clickOnButton(ReleaseDropdown);
		for (int i = 0; i < driver.findElements(releaseDropdownValues).size(); i++) {
			String ActualReleaseValues = driver.findElements(releaseDropdownValues).get(i).getText();
			if (expectedReleaseValues.contains(ActualReleaseValues)) {
				Assert.assertTrue(true);
				System.out.println("Validated Release dropdown values are: " + ActualReleaseValues);

			} else {
				Assert.assertTrue(false);
				System.out.println("Validation Failed for Release Dropdown values: " + ActualReleaseValues);

			}
		}
	}
	
	public String saveForLaterButtonValidation(String saveForLater) {
//		Assert.assertTrue(SaveForLaterButtonLable.isDisplayed());
//		Assert.assertEquals(CreateSegment_Locators.SaveForLaterButtonLable.getText(), saveForLater);
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}

}

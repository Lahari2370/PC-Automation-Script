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
	public final By SegmentDetails = By.xpath("//h4[text()='Segment Details']");
	public final By AllCompaniesCheckbox= By.xpath("//label[text()='All Companies']");
	public final By AllServiceTypeClassesCheckBox= By.xpath("//label[text()='All Service Type Classes']");
	public final By CompaniesDropdown = By.xpath("//input[@data-testid='Companies:combo-box:control']");
	public final By companiesDropdownValues = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOff
	public final By ServiceTypeClassDropdown = By.xpath("//input[@data-testid='Service Type Class:combo-box:control']");
	public final By serviceTypeClassDropdownValues = By.xpath("//ul[@role='listbox'] //li[@data-testid=':menu-item:']"); // ListOff
	public final By ReleaseDropdown = By.xpath("//input[@data-testid='Release:combo-box:control']");
	public final By releaseDropdownValues = By.xpath("//ul[@role='listbox'] //li[@mode='single-select']"); // ListOff
	public final By SegmentNameField = By.xpath("//input[@data-testid='Name:input:control']");
	public final By SegmentDescription = By.xpath("//textarea[@data-testid='Description:text-area:control']");
	public final By NameValidation = By.xpath("(//span[@class='sc-jIRcFI dLOVLa'])[1]");
	public final By DescriptionValidation = By.xpath("(//span[@class='sc-jIRcFI dLOVLa'])[2]");
	public final By SaveforlaterbuttonLabel = By.xpath("//button[text()='Save for later']");
	public final By CloseWithoutSavingLabel = By.xpath("//button[text()='Close without Saving']");
	// public final By
	// StartDate=By.xpath("(//input[@data-testid=':date-input:control-month'])[1]");
	// public final By
	// EndDate=By.xpath("(//input[@data-testid=':date-input:control-month'])[2]");
	public final By StartDatePicker = By.xpath("(//button[@data-testid=':date-input:open-close-picker'])[1]");
	public final By EndDatePicker = By.xpath("(//button[@data-testid=':date-input:open-close-picker'])[2]");
	public final By Release = By.xpath("//input[@data-testid='Release:combo-box:control']");
	public final By alldates = By.xpath("button[class*='sc-bqWxrE dTCeUL sc-hYzpey sc-VFtFE jBaUwn']"); // ListOf
	public final By YearDropdown = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-year']");
	public final By yearvalues = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-year']/option"); // ListOf
	public final By MonthDropdown = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-month']");
	public final By monthvalues = By.xpath("//select[@data-testid=':date-input::date-picker:month:month-input:control-month']/option"); // ListOf
	public final By releasevalues = By.xpath("//li[@mode='single-select']");
	public final By NextButton = By.xpath("//button[text()='Next']");

	// Field label locators
	public final By AllCompaniesCheckboxlabel = By.xpath("//label[text()='All Companies']");
	public final By AllServiceTypeClassesCheckBoxlabel= By.xpath("//label[text()='All Service Type Classes']");
	public final By companiesDropdownLabel = By.xpath("//label[text()='Companies']");
	public final By AllServiceTypeClassesCheckboxlabel = By.xpath("//label[text()='All Service Type Classes']");
	public final By ServiceTypeClassLabelDropdown = By.xpath("//label[text()='Service Type Class']");
	public final By NameFieldLabel = By.xpath("//label[text()='Name']");
	public final By DescriptionLable = By.xpath("//label[text()='Description']");
	public final By StartDateLabel = By.xpath("//legend[text()='Start Date']");
	public final By EndDateLabel = By.xpath("//legend[text()='End Date']");
	public final By ReleaseDropdownLabel = By.xpath("//label[text()='Release']");
	public final By SaveForLaterLabel = By.xpath("//button[text()='Save for later']");
	
	
	//Error Validations
	public final By SegmentNameErrorMge = By.xpath("//div[@data-testid='Name:input:info' and text()='Cannot be blank']");
	public final By SegmentDescriptionErrorMge = By.xpath("//div[@data-testid='Description:text-area:info' and text()='Cannot be blank']");
	
	
	//Action Methods
	public void segmentName(String segmentname) throws IOException {
		// Taking the SegmentName with current date
		String SegmentNameWithCurrentDate = reusableMethods.appendCurrentDate(segmentname);
		testcontext.SegmentNameWithDate = SegmentNameWithCurrentDate;
		reusableMethods.enterText(SegmentNameField, testcontext.SegmentNameWithDate);
	}
	public String saveForLaterLabelValidation() {
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}

	public String segmentDetailsScreenValidation() {
		return reusableMethods.getText(SegmentDetails);
	}

	public void AddsegmentDescription(String segmentDescription) throws IOException {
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
		reusableMethods.clickOnButton(Release);

	}

	public void datePicker(String Year, String month, String Day) {
//		CreateSegment_Locators.StartDatePicker.click();
//		WebElement yeardropdown = CreateSegment_Locators.YearDropdown;
//		CreateSegment_Locators.YearDropdown.click();
	}
	
	public void Next() throws IOException {
		reusableMethods.clickOnButton(NextButton);

	}
	public String nameFieldValidation() {
		return reusableMethods.getText(NameValidation);
	}

	public String segmentDescriptionFieldValidation() {
		return reusableMethods.getText(SegmentDescription);
	}
	
	public void allCompaniesCheckboxValidation() {
		 reusableMethods.clickOnButton(AllCompaniesCheckbox);
		
	}
	public String allCompaniesCheckboxLabelValidation() {
		return reusableMethods.getText(AllCompaniesCheckboxlabel);
	}
	public void allServiceTypeClassesValidation() {
		 reusableMethods.clickOnButton(AllServiceTypeClassesCheckBox);
	}

	public String AllserviceTypeClassLabelValidation() {
		return reusableMethods.getText(AllServiceTypeClassesCheckBoxlabel);
	}

	public String nameLabelValidation() {
		return reusableMethods.getText(NameFieldLabel);
	}

	public String DescriptionLabelValidation() {
		return reusableMethods.getText(DescriptionLable);
	}

	public String startDateLabelValidation() {
		return reusableMethods.getText(StartDateLabel);
	}

	public String endDateLabelFieldValidation() {
		return reusableMethods.getText(EndDateLabel);
	}

	public String releaseDropdownFieldLabelValidation() {
		return reusableMethods.getText(ReleaseDropdownLabel);
	}

	public String closeWithoutSaveButtonLabelValidation() {
		return reusableMethods.getText(CloseWithoutSavingLabel);
	}

	public String saveforLaterValidation() {
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}

	public String nextButtonValidation() {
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
		return reusableMethods.getText(SaveforlaterbuttonLabel);
	}
	
	
	//Error validation  Action Methods
	public String validationSegmentNameError() {
		return reusableMethods.getText(SegmentNameErrorMge);
	}
	
	public String validationSegmentDescriptionError() {
		return reusableMethods.getText(SegmentDescriptionErrorMge);
	}
	
	public void clearSegmentName() throws InterruptedException {
		reusableMethods.clearText(SegmentNameField);
		Thread.sleep(2000);
	}

}

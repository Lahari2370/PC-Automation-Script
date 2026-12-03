package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentLandingDetailsPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentLandingDetailsPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//Details Screen
		 public static By DetailsScreen=By.xpath("//h2[text()='Details']");
		 public static By SegmentDetailsLabel=By.xpath("//h3[text()='Segment Details']");
		 public static By NameLabel=By.xpath("//dt[text()='Name']");
		 public static By DescriptionLabel=By.xpath("//dt[text()='Description']");
		 public static By startDateLabel=By.xpath("//dt[text()='Start Date']");
		 public static By EndDateLabel=By.xpath("//dt[text()='End Date']");
		 public static By ReleaseLabel=By.xpath("//dt[text()='Release']");
		 public static By versionLabel=By.xpath("//dt[text()='Version']");
		 public static By AllCompaniesLabel=By.xpath("//dt[text()='All Companies']");
		 public static By CompaniesLabel=By.xpath("//dt[text()='Company']");
		 public static By AllServiceTypeClassesLabel=By.xpath("//dt[text()='All Service Type Classes']");
		 public static By ServiceTypeClassLabel=By.xpath("//dt[text()='Service Type Class']");
		 public static By DependenciesLabel=By.xpath("//h3[text()='Dependencies']");
		 public static By AdvancedFiltersLabel=By.xpath("//h4[text()='Advanced Filters']");
		 public static By MasterListFiltersLabel=By.xpath("//h3[text()='Master List Filters']");
		 public static By ConditionGroupColumnLabel=By.xpath("//span[text()='Condition Group']");
		 public static By AttributeColumnLabel=By.xpath("//span[text()='Attribute']");
		 public static By ComparatorColumnLabel=By.xpath("//span[text()='Comparator']");
		 public static By ValueColumnLabel=By.xpath("//span[text()='Value']");
		 public static By OperatorColumnLabel=By.xpath("//span[text()='Operator']");
		 public static By AllSegments=By.xpath("//h3[text()='All Segments']");
		 
		 //Action Methods
		 public String navigateAndValidateDetailsScreen() {
//				utilities.waitForTheElementToBeVisible(driver, Landingpage.DetailsScreen);
//				Assert.assertEquals(Landingpage.DetailsScreen.getText(), DetailsScreen);
			 return reusableMethods.getText(DetailsScreen);
			}

			public String SegmentDetailsSectionLabelValidation() {
//				utilities.waitForTheElementToBeVisible(driver, Landingpage.SegmentDetailsLabel);
//				Assert.assertTrue(Landingpage.SegmentDetailsLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.SegmentDetailsLabel.getText(), SegmentDetailsSection);
				return reusableMethods.getText(SegmentDetailsLabel);
			}

			public String validateNameLabel_In_SegmentLandingDetailsPage() {

//				Assert.assertTrue(Landingpage.NameLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.NameLabel.getText(), Name);
				return reusableMethods.getText(NameLabel);
			}

			public String validateDescriptionLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.DescriptionLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.DescriptionLabel.getText(), Description);
				return reusableMethods.getText(DescriptionLabel);
			}

			public String validateStartDateLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.startDateLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.startDateLabel.getText(), StartDate);
				return reusableMethods.getText(startDateLabel);
			}

			public String validateEndDateLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.EndDateLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.EndDateLabel.getText(), EndDate);
				return reusableMethods.getText(EndDateLabel);
			}

			public String validateReleaseLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.ReleaseLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.ReleaseLabel.getText(), Release);
				return reusableMethods.getText(ReleaseLabel);
			}

			public String validateAllCompaniesLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.AllCompaniesLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.AllCompaniesLabel.getText(), AllCompanies);
				return reusableMethods.getText(AllCompaniesLabel);
			}

			public String validateCompaniesLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.CompaniesLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.CompaniesLabel.getText(), Companies);
				return reusableMethods.getText(CompaniesLabel);
			}

			public String validateAllServiceTypeClassesLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.AllServiceTypeClassesLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.AllServiceTypeClassesLabel.getText(), AllServiceTypeClasses);
				return reusableMethods.getText(AllServiceTypeClassesLabel);
			}

			public String validateServiceTypeClassLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.ServiceTypeClassLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.ServiceTypeClassLabel.getText(), ServiceTypeClass);
				return reusableMethods.getText(ServiceTypeClassLabel);
			}

			public String validateDependenciesLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.DependenciesLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.DependenciesLabel.getText(), Dependencies);
				return reusableMethods.getText(DependenciesLabel);
			}

			public String validateAdvancedFiltersLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.AdvancedFiltersLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.AdvancedFiltersLabel.getText(), AdvancedFilters);
				return reusableMethods.getText(AdvancedFiltersLabel);
			}

			public String validateMasterListFiltersLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.MasterListFiltersLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.MasterListFiltersLabel.getText(), MasterListFilters);
				return reusableMethods.getText(MasterListFiltersLabel);
			}

			public String validateConditionGroupLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.ConditionGroupColumnLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.ConditionGroupColumnLabel.getText(), ConditionGroup);
				return reusableMethods.getText(ConditionGroupColumnLabel);
			}

			public String validateAttributeLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.AttributeColumnLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.AttributeColumnLabel.getText(), Attribute);
				return reusableMethods.getText(AttributeColumnLabel);
			}

			public String validateComparatorLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.ComparatorColumnLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.ComparatorColumnLabel.getText(), Comparator);
				return reusableMethods.getText(ComparatorColumnLabel);
			}

			public String validateValueLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.ValueColumnLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.ValueColumnLabel.getText(), Value);
				return reusableMethods.getText(ValueColumnLabel);
			}

			public String validateOperatorLabel_In_SegmentLandingDetailsPage() {
//				Assert.assertTrue(Landingpage.OperatorColumnLabel.isDisplayed());
//				Assert.assertEquals(Landingpage.OperatorColumnLabel.getText(), Operator);
				return reusableMethods.getText(OperatorColumnLabel);
			}
			
}

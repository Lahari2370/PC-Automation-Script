package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class SegmentDependenciesPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public SegmentDependenciesPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//Dependencies page
	     public static By DependenciesScreen=By.xpath("//h4[text()='Dependencies']");
		 public static By AddMasterFilters=By.xpath("//button[@aria-label='Add a new record']");
		 public static By ConditionGroup=By.xpath("//select[@data-testid='Condition Group:select:control']");
		 public static By Attribute=By.xpath("//select[@data-testid='Attribute:select:control']");
		 public static By Comparator=By.xpath("//select[@data-testid='Comparator:select:control']");
		 public static By Value=By.xpath("//select[@data-testid='Value:select:control']");
		 public static By valueDropdown=By.xpath("//select[@label='Value']");
		 public static By valueField=By.xpath("//input[@data-testid='Value:input:control']");
		 public static By Operator=By.xpath("//select[@data-testid='Operator:select:control']");
		 public static By Submit=By.xpath("//button[text()='Submit']");
		 public static By GotoReview=By.xpath("//article[@data-testid=':hierarchical-assignments:'] //button[text()='Go to Review']");
		 public static By DiscardButton=By.xpath("//button[text()='Discard']");
		 public static By CancelButton=By.xpath("//button[text()='Cancel']");
		 public final By NextButton = By.xpath("//button[text()='Next']");
		 public static By WorkStatus=By.xpath("//span[@data-testid=':status:'] //span[@aria-hidden='true']");
		 public final By hiddenelement=By.cssSelector(".sc-gswNZR.dvDcYe.sc-dkrFOg.ijszRw");
		 
		 
		 //Field label locators
		 public static By AddMasterListFiltersLabel=By.xpath("//span[text()='Add Master List Filters']");
		 public static By ConditionGroupDropdownLabel=By.xpath("//label[text()='Condition Group']");
		 public static By AttributeIdDropdownLabel=By.xpath("//label[text()='Attribute']");
		 public static By ComparatorDropdownLable=By.xpath("//label[text()='Comparator']");
		 public static By ValueFieldLable=By.xpath("//label[text()='Value']");
		 public static By OperatorDropdownLable=By.xpath("//label[text()='Operator']");
		 public static By PreviousButtonLabel=By.xpath("//button[text()='Previous']");
		 public static By SaveForLaterButtonLable=By.xpath("//button[text()='Save for later']");
		 public static By CloseWithoutSavingButtonLable=By.xpath("//button[text()='Close without Saving']");
		 public static By AddMasterListFiltersOptionLable=By.xpath("//button[text()='Add Master List Filters']");
		 public static By AdvancedFiltersSectionLable=By.xpath("//span[text()='Advanced Filters']");
		 public static By MasterListFilters_Label_In_Dependencies_stage=By.xpath("//h3[text()='Master List Filters']");
		 public static By ConditionGroupValidation=By.xpath("(//div[@data-testid=':banner:'] //span[@class='sc-jIRcFI dLOVLa'])[1]");
		 public static By ValueValidation=By.xpath("(//div[@data-testid=':banner:'] //span[@class='sc-jIRcFI dLOVLa'])[2]");
		 
		 //Action Methods
		 public String DependenciesScreenValidation() {
				return reusableMethods.getText(DependenciesScreen);
			}
		 public void Next() throws IOException {
				reusableMethods.clickOnButton(NextButton);

			}
		 
		 public void MasterListFilters() throws IOException {
			 reusableMethods.clickOnButton(AddMasterFilters);
			}

			public void selectConditionGroup(String group) {
				reusableMethods.selectTextOnDropDown(ConditionGroup, group);
			}

			public void selectAttributeId(String attributeid) {
				reusableMethods.selectTextOnDropDown(Attribute, attributeid);
			}

			public void selectComparator(String comparator) {
				reusableMethods.selectTextOnDropDown(Comparator, comparator);
				
			}

			public void ChooseValue(String value) {
				reusableMethods.selectTextOnDropDown(valueDropdown, value);
			}

			public void selectoOperator(String operator) {
				reusableMethods.selectTextOnDropDown(Operator, operator);
			}
			public void clickOnGoToReviewButton() throws InterruptedException {
				reusableMethods.waitForElementVisible(GotoReview);
				reusableMethods.ClickByJavaScript_Executor(GotoReview);
				Thread.sleep(2000);
			}
			public void clickOnSubmit() throws InterruptedException {
				reusableMethods.clickOnButton(Submit);
				reusableMethods.waitForElementToInvisible(hiddenelement);
				Thread.sleep(3000);
			}
			public String conditionGroupLabelValidation() {
				return reusableMethods.getText(ConditionGroupDropdownLabel);
			}

			public String valueLabelValidation() {
				return reusableMethods.getText(valueField);
			}

			public void clickOnCancelButton() {
				reusableMethods.clickOnButton(CancelButton);
			}

			public void clickOnDiscardButton() {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                
				reusableMethods.clickOnButton(DiscardButton);
			}
			public String dependenciesStageValidation() {
				return reusableMethods.getText(DependenciesScreen);
			}

			public String advanceFiltersLabelValidation() {
				return reusableMethods.getText(AdvancedFiltersSectionLable);
			}

			public String masterListFilterLabelValidation() {
				return reusableMethods.getText(AddMasterListFiltersLabel);
			}

			public String previousButtonLabelValidation() {
				return reusableMethods.getText(PreviousButtonLabel);
			}

			public String goToReviewButtonLabelValidation() {
				return reusableMethods.getText(GotoReview);
			}
			public String attributeLabelvalidation() {
				return reusableMethods.getText(AttributeIdDropdownLabel);
			}

			public String operatorDropdownLabelValidation() {
				return reusableMethods.getText(OperatorDropdownLable);
			}

			public String comparatorDropdownLabelValidation() {
				return reusableMethods.getText(ComparatorDropdownLable);
			}

			public String valueFieldLableValidation() {
				return reusableMethods.getText(ValueFieldLable);
			}

			

			public String closeWithOutSavingLabelButtonValidation() {
				return reusableMethods.getText(CloseWithoutSavingButtonLable);
			}

			public String saveForLaterButtonLabelValidation() {
				return reusableMethods.getText(SaveForLaterButtonLable);
			}
			
			public void conditionGroupvaluesValidation() {
				String[] conditionGroup = { "Select...", "A", "B", "C", "D", "E", "F", "G", "H" };
				List<String> expectedConditionGroupValues = Arrays.asList(conditionGroup);
			    driver.findElement(ConditionGroup).click();
				Set<String> ActualConditionGroupValues = reusableMethods
						.validateAndReturnStaticDropdownValues(ConditionGroup);

				for (String value : ActualConditionGroupValues) {
					if (expectedConditionGroupValues.contains(value)) {
						Assert.assertTrue(true);
						System.out.println("Validated condition group values are: " + value); // Print the validated value
					} else {
						System.out.println("Validation Failed for condition group value: " + value); // Print failed value
						Assert.assertTrue(false);
					}
				}
			}

			public void attributevaluesValidation() {
				String[] attributeIDValues = { "Select...", "Address ID", "Bus Res", "City", "Competitive Intensity Zones",
						"Competitor(s)", "Fiber Serving Location", "Loop Type", "Market", "NBS_Address", "NBS_FDH", "Office",
						"Product Base Offer", "RateCard_Address", "RateCard_FDH", "Sales Channel", "State", "Student", "SWC",
						"Terminal", "Veteran", "Zip" };
				Set<String> expectedAttributeValues = new HashSet<>(Arrays.asList(attributeIDValues));
				driver.findElement(Attribute).click();
				Set<String> ActualAttributeValues = reusableMethods
						.validateAndReturnStaticDropdownValues(Attribute);
				boolean validationPassed = true;
				for (String attributeidvalues : ActualAttributeValues) {
					if (!expectedAttributeValues.contains(attributeidvalues)) {
						System.out.println("Unexpected value found: " + ActualAttributeValues);
					}
				}
				for (String expectedValue : expectedAttributeValues) {
					if (!ActualAttributeValues.contains(expectedValue))
						System.out.println("Unexpected value found:" + expectedValue);
					validationPassed = false;
				}
				if (validationPassed) {
					System.out.println("All Attribute ID values are validated successfully");
				} else {
					System.out.println("Attribute ID value validation failed");
				}
			}

			/*
			public void validateValueDropdownFor_AddressID() throws InterruptedException {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Address ID")) {
						option.click();
						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						Thread.sleep(2000);
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "N/A"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Address ID is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownForBus_Res() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Bus Res")) {
						option.click();

						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "Bus", "Res"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_City() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("City")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'city'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Competitive_Intensity_Zones() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Competitive Intensity Zones")) {
						option.click();

						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "01", "02", "03", "04", "05",
								"06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18"));
						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_Fiber_Serving_Location() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Fiber Serving Location")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out
										.println("Validation passed: value field is a text input for 'Fiber Serving Location'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Loop_Type() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Loop Type")) {
						option.click();

						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "ADSL", "PON", "VDSL"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_Market() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Market")) {
						option.click();

						// Click and fetch value dropdown options
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						CreateSegment_Locators.valueDropdown.click();
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "ALT", "CAL", "CON", "ILL", "KAT",
								"LUF", "NNE", "PEN", "TG", "USA"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_NBS_Address() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("NBS_Address")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'NBS_Address'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_NBS_FDH() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("NBS_FDH")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'NBS_FDH'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Office() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Office")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'Office'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_RateCard_Address() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("RateCard_Address")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'RateCard_Address'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_RateCard_FDH() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("RateCard_FDH")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'RateCard_FDH'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Sales_Channel() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText().trim();
					if (attributeText.equalsIgnoreCase("Sales Channel")) {
						option.click();

						// Click and fetch value dropdown options

						CreateSegment_Locators.valueDropdown.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "API", "CSR", "DSR", "Web"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_State() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText().trim();
					if (attributeText.equalsIgnoreCase("State")) {
						option.click();

						// Click and fetch value dropdown options
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						CreateSegment_Locators.valueDropdown.click();
						// utils.waitForTheElementToBeVisible(driver,
						// CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "AK", "AL", "AR", "AZ", "CA",
								"CO", "CT", "DE", "FL", "GA", "HI", "IA", "ID", "IL", "IN", "KS", "KY", "LA", "MA", "MD", "ME",
								"MI", "MN", "MO", "MS", "MT", "NC", "ND", "NE", "NH", "NJ", "NM", "NV", "NY", "OH", "OK", "OR",
								"PA", "RI", "SC", "SD", "TN", "TX", "UT", "VA", "VT", "WA", "WI", "WV", "WY"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_Student() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Student")) {
						option.click();

						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "N", "Y"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_SWC() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("SWC")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'SWC'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Terminal() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Terminal")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'Terminal'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}

			public void validateValueDropdownFor_Veteran() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Veteran")) {
						option.click();

						// Click and fetch value dropdown options
						CreateSegment_Locators.valueDropdown.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueDropdown);
						Select valueDropdown = new Select(CreateSegment_Locators.valueDropdown);
						List<WebElement> valueOptions = valueDropdown.getOptions();

						// Define expected values
						Set<String> expectedValues = new HashSet<>(Arrays.asList("Select...", "N", "Y"));

						// Validate actual values
						for (WebElement valueOption : valueOptions) {
							String valueText = valueOption.getText();
							if (expectedValues.contains(valueText)) {
								System.out.println("Validated value: " + valueText);
							} else {
								System.out.println("Unexpected value found: " + valueText);
							}
						}
						break; // Once Bus Res is found and validated, exit loop
					}
				}
			}

			public void validateValueDropdownFor_Zip() {
				CreateSegment_Locators.Attribute.click();
				Select attributeDropdown = new Select(CreateSegment_Locators.Attribute);
				List<WebElement> allAttributeOptions = attributeDropdown.getOptions();

				for (WebElement option : allAttributeOptions) {
					String attributeText = option.getText();
					if (attributeText.equalsIgnoreCase("Zip")) {
						option.click();
						utils.waitForTheElementToBeVisible(driver, CreateSegment_Locators.valueField);
						WebElement valueField = CreateSegment_Locators.valueField;
						String tagName = valueField.getTagName();
						if (tagName.equalsIgnoreCase("input")) {
							String type = valueField.getAttribute("type");
							if (type != null && type.equalsIgnoreCase("text")) {
								System.out.println("Validation passed: value field is a text input for 'Zip'");
							} else {
								System.out.println("Validation failed: 'City' value field is not a text input.");
							}
						} else {
							System.out.println("Validation failed: value field is not an input element. Found tag:" + tagName);
						}
						break;
					}
				}
			}
			
			*/
			public void comparatorDropdownvaluesValidation() {

			    Set<String> expectedComparatorValues = new HashSet<>(
			            Arrays.asList("=", "!=", ">=", "<=", ">", "<")
			    );

			    driver.findElement(Comparator).click();

			    Set<String> actualComparatorValues =
			            reusableMethods.validateAndReturnStaticDropdownValues(Comparator);

			    if (expectedComparatorValues.equals(actualComparatorValues)) {
			        System.out.println("Validated values for comparator dropdown: " + actualComparatorValues);
			    } else {
			        System.out.println("Validation failed for comparator dropdown. Actual values: "
			                + actualComparatorValues);
			    }
			}

			public void operatorDropdownValuesValidation() {

			    Set<String> expectedOperatorValues = new HashSet<>(
			            Arrays.asList("AND", "OR", "N/A")
			    );

			    driver.findElement(Operator).click();

			    Set<String> actualOperatorDropdownValues =
			            reusableMethods.validateAndReturnStaticDropdownValues(Operator);

			    if (expectedOperatorValues.equals(actualOperatorDropdownValues)) {
			        System.out.println("Validated values for operator dropdown: "
			                + actualOperatorDropdownValues);
			    } else {
			        System.out.println("Validation failed for operator dropdown. Actual values: "
			                + actualOperatorDropdownValues);
			    }
			}


}

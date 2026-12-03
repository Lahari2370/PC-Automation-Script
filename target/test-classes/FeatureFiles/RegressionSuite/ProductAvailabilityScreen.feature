@AvailabilityScreenSTP
@Regression
@Product
Feature: Availability Screen for Standalone Product
  As a user, I want to create a standalone product with all required details.
 
  Scenario Outline: Validate the Availability screen - Standalone Product
  	Then the homepage title "Product Catalog" should be displayed
  	And the User click on + icon
    And the user click on Create Product in Home Page
    And the user should navigate to "Product Details" Product details screen
    And the user select the All companies checkbox in Product details screen
    And the user select the All Service Type Classes checkbox in Product details screen
    And the user select the All Customer Interaction Type checkbox in product details screen
    #And the user select Customer Interaction Type <Customer Interaction Type> from the dropdown of Customer Interaction Type in product details page
    And the user select the Standalone Product checkbox in product details page
    And the user enter Product Short Description <ProductShortDescription> in product details screen
    And the user enter Product Name <ProductName> in product details screen
    And the user enter Product Category <ProductCategory> in product details screen
    And the user enter Product Description <ProductDescription> in product details screen
    And the user enter Min Network Speed <MinNetworkSpeed> in product details screen
    And the user enter Legacy ID <LegacyID> in product details screen
    And the user enter Partner ID <PartnerID> in product details screen
    And the user click on next button
    And the user should navigate to "Availability" Availability screen 
    And the user select segment <Segment> from segments dropdown in Availability screen 
    
    Examples:
        |Segment     |ProductShortDescription| ProductName  | ProductCategory | ProductDescription | MinNetworkSpeed| LegacyID | PartnerID |
        |SegmentAuto |Example Description    | ProductAuto  | Internet        | Test Product       | 1000           |Legacy12  | Partner12 |
        
        
@ErrorValidations
@ProductAvailabilityScreenErrorValidation
  Scenario Outline: Product Details Screen validation for Standalone Product
  	Then the homepage title "Product Catalog" should be displayed
  	And the User click on + icon
    And the user click on Create Product in Home Page
    And the user should navigate to "Product Details" Product details screen
    And the user select the All companies checkbox in Product details screen
    And the user select the All Service Type Classes checkbox in Product details screen
    And the user select the All Customer Interaction Type checkbox in product details screen
    #And the user select Customer Interaction Type <Customer Interaction Type> from the dropdown of Customer Interaction Type in product details page
    And the user select the Standalone Product checkbox in product details page
    And the user click on next button
    And the user should encounter an warning message "Error Cannot be blank" for ProductShortDescription
    And the user should encounter an warning message "Error Cannot be blank" for ProductName
    And the user should encounter an warning message "Error Cannot be blank" for ProductCategory
    And the user should encounter an warning message "Error Cannot be blank" for ProductDescription
    And the user should encounter an warning message "Error Cannot be blank" for Product Legacy    
    And the user enter Product Short Description <ProductShortDescription> in product details screen
    And the user enter Product Name <ProductName> in product details screen
    And the user enter Product Category <ProductCategory> in product details screen
    And the user enter Product Description <ProductDescription> in product details screen
    And the user enter Min Network Speed <MinNetworkSpeed> in product details screen
    And the user enter Legacy ID <LegacyID> in product details screen
    And the user click on next button
    And the user should navigate to "Availability" Availability screen 
    And the user click on next button in Availability screen 
    And the user should encounter an warning message "Error Please select at least one segment" for Selecting Segment
    And the user select segment <Segment> from segments dropdown in Availability screen
    
    
      Examples:
        |Segment       |ProductShortDescription| ProductName  | ProductCategory | ProductDescription | MinNetworkSpeed| LegacyID | PartnerID |
        |SegmentQaAuto |Example Description    | ProductQaAuto| Internet        | Test Product       | 1000           | Legacy12 | Partner12 |
        
    
    
    
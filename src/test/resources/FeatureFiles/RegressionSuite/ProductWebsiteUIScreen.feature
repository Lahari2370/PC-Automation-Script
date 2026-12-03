@WebSiteUIScreenSTP
@Regression
@Product
Feature: WebsiteUI Screen for Standalone Product
  As a user, I want to create a standalone product with all required details.
 
  Scenario Outline: Validate the Website UI screen - Standalone Product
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
    And the user click on next button in Availability screen
    And the user should navigate to "Pricing" pricing screen 
    And the user select the pricing type as <PricingType> from pricing dropdown in pricing screen
    And the user enter the Floor Price <FloorPrice> pricing screen in pricing screen
    And the user enter the value to Amount field based on selected pricing <Amount> in pricing screen
    And the user click on next button
    And the user should navigate to Website UI "Website UI" screen
    And the user enter <displayPriority> value in display priority field
    And the user enter <cartpriority> value in Cart priority field
    And the user enter <Eyebrow> value in Eyebrow field
    And the user enter <Tooltip> value in Tooltip field
    And the user enter <subpricetext> value in sub price text
    And the user select show badge check box
    And the user select Recommended check box
    #And the user enter the value <Feature body> to Feature body
    #And the user click on add feature button under Feature Topics section
    #And the user enter value <Feature Topic> to the Feature Topics body
    And the user enter value to <Offerlength> Offer length field
    #And the user enter value to <FeatureDisclaimer> Feature Disclaimer field
    And the user enter value to <EarlyTermFee> early term fee field
    And the user enter value to <SpeedTier> speed tier field
    And the user enter value to <DownSpeed> down speed field
    And the user enter  value to <UpSpeed> up speed filed
    And the user enter value to <Latency> latency field
    And the user enter value to <Datacap> data cap field
    And the user should navigate to "Product Data Override" Product Data Override
    And the user click on "Add Offer Data Override" Add Offer Data Override for Product
    And the user select <Type> Type from Type Dropdown in Product
    And the user Enter <Priority> Priority from Override Session
    And the user select <Field> Field from Field Dropdown in Product
    And the user Enter <Value> in Value Field in Product
    And the user select <SegmentName> segment value from Override Session
    And the user click on Submit button for Override 

    Examples:
      |Segment     | ProductShortDescription| ProductName | ProductCategory| ProductDescription | MinNetworkSpeed | LegacyID | PartnerID |PricingType | FloorPrice |  Amount |displayPriority| cartpriority|FloorPrice | Eyebrow | Tooltip |subpricetext|Offerlength |EarlyTermFee|SpeedTier |DownSpeed|UpSpeed |Latency |Datacap|  Type    | Field      | Value     | Priority | SegmentName |
      |SegmentAuto |Example Description     | ProductAuto | Internet       | Test Product       |      1000       | Legacy12 | Partner12 |Monthly     |     20     |  30     |     12        |      34     |    5      | Eyebrow | Tooltip |       $3   |      10    |      $5     | 100     |   1000  |1000    |Test    | 1000  | Override | Badge Text | Test Data |    25    | SegmentAuto |
      
      
      
      
      
@ErrorValidations
@ProductWebsiteUIScreenErrorValidation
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
    And the user click on next button in Availability screen 
    And the user should navigate to "Pricing" pricing screen
    And the user click on next button in Availability screen 
    And the user should encounter an warning message "Error Cannot be blank" for PricingType
    And the user should encounter an warning message "Error Cannot be blank" for FloorPrice
    And the user should encounter an warning message "Error Cannot be blank" for Amount
    And the user select the pricing type as <PricingType> from pricing dropdown in pricing screen
    And the user enter the Floor Price <FloorPrice> pricing screen in pricing screen
    And the user enter the value to Amount field based on selected pricing <Amount> in pricing screen
    And the user click on next button in Availability screen 
    And the user should navigate to "Pricing" pricing screen 
    And the user select the pricing type as <PricingType> from pricing dropdown in pricing screen
    And the user enter the Floor Price <FloorPrice> pricing screen in pricing screen
    And the user enter the value to Amount field based on selected pricing <Amount> in pricing screen
    And the user click on next button
    And the user should navigate to Website UI "Website UI" screen
    And the user click on Go To Review button
    And the user should encounter an warning message "Error Cannot be blank" for CartPriority
    And the user should encounter an warning message "Error Cannot be blank" for DisplayPriority
    And the user enter <displayPriority> value in display priority field
    And the user enter <cartpriority> value in Cart priority field
    And the user enter <Eyebrow> value in Eyebrow field
    And the user enter <Tooltip> value in Tooltip field
    And the user enter <subpricetext> value in sub price text
    And the user select show badge check box
    And the user select Recommended check box
    
     Examples:
      |Segment      | ProductShortDescription| ProductName  | ProductCategory| ProductDescription | MinNetworkSpeed | LegacyID | PartnerID |PricingType | FloorPrice |  Amount |displayPriority| cartpriority|FloorPrice | Eyebrow | Tooltip |subpricetext|Offerlength |EarlyTermFee|SpeedTier |DownSpeed|UpSpeed |Latency |Datacap|  Type    | Field      | Value     | Priority | SegmentName   |
      |SegmentQaAuto|Example Description     | ProductQaAuto| Internet       | Test Product       |      1000       | Legacy12 | Partner12 |Monthly     |     20     |  30     |     12        |      34     |    5      | Eyebrow | Tooltip |       $3   |      10    |      $5     | 100     |   1000  |1000    |Test    | 1000  | Override | Badge Text | Test Data |    25    | SegmentQaAuto |
      
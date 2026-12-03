@CreateFlow3
Feature: Create for all 3 flows Segment , Product and Promotion
  As a user, I want to Create for all 3 flows Segment , Product and Promotion
  
Scenario Outline: Create Segment
  	Then the homepage title "Product Catalog" should be displayed
    And the User click on + icon
    And the user click on Create Segment in Home page
	#Then the user should navigate to "Segment Details" Segment Details in Segment Details Page
	And the User select the All companies checkbox in Segment Details Page
	And the User should see "All Service Type Classes" All Service Type Classes checkbox in Segment Details Page
   #And the User should see "Service Type Class" Service Type Class dropdown in Segment Details Page
   #And Validate service type class dropdown values in Segment Details Page
	And the User select the All Service Type Classes checkbox in Segment Details Page
   #And "Service Type Class" dropdown field should be disapper in Segment Details Page
    And the User should see "Name" Name field in Segment Details Page
    And the User should see "Description" Description field in Segment Details Page
    And the User should see "Start Date" Start Date field in Segment Details Page
    And the User should see "End Date" End Date field in Segment Details Page
    And the User should see "Release" Release dropdown in Segment Details Page
   #And the User select the All companies checkbox in Segment Details Page
   #And the User select the All Service Type Classes checkbox in Segment Details Page
    And the User enter segment name <segmentName> in name field in Segment Details Page
    And the User enter segment description <segmentDescription> in description field in Segment Details Page
   #And the User enter start date in calander field in Segment Details Page
   #And the User enter end date in calander filed in Segment Details Page
   #And the User select release value<release value> from release dropdown in Segment Details Page
   	And the User click on next button in Segment Details Page
    And the user should navigate to "Dependencies" Dependencies screen in Segment Details Page
    And the user click on add master list filters in Segment Details Page
    And the user select condition group <Condition Group> from master list filters in Segment Details Page
    And the user select attribute <Attribute> from master list filters in Segment Details Page
    And the user select comparator <Comparator> from master list filters in Segment Details Page
    And the user select value <Value> from master list filters in Segment Details Page
    And the user select operator <Operator> from master list filters in Segment Details Page
    And the user click on submit button in Segment Details Page
    And the user click on go to review button in Segment Details Page
    And the user should see the work status as "REVIEW" in ReviewAndSubmit Page
    #And the user should navigate to "Review & Submit"  in ReviewAndSubmit Page
    And the user click on Submit for Approval button in ReviewAndSubmit Page
    And the user should see the work status as "PENDING-APPROVAL" in Approval Page
    And the user should navigate to "Approval" Screen in Approval Page
    And the user click on Go button in Approval Page
   	And the user should navigate to "Get Approval" Page in Approval Page
    And the user should see "Please approve or reject this Segment" Please approve or reject this Segment in Get Approval Page
    And the user enter the Comments <Comments> in Get Approval Page
    And the user should see Reject "Reject" button in Get Approval Page 
    And the user click on Approve button in Get Approval Page
    And the user should see Work status updated as "RESOLVED-COMPLETED" in Get Approval Page
    
      Examples:
      |segmentName  |segmentDescription          |releasevalue|Condition Group|Attribute  | Comparator| Value| Operator| Comments  |
      |SegmentQaAuto|TestSegment_Auto Description| Release 1   | A            |State      | =         |  ME  | N/A     | TestAuto  |
      
      
Scenario Outline: Create Product for Standalone
  	And the homepage title "Product Catalog" should be displayed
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
    And the user click on Go To Review button
    And the user should navigate to "Review & Submit" Review & Submit screen
    And the user click on Submit for approval button
    And the user should navigate to "Approval" Approval screen
    And the user click on Go button
    And the user should navigate to "Get Approval" Get Approval screen
    And the user should able to view "Please approve or reject this product" Please approve or reject this product in Get Approval Screen
    And the user enter the <Comments> comments in box
    And the user click on Approve button
    
    Examples:
      |Segment       | ProductShortDescription| ProductName   | ProductCategory| ProductDescription | MinNetworkSpeed | LegacyID | PartnerID |PricingType | FloorPrice |  Amount |displayPriority| cartpriority|FloorPrice | Eyebrow | Tooltip |subpricetext|Offerlength |EarlyTermFee|SpeedTier |DownSpeed|UpSpeed |Latency |Datacap|  Type    | Field      | Value     | Priority | SegmentName   | Comments |ProductName   |
      |SegmentQaAuto |Example Description     | ProductQaAuto | Internet       | Test Product       |      1000       | Legacy12 | Partner12 |Monthly     |     20     |  30     |     12        |      34     |    5      | Eyebrow | Tooltip |       $3   |      10    |      $5     | 100     |   1000  |1000    |Test    | 1000  | Override | Badge Text | Test Data |    25    | SegmentQaAuto | TestAuto |ProductQaAuto |
    
      
Scenario Outline: Create Promotion 
 	And the homepage title "Product Catalog" should be displayed
 	And the User click on + icon
    And the user click on Create Promotion in Home Page
    And the user should navigate to Promotion Details "Promotion Details" screen
    And the user click the All companies checkbox in Promotion Details Page
    And the user click the All Service Type Classes checkbox in Promotion Details Page
    And the user click the All Customer Interaction Type value from Active dropdown in Promotion Details Page
    And the user click the All Product Types checkbox in Promotion Details Page
    And the user enter promotion name in <PromotionName> name field in Promotion Details Page
    #And the user enter start date in calander field in Promotion Details Page
    #And the user enter end date in calander filed in Promotion Details Page
    #And the user select release value<release value> from release dropdown in Promotion Details Page
    And the user enter the value into <PromotionShortDescription> promotion short description field in Promotion Details Page
    And the user enter <DisplayPriority> in display priority field in Promotion Details Page
    And the user enter the value into <CartPriority> cart priority field in Promotion Details Page
    And the user select Promotion type from <PromotionType> promotion type dropdown in Promotion Details Page
    And the user enter the value into <LegacyID> legacy id field in Promotion Details Page
    And the user enable all channels checkbox in Promotion Details Page
    And the user click on next button
    And the user should navigate to "Applies To" Applies To screen
    And the user select <ProductName> product name from product dropdown in Applies To screen
    And the user click on next button
    And the user should navigate to "Dependencies" Dependencies screen
    And the user enable no product dependency checkbox
    And the user click on next button
    And the user should navigate to "Segments" Segments screen
    And the user select <Segment> segment value from applies to the segments dropdown
    And the user click on next button
    And the user should navigate to "Promotion Data Override" Promotion Data Override
    And the user click on "Add Offer Data Override" Add Offer Data Override button
    And the user select <Type> Type from Type Dropdown
    And the user Enter <Priority> Priority from OverrideSession
    And the user select <Field> Field from Field Dropdown
    And the user Enter <Value> in Value Field
    And the user select <Segment> segment value from Override Session for Promotion
    And the user click on Submit button
    And the user click on go to review button in define promotion page
    And the user should navigate to "Review & Submit" Review and Submit screen
    And the user click on Submit for Approval button in Promotion details screen
    And the user click on Go button
    And the user should navigate to "Get Approval" Get Approval screen
    And the user should see "Please approve or reject this promotion" Please approve or reject this promotion
    And the user should enter the <comments> comments in Get Approval Screen 
    And the user should see "Reject" Reject button
    And the user should see "Save for later" Save for later button
    And the user click on Approve button
    And the user check work status as "RESOLVED-COMPLETED"
    
      Examples:
     | PromotionName  |ProductName   |Segment      |PromotionType| PromotionShortDescription   |DisplayPriority |CartPriority |LegacyID|Type     | Field    | Value    |SegmentName   | Priority | comments |
     | PromotionQaAuto|ProductQaAuto |SegmentQaAuto| Included    | Promotion_Short_Description |       23       |      25     | 12     |Override |Legacy ID | Testdata |SegmentQaAuto |     2    | TestAuto |
  
      
      
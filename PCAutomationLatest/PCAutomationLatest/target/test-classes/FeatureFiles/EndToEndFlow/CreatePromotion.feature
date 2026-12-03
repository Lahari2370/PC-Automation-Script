@Promotion
Feature: Create Promotion
  As a user, I want to create a Promotion.
  @CreatePromotion_Sanity
  Scenario Outline: Create Promotion
    Given I Launch the "Env_QA" in browser
    When I enter valid credentials and login
    And I should navigate to home page
    And I click on + icon
    And I select Create Promotion
    And I should navigate to Promotion Details "Promotion Details" screen
    And I select the All companies checkbox
    And I select the All Service Type Classes checkbox
    And I select customer Interaction type value from <Customer Interaction Type> dropdown.
    And I enter promotion name in <Promotion name> name field.
    #And I enter start date in calander field
    #And I enter end date in calander filed
    #And I select release value<release value> from release dropdown
    And I enter "1" in display priority field
    And I pass the value into <Promotion Short Description> promotion short description field
    And I pass the value into <Cart Priority> cart priority field
    And I select Promotion type from <promotion type> promotion type dropdown
    And I pass the value into <LegacyID> legacy id field
    And I enable all channels checkbox
    And I click on next button
    And I should navigate to "Applies To" Applies To screen
    And I select <Product Name> product name from product dropdown in Applies To screen
    And I click on next button
    And I should navigate to "Dependencies" Dependencies screen
    And I enable no product dependency checkbox
    And I click on next button
    And I should navigate to "Segments" Segments screen
    And I select <Segment> segment value from applies to the segments dropdown
    And I click on next button
    And I should navigate to "Promotion Data Override" Promotion Data Override
    And I click on "Add Offer Data Override" Add Offer Data Override button
    And I select <Type> Type from Type Dropdown
    And I Enter <Priority> Priority from Override Session
    And I select <Field> Field from Field Dropdown
    And I Enter <Value> in Value Field
    And I select <Segment Name> segment value from Override Session
    And I click on Submit button
    And I click on go to review button in define promotion page
    And I should navigate to Review and Submit screen
    And I click on Submit for Approval button in Promotion details screen
    And I click on Go button
    And I should navigate to Get Approval screen
    And I click on Approve button
    Then I check work status as "Resolved-Completed"
    And I expand the navigation button
    And I click on Promotions folder from left navigation bar
    And I should navigate to Promotion landing page title "Promotions"
    And I validate the column Names in Promotion landing page
    And I click on search Icon
    And I search with Promotion Name <Promotion name> in search bar in Promotion landing page and click on Enter
    And I click on <Promotion name> Promotion Name in table
    And I should navigate to Promotion details "Details" screen in Promotion landing page
    And I should view Promotion Details "Promotion Details" section Label in Promotion landing page
    And I should view Promotion Name "Promotion Name" label in Promotion landing page
    And I should view Promotion Short Description "Promotion Short Description" label in Promotion landing page
    And I should view Promotion ID "Promotion ID" label in Promotion landing page
    And I should view All Companies "All Companies" label in Promotion landing page
    And I should view Company "Company" label in Promotion landing page
    And I should view All Service Type Classes "All Service Type Classes" label in Promotion landing page
    And I should view Service Type Class "Service Type Class" label in Promotion landing page
    And I should view All Customer Interaction Type "All Customer Interaction Type" label in Promotion landing page
    And I should view Customer Interaction Type "Customer Interaction Type" label in Promotion landing page
    And I should view Product Type "Product Type" label in Promotion landing page
    And I should view Display Priority "Display Priority" label in Promotion landing page
    And I should view Cart Priority "Cart Priority" label in Promotion landing page
    And I should view Release "Release" label in Promotion landing page
    And I should view Miscellaneous Offer "Miscellaneous Offer" section label in Promotion landing page 
    And I should view Offer "Offer" label in Promotion landing page
    And I should view Value "Value" label in Promotion landing page
    And I should view Promotion Type "Promotion Type" label in Promotion landing page
    And I should view Is Term Promotion "Is Term Promotion" label in Promotion landing page
    And I should view Discount Calculation "Discount Calculation" label in Promotion landing page
    And I should view Discount "Discount" label in Promotion landing page
    And I should view Description "Description" label in Promotion landing page
    And I should view Start Date "Start Date" label in Promotion landing page
    And I should view End Date "End Date" label in Promotion landing page
    And I should view All Channels "All Channels" label in Promotion landing page
    And I should view Channels "Channels" label in Promotion landing page
    And I should view Legacy ID "Legacy ID" label in Promotion landing page
    And I should view Partner ID "Partner ID" label in Promotion landing page
    And I should view Min Cardinality "Min Cardinality" label in Promotion landing page
    And I should view Max Cardinality "Max Cardinality" label in Promotion landing page
    And I should view Applies to "Applies To" section label in Promotion landing page    
    And I should view All Products "All Products" label in Promotion landing page
    And I should view Products "Products" label in Promotion landing page
    And I should view Apply Type "Apply Type" label in Promotion landing page 
    And I should view Incompatible Promotions "Incompatible Promotions" label in Promotion landing page
    And I should view Related/Combined Promotions "Related/Combined Promotions" label in Promotion landing page
    And I should view Drop Promotion "Drop Promotion" label in Promotion landing page
    And I should view Depends On "Dependencies" section label in Promotion landing page
    And I should view No product dependency "No product dependency" label in Promotion landing page
    And I should view Depends On Products "Depends On Products" label in Promotion landing page
    And I should view Segments "Segments" section label in Promotion landing page
    And I should view All Segments "All Segments" label in Promotion landing page
    And I should view Applies To Segments "Applies To Segments" label in Promotion landing page
    And I should view Promotion Data Override "Promotion Data Override" label in Promotion landing page
    And I click on backword button
    And I should navigate back to Promotion landing page title "Promotions"
    And I click on History button
    And I should navigate to Promotion History List "Promotion History List" table with columns
    And I validate the column Names in Promotion History landing page
    And I click on search icon in Promotion History landing page
    And I search with Promotion Name <Promotion name> in search bar in Promotion history landing page and click on Enter
    And I click on <Promotion name> Promotion Name in table in Promotion history landing page
    And I should navigate to Promotion details "Details" screen in Promotion History landing page details screen
    And I should view Promotion Details "Promotion Details" section Label in Promotion History landing page details screen
    And I should view Promotion Name "Promotion Name" label in Promotion History landing page details screen
    And I should view Promotion Short Description "Promotion Short Description" label in Promotion History landing page details screen
    And I should view Promotion ID "Promotion ID" label in Promotion History landing page details screen
    And I should view All Companies "All Companies" label in Promotion History landing page details screen
    And I should view Company "Company" label in Promotion History landing page details screen
    And I should view All Service Type Classes "All Service Type Classes" label in Promotion History landing page details screen
    And I should view Service Type Class "Service Type Class" label in Promotion History landing page details screen
    And I should view All Customer Interaction Type "All Customer Interaction Type" label in Promotion History landing page details screen
    And I should view Customer Interaction Type "Customer Interaction Type" label in Promotion History landing page details screen
    And I should view Product Type "Product Type" label in Promotion History landing page details screen
    And I should view Display Priority "Display Priority" label in Promotion History landing page details screen
    And I should view Cart Priority "Cart Priority" label in Promotion History landing page details screen
    And I should view Release "Release" label in Promotion History landing page details screen
    And I should view Miscellaneous Offer "Miscellaneous Offer" section label in Promotion History landing page details screen
    And I should view Offer "Offer" label in Promotion History landing page details screen
    And I should view Value "Value" label in Promotion History landing page details screen
    And I should view Promotion Type "Promotion Type" label in Promotion History landing page details screen
    And I should view Is Term Promotion "Is Term Promotion" label in Promotion History landing page details screen
    And I should view Discount Calculation "Discount Calculation" label in Promotion History landing page details screen
    And I should view Discount "Discount" label in Promotion History landing page details screen
    And I should view Description "Description" label in Promotion History landing page details screen
    And I should view Start Date "Start Date" label in Promotion History landing page details screen
    And I should view End Date "End Date" label in Promotion History landing page details screen
    And I should view All Channels "All Channels" label in Promotion History landing page details screen
    And I should view Channels "Channels" label in Promotion History landing page details screen
    And I should view Legacy ID "Legacy ID" label in Promotion History landing page details screen
    And I should view Partner ID "Partner ID" label in Promotion History landing page details screen
    And I should view Min Cardinality "Min Cardinality" label in Promotion History landing page details screen
    And I should view Max Cardinality "Max Cardinality" label in Promotion History landing page details screen
    And I should view Applies to "Applies To" section label in Promotion History landing page details screen    
    And I should view All Products "All Products" label in Promotion History landing page details screen
    And I should view Products "Products" label in Promotion History landing page details screen
    And I should view Apply Type "Apply Type" label in Promotion History landing page details screen
    And I should view Incompatible Promotions "Incompatible Promotions" label in Promotion History landing page details screen
    And I should view Related/Combined Promotions "Related/Combined Promotions" label in Promotion History landing page details screen
    And I should view Drop Promotion "Drop Promotion" label in Promotion History landing page details screen
    And I should view Depends On "Dependencies" section label in Promotion History landing page details screen
    And I should view No product dependency "No product dependency" label in Promotion History landing page details screen
    And I should view Depends On Products "Depends On Products" label in Promotion History landing page details screen
    And I should view Segments "Segments" section label in Promotion History landing page details screen
    And I should view All Segments "All Segments" label in Promotion History landing page details screen
    And I should view Applies To Segments "Applies To Segments" label in Promotion History landing page details screen
    And I should view Promotion Data Override "Promotion Data Override" label in Promotion History landing page details screen
    Examples:
      |Customer Interaction Type | Promotion name      |Segment      |Product Name | Promotion Type|Promotion Short Description|Cart Priority|LegacyID| Type     | Field     | Value    |Segment Name   | Priority      | 
      |Active                    | PromotionAuto       |SegmentAuto  | ProductAuto | Included      |Promotion_Short_Description|2            | 12     | Override |Legacy ID  | Testdata |SegmentAuto    | Test Priority |
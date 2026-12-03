@PromotionHistoryLandingDetailsPage
@Regression
Feature: Promotion History Landing Details Page
  As a user, I want to create a Promotion.


 
  Scenario Outline: Promotion History landing  Details page validation
    Given the user navigates to the application URL
  	When the user enters valid login credentials
  	Then clicks on the login button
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
    And the user select <Segment> segment value from Override Session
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
    And the user expand the navigation button
    And the user click on Promotions folder from left navigation bar
    And the user should navigate to Promotion landing page title "Promotions"
    And the user validate the column Names in Promotion landing page
    And the user click on search Icon
    And the user search with Promotion Name <PromotionName> in search bar in Promotion landing page and click on Enter
    And the user click on <PromotionName> Promotion Name in table
    And the user should navigate to Promotion details "Details" screen in Promotion landing page
    And the user should view Promotion Details "Promotion Details" section Label in Promotion landing page
    And the user should view Promotion Name "Promotion Name" label in Promotion landing page
    And the user should view Promotion Short Description "Promotion Short Description" label in Promotion landing page
    And the user should view Promotion ID "Promotion ID" label in Promotion landing page
    And the user should view All Companies "All Companies" label in Promotion landing page
    And the user should view Company "Company" label in Promotion landing page
    And the user should view All Service Type Classes "All Service Type Classes" label in Promotion landing page
    And the user should view Service Type Class "Service Type Class" label in Promotion landing page
    And the user should view All Customer Interaction Type "All Customer Interaction Type" label in Promotion landing page
    And the user should view Customer Interaction Type "Customer Interaction Type" label in Promotion landing page
    And the user should view Product Type "Product Type" label in Promotion landing page
    And the user should view Display Priority "Display Priority" label in Promotion landing page
    And the user should view Cart Priority "Cart Priority" label in Promotion landing page
    And the user should view Release "Release" label in Promotion landing page
    And the user should view Miscellaneous Offer "Miscellaneous Offer" section label in Promotion landing page 
    And the user should view Offer "Offer" label in Promotion landing page
    And the user should view Value "Value" label in Promotion landing page
    And the user should view Promotion Type "Promotion Type" label in Promotion landing page
    And the user should view Is Term Promotion "Is Term Promotion" label in Promotion landing page
    And the user should view Discount Calculation "Discount Calculation" label in Promotion landing page
    And the user should view Discount "Discount" label in Promotion landing page
    And the user should view Description "Description" label in Promotion landing page
    And the user should view Start Date "Start Date" label in Promotion landing page
    And the user should view End Date "End Date" label in Promotion landing page
    And the user should view All Channels "All Channels" label in Promotion landing page
    And the user should view Channels "Channels" label in Promotion landing page
    And the user should view Legacy ID "Legacy ID" label in Promotion landing page
    And the user should view Partner ID "Partner ID" label in Promotion landing page
    And the user should view Min Cardinality "Min Cardinality" label in Promotion landing page
    And the user should view Max Cardinality "Max Cardinality" label in Promotion landing page
    And the user should view Applies to "Applies To" section label in Promotion landing page    
    And the user should view All Products "All Products" label in Promotion landing page
    And the user should view Products "Products" label in Promotion landing page
    And the user should view Apply Type "Apply Type" label in Promotion landing page 
    And the user should view Incompatible Promotions "Incompatible Promotions" label in Promotion landing page
    And the user should view Related/Combined Promotions "Related/Combined Promotions" label in Promotion landing page
    And the user should view Drop Promotion "Drop Promotion" label in Promotion landing page
    And the user should view Depends On "Dependencies" section label in Promotion landing page
    And the user should view No product dependency "No product dependency" label in Promotion landing page
    And the user should view Depends On Products "Depends On Products" label in Promotion landing page
    And the user should view Segments "Segments" section label in Promotion landing page
    And the user should view All Segments "All Segments" label in Promotion landing page
    And the user should view Applies To Segments "Applies To Segments" label in Promotion landing page
    And the user should view Promotion Data Override "Promotion Data Override" label in Promotion landing page
    And the user click on backword button
    And the user should navigate back to Promotion landing page title "Promotions"
    And the user click on History button
    And the user should navigate to Promotion History List "Promotion History List" table with columns
    And the user validate the column Names in Promotion History landing page
    And the user click on search icon in Promotion History landing page
    And the user search with Promotion Name <PromotionName> in search bar in Promotion history landing page and click on Enter
    And the user click on <PromotionName> Promotion Name in table in Promotion history landing page
    And the user should navigate to Promotion details "Details" screen in Promotion landing page
    And the user should view Promotion Details "Promotion Details" section Label in Promotion landing page
    And the user should view Promotion Name "Promotion Name" label in Promotion landing page
    And the user should view Promotion Short Description "Promotion Short Description" label in Promotion landing page
    And the user should view Promotion ID "Promotion ID" label in Promotion landing page
    And the user should view All Companies "All Companies" label in Promotion landing page
    And the user should view Company "Company" label in Promotion landing page
    And the user should view All Service Type Classes "All Service Type Classes" label in Promotion landing page
    And the user should view Service Type Class "Service Type Class" label in Promotion landing page
    And the user should view All Customer Interaction Type "All Customer Interaction Type" label in Promotion landing page
    And the user should view Customer Interaction Type "Customer Interaction Type" label in Promotion landing page
    And the user should view Product Type "Product Type" label in Promotion landing page
    And the user should view Display Priority "Display Priority" label in Promotion landing page
    And the user should view Cart Priority "Cart Priority" label in Promotion landing page
    And the user should view Release "Release" label in Promotion landing page
    And the user should view Miscellaneous Offer "Miscellaneous Offer" section label in Promotion landing page 
    And the user should view Offer "Offer" label in Promotion landing page
    And the user should view Value "Value" label in Promotion landing page
    And the user should view Promotion Type "Promotion Type" label in Promotion landing page
    And the user should view Is Term Promotion "Is Term Promotion" label in Promotion landing page
    And the user should view Discount Calculation "Discount Calculation" label in Promotion landing page
    And the user should view Discount "Discount" label in Promotion landing page
    And the user should view Description "Description" label in Promotion landing page
    And the user should view Start Date "Start Date" label in Promotion landing page
    And the user should view End Date "End Date" label in Promotion landing page
    And the user should view All Channels "All Channels" label in Promotion landing page
    And the user should view Channels "Channels" label in Promotion landing page
    And the user should view Legacy ID "Legacy ID" label in Promotion landing page
    And the user should view Partner ID "Partner ID" label in Promotion landing page
    And the user should view Min Cardinality "Min Cardinality" label in Promotion landing page
    And the user should view Max Cardinality "Max Cardinality" label in Promotion landing page
    And the user should view Applies to "Applies To" section label in Promotion landing page    
    And the user should view All Products "All Products" label in Promotion landing page
    And the user should view Products "Products" label in Promotion landing page
    And the user should view Apply Type "Apply Type" label in Promotion landing page 
    And the user should view Incompatible Promotions "Incompatible Promotions" label in Promotion landing page
    And the user should view Related/Combined Promotions "Related/Combined Promotions" label in Promotion landing page
    And the user should view Drop Promotion "Drop Promotion" label in Promotion landing page
    And the user should view Depends On "Dependencies" section label in Promotion landing page
    And the user should view No product dependency "No product dependency" label in Promotion landing page
    And the user should view Depends On Products "Depends On Products" label in Promotion landing page
    And the user should view Segments "Segments" section label in Promotion landing page
    And the user should view All Segments "All Segments" label in Promotion landing page
    And the user should view Applies To Segments "Applies To Segments" label in Promotion landing page
    And the user should view Promotion Data Override "Promotion Data Override" label in Promotion landing page
    And the user clicks on the logout icon
    
    Examples:
     | PromotionName |ProductName |Segment    |PromotionType| PromotionShortDescription   |DisplayPriority |CartPriority |LegacyID|Type     | Field    | Value    |SegmentName | Priority | comments |
     | PromotionAuto |ProductAuto |SegmentAuto| Included    | Promotion_Short_Description |       23       |      25     | 12     |Override |Legacy ID | Testdata |SegmentAuto |     2    | TestAuto |
  
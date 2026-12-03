@PRODUCT
Feature: Create Standalone Product
  As a user, I want to create a standalone product with all required details.
  @CreateProduct_Sanity
  Scenario Outline: Create Product for Standalone
    Given I Launch the "Env_QA" in browser
    When I enter valid credentials and login
    And I should navigate to home page
    And  I click on + icon
    And I select Create Product
    And I should navigate to Collect Product Details screen
    And I select the All companies checkbox
    And I select the All Service Type Classes checkbox
    And I select the All Customer Interaction Type checkbox
    #And I select Customer Interaction Type <Customer Interaction Type> from the dropdown of Customer Interaction Type
    And I select the Standalone Product checkbox
    And I enter Product Short Description <Product Short Description> in the Product Short Description field
    And I enter Product Name <Product Name> in the Product Name field
    And I enter Product Category <Product Category> in the Product Category field
    And I enter Product Description <Product Description> in the Product Description field
    And I enter Min Network Speed <Min Network Speed> in the Min Network Speed field
    And I enter Legacy ID <Legacy ID> in the Legacy ID field
    And I enter Partner ID <Partner ID> in the Partner ID field
    And I click on next button
    And I should navigate to "Availability" Availability screen
    And I select segment <Segment> from segments dropdown
    And I select All Channels checkbox in Availability screen
    And I click on next button
    And It should navigate to "Pricing" pricing screen
    And I select the pricing type as "Monthly" from pricing dropdown
    And I enter the Floor Price "Floor Price" pricing screen
    And I pass the value to amount field based on selected pricing "100"
    And I click on next button
    And It should navigate to Website UI "Website UI" screen
    And I enter <display Priority> value in display priority field
    And I enter <cart priority> value in Cart priority field
    And I enter <Eyebrow> value in Eyebrow field
    And I enter <Tooltip> value in Tooltip field
    And I enter <sub price text> value in sub price text
    And I select show badge check box
    And I select Recommended check box
    #And I pass the value <Feature body> to Feature body
    #And I click on add feature button under Feature Topics section
    #And I pass value <Feature Topic> to the Feature Topics body
    And I pass value to <Offer length> Offer length field
    #And I pass value to <Feature Disclaimer> Feature Disclaimer field
    And I pass value to <Early Term Fee> early term fee field
    And I pass value to <Speed Tier> speed tier field
    And I pass value to <Down Speed> down speed field
    And I pass value to <Up Speed> up speed filed
    And I pass value to <Latency> latency field
    And I pass value to <Data cap> data cap field
    And I should navigate to "Product Data Override" Product Data Override
    And I click on "Add Offer Data Override" Add Offer Data Override for Product
    And I select <Type> Type from Type Dropdown in Product
    And I Enter <Priority> Priority from Override Session
    And I select <Field> Field from Field Dropdown in Product
    And I Enter <Value> in Value Field in Product
    And I select <Segment Name> segment value from Override Session
    And I click on Submit button for Override 
    And I click on Go To Review button
    And It should navigate to "Review & Submit" Review & Submit screen
    And I click on Submit for approval button
    And It should navigate to "Approval" Approval screen
    And I click on Go button
    And It should navigate to "Get Approval" Get Approval screen
    And I pass the "Approve" comments in box
    And I click on Approve button
    Then I check work status as "Resolved-Completed"
    And I expand the navigation button
    And I click on Products folder from left navigation bar
    And I should navigate to product landing page title "Products"
    And I validate the column Names in product landing page
    And I search with Product Name <Product Name> in search bar in product landing page and click on Enter
    And I click on <Product Name> Product Name in table
    And I should navigate to Product Details "Details" screen
    And user should view Product Details "Product Details" section
    And user should view Product Name "Product Name" label
    And user should view Product Short Description "Product Short Description" label
    And user should view Product ID "Product ID" label
    And user should view All Companies "All Companies" label
    And user should view Company "Company" label
    And user should view All Service Type Classes "All Service Type Classes" label
    And user should view Service Type Class "Service Type Class" label
    And user should view Customer Interaction Type "All Customer Interaction Type" label
    #And user should view Conversion Type "Conversion Type" label
    And user should view Standalone Product "Standalone Product" label
    And user should view Release "Release" label
    And user should view Product Category "Product Category" label
    And user should view Product Description "Product Description" label
    And user should view Start Date "Start Date" label
    And user should view End Date "End Date" label
    And user should view Min Network Speed "Min Network Speed" label
    And user should view Min Cardinality "Min Cardinality" label
    And user should view Max Cardinality "Max Cardinality" label
    And user should view Legacy ID "Legacy ID" label
    And user should view Partner ID "Partner ID" label
    And user should view Product Availability "Availability" section label
    And user should view All Segments "All Segments" label
    And user should view Segments "Segments" label
    And user should view All Channels "All Channels" label
    And user should view Channel(s) "Channel(s)" label
    And user should view Product Pricing "Pricing" section label
    And user should view Pricing Type "Pricing Type" label
    And user should view Amount "Amount" label
    And user should view Floor Price "Floor Price" label
    And user should view UI Component "Website UI" section label
    And user should view Display Priority "Display Priority" label
    And user should view Cart Priority "Cart Priority" label
    And user should view Eyebrow "Eyebrow" label
    And user should view Tooltip "Tooltip" label
    And user should view Sub-Price Text "Sub-Price Text" label
    And user should view Show Badge "Show Badge" label
    And user should view Badge Text "Badge Text" label
    And user should view Badge Priority "Badge Priority" label
    And user should view Recommended "Recommended" label
    And user should view Feature Body "Feature Body" label
    And user should view Feature Topics "Feature Topics" label
    And user should view Name "Name" label in product landing page
    And user should view Feature Disclaimer "Feature Disclaimer" label
    And user should view Offer Length "Offer Length" label
    And user should view Broadband Label "Broadband Label" section label
    And user should view Product Name "Product Name" label
    And user should view Monthly Price "Monthly Price" label
    And user should view Monthly Price Disclaimer "Monthly Price Disclaimer" label
    And user should view Provider Monthly Charges Fees "Provider Monthly Charges Fees" section label
    And user should view Fee Description "Fee Description" label
    And user should view One Time Fees "One TIme Fees" section label
    And user should view Early Term Fee "Early Term Fee" label
    And user should view Speed Tier "Speed Tier" label
    And user should view Down Speed "Down Speed" label
    And user should view Up Speed "Up Speed" label
    And user should view Latency "Latency" label
    And user should view Data Cap "Data Cap" label
    And user should view Unique Plan ID "Unique Plan ID" label
    And user should view Product Data Override "Product Data Override" label
    And I click on backword button
    And I should navigate to product landing page title "Products"
    And I click on History button
    And user should view Product Specification History "Product Specification History" label in products history page
    And user should validate all the columns in Product History page column Names
    And I search with Product Name <Product Name> in search bar in product History landing page and click on Enter
    And I click on <Product Name> Product Name in product History landing page table
    And I should navigate to Product Details "Details" screen
    And user should view Product Details "Product Details" section
    And user should view Product Name "Product Name" label
    And user should view Product Short Description "Product Short Description" label
    And user should view Product ID "Product ID" label
    And user should view All Companies "All Companies" label
    And user should view Company "Company" label
    And user should view All Service Type Classes "All Service Type Classes" label
    And user should view Service Type Class "Service Type Class" label
    And user should view Customer Interaction Type "All Customer Interaction Type" label
   # And user should view Conversion Type "Conversion Type" label
    And user should view Standalone Product "Standalone Product" label
    And user should view Release "Release" label
    And user should view Product Category "Product Category" label
    And user should view Product Description "Product Description" label
    And user should view Start Date "Start Date" label
    And user should view End Date "End Date" label
    And user should view Min Network Speed "Min Network Speed" label
    And user should view Min Cardinality "Min Cardinality" label
    And user should view Max Cardinality "Max Cardinality" label
    And user should view Legacy ID "Legacy ID" label
    And user should view Partner ID "Partner ID" label
    And user should view Product Availability "Availability" section label
    And user should view All Segments "All Segments" label
    And user should view Segments "Segments" label
    And user should view All Channels "All Channels" label
    And user should view Channel(s) "Channel(s)" label
    And user should view Product Pricing "Pricing" section label
    And user should view Pricing Type "Pricing Type" label
    And user should view Amount "Amount" label
    And user should view Floor Price "Floor Price" label
    And user should view UI Component "Website UI" section label
    And user should view Display Priority "Display Priority" label
    And user should view Cart Priority "Cart Priority" label
    And user should view Eyebrow "Eyebrow" label
    And user should view Tooltip "Tooltip" label
    And user should view Sub-Price Text "Sub-Price Text" label
    And user should view Show Badge "Show Badge" label
    And user should view Badge Text "Badge Text" label
    And user should view Badge Priority "Badge Priority" label
    And user should view Recommended "Recommended" label
    And user should view Feature Body "Feature Body" label
    And user should view Feature Topics "Feature Topics" label
    And user should view Name "Name" label in product landing page
    And user should view Feature Disclaimer "Feature Disclaimer" label
    And user should view Offer Length "Offer Length" label
    And user should view Broadband Label "Broadband Label" section label
    And user should view Product Name "Product Name" label
    And user should view Monthly Price "Monthly Price" label
    And user should view Monthly Price Disclaimer "Monthly Price Disclaimer" label
    And user should view Provider Monthly Charges Fees "Provider Monthly Charges Fees" section label
    And user should view Fee Description "Fee Description" label
    And user should view One Time Fees "One TIme Fees" section label
    And user should view Early Term Fee "Early Term Fee" label
    And user should view Speed Tier "Speed Tier" label
    And user should view Down Speed "Down Speed" label
    And user should view Up Speed "Up Speed" label
    And user should view Latency "Latency" label
    And user should view Data Cap "Data Cap" label
    And user should view Unique Plan ID "Unique Plan ID" label
    And user should view Product Data Override "Product Data Override" label
    Examples:
      |Segment           | Product Short Description| Product Name          | Product Category | Product Description | Min Network Speed | Legacy ID | Partner ID |display Priority| cart priority|Floor Price | Eyebrow| Tooltip |sub price text|Offer length |Early Term Fee|Speed Tier     |Down Speed|Up Speed  |Latency |Data cap|  Type    | Field      | Value     |  Priority     |
      |SegmentAuto       |Example Description       | ProductAuto           | Internet         | Test Product        | 1000              |Legacy123  | Partner123 |12              |34            |    5       |Eyebrow |Tooltip  |        $3	   |10           |$5            | 100           |1000      |1000      |Test    |1000    | Override | Legacy ID| Test Data | Test Priority |

      
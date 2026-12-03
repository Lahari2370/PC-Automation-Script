@Segment
Feature: Create Segment
  As a user, I want to create a segment.
  @CreateSegment_Sanity
  Scenario Outline: Create Segment
    Given I Launch the "Env_QA" in browser
    When I enter valid credentials and login
    And I should navigate to home page
    And I click on + icon
    And I select Create Segment
		And I select the All companies checkbox
		And I should see "All Service Type Classes" All Service Type Classes checkbox in segment details page under define segment stage
    And I should see "Service Type Class" Service Type Class dropdown in segment details page under define segment stage
    #And Validate service type class dropdown values
		And I select the All Service Type Classes checkbox
   # And "Service Type Class" dropdown field should be disapper
    And I should see "Name" Name field in segment details page under define segment stage
    And I should see "Description" Description field in segment details page under define segment stage
    And I should see "Start Date" Start Date field in segment details page under define segment stage
    And I should see "End Date" End Date field in segment details page under define segment stage
    And I should see "Release" Release dropdown in segment details page under define segment stage
    #And Validate release dropdown values
    #And I select the All companies checkbox
    #And I select the All Service Type Classes checkbox
    And I enter segment name <Segment Name> in name field.
    And I enter segment description <Segment Description> in description field.
    #And I enter start date in calander field
    #And I enter end date in calander filed
    #And I select release value<release value> from release dropdown
    And I click on next button
    And I should navigate to "Dependencies" Dependencies screen
    And I click on add master list filters
    And I select condition group <Condition Group> from master list filters
    And I select attribute <Attribute> from master list filters
    And I select comparator <Comparator> from master list filters
    And I select value <Value> from master list filters
    And I select operator <Operator> from master list filters
    And I click on submit button
    And I click on go to review button
   # And I should navigate to "Review & Submit" Review & Submit screen with details.
    And I should see the work status as "REVIEW"
    And I click on Submit for Approval button
    And I should see the work status as "PENDING-APPROVAL"
    And I should navigate to "Approval" Screen
    And I click on Go button
    And I should navigate to Get Approval screen
    And I click on Approve button
    Then I should see Work status updated as "RESOLVED-COMPLETED"
    And I expand the navigation button
    And I click on segments folder from left navigation bar
    And I should navigate to segment landing page title "Segments"
    And I validate the column Names in Segment landing page
    And I search with SegmentName <Segment Name> in search bar in segment landing page and click on Enter
    And I click on <Segment Name> Segment Name in table
    And I should navigate to Details "Details" screen
    And user should view Segment Details "Segment Details" section
    And user should view Name "Name" label
    And user should view Description "Description" label
    And user should view Start Date "Start Date" label
    And user should view End Date "End Date" label
    And user should view Release "Release" label
    And user should view All Companies "All Companies" label
    And user should view Companies "Company" label
    And user should view All Service Type Classes "All Service Type Classes" label
    And user should view Service Type Class "Service Type Class" label
    And user should view Dependencies "Dependencies" label section
    And user should view Advanced Filters "Advanced Filters" label 
    And user should view Master List Filters "Master List Filters" label
    And user should view Condition Group "Condition Group" label
    And user should view Attribute "Attribute" label
    And user should view Comparator "Comparator" label
    And user should view Value "Value" label
    And user should view Operator "Operator" label
    And I click on backword button
    And I should navigate back to segment landing page title "Segments"
    And I click on History button
    And I validate the column Names in History landing page
    And I click on search icon
    And I search with SegmentName <Segment Name> in search bar in segment history landing page and click on Enter
    And I click on <Segment Name> Segment Name in table in segment history landing page
    And I should navigate to Details "Details" screen
    And user should view Segment Details "Segment Details" section
    And user should view Name "Name" label
    And user should view Description "Description" label
    And user should view Start Date "Start Date" label
    And user should view End Date "End Date" label
    And user should view Release "Release" label
    And user should view All Companies "All Companies" label
    And user should view Companies "Company" label
    And user should view All Service Type Classes "All Service Type Classes" label
    Then user should view Service Type Class "Service Type Class" label
    Then user should view Dependencies "Dependencies" label section
    Then user should view Advanced Filters "Advanced Filters" label 
    Then user should view Master List Filters "Master List Filters" label
    Then user should view Condition Group "Condition Group" label
    Then user should view Attribute "Attribute" label
    Then user should view Comparator "Comparator" label
    Then user should view Value "Value" label
    Then user should view Operator "Operator" label
    Examples:
      |Segment Name     |Segment Description           |release value|Condition Group|Attribute  | Comparator| Value| Operator|
      |SegmentAuto      |TestSegment_Auto Description  | Release 1   | A             |State      | =         |  ME  | N/A     |




    
@ReviewAndSubmitScreenOfSegment
@Regression
@Segment
Feature: ReviewAndSubmitScreenOfSegment
  As a user, I want to create a segment.

  Scenario Outline: Validate the Review and Submit screen - Create Segment

  	Then the homepage title "Product Catalog" should be displayed
    And the User click on + icon
    And the user click on Create Segment in Home page
	#And the user should navigate to "Segment Details" Segment Details in Segment Details Page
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
    And the user select condition group <conditionGroup> from master list filters in Segment Details Page
    And the user select attribute <Attribute> from master list filters in Segment Details Page
    And the user select comparator <Comparator> from master list filters in Segment Details Page
    And the user select value <Value> from master list filters in Segment Details Page
    And the user select operator <Operator> from master list filters in Segment Details Page
    And the user click on submit button in Segment Details Page
    And the user click on go to review button in Segment Details Page
    And the user should navigate to "Review & Submit"  in ReviewAndSubmit Page
    And the user should see the work status as "REVIEW" in ReviewAndSubmit Page
   	And the user click on Submit for Approval button in ReviewAndSubmit Page
    
     Examples:
      |segmentName  |segmentDescription       |release value|conditionGroup|Attribute | Comparator| Value| Operator|
      |SegmentQAAuto|Segment_Auto Description | Release 1   |      A       |State     |    =      |  ME  | N/A     |
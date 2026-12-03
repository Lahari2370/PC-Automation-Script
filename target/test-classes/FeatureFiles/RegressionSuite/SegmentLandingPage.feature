@SegmentLandingPage
@Regression
@Segment
Feature: Segment Landing Page
  As a user, I want to create a segment.

  Scenario Outline: Segment Landing Page validation
  Scenario Outline: Validate all the columns in the Segment Landing screen.
  Scenario Outline: Validate the Version column on the Segment Landing screen.
  Scenario Outline: Validate the data shown in the columns for a particular Segment.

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
    And the user should navigate to "Review & Submit"  in ReviewAndSubmit Page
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
    And the user expand the navigation button
    And the user click on segments folder from left navigation bar
    And the user should navigate to segment landing page title "Segments"
    And the user validate the column Names in Segment landing page
    And the user search with SegmentName <segmentName> in search bar in segment landing page and click on Enter
    And the user click on <segmentName> Segment Name in table
    
     Examples:
      |segmentName   |segmentDescription       |Condition Group|Attribute  | Comparator| Value| Operator| Comments  |
      |SegmentQAAuto |Segment_Auto Description |          A    |State      | =         |  ME  | N/A     | TestAuto  |
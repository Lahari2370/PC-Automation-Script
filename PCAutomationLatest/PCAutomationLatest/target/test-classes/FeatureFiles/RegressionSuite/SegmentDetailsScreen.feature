@SegmentDetailsScreen
@Segment
@Regression
Feature: Segment Details Screen Validation
  Scenario Outline: Segment details screen validation with user data
    Given the user navigates to the application URL
  	When the user enters valid login credentials
  	And clicks on the login button
  	Then the homepage title "Product Catalog" should be displayed
    And the User click on + icon
    And the user click on Create Segment in Home page
   # Then the user should navigate to "Segment Details" Segment Details in Segment Details Page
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
   	And the user clicks on the logout icon
    
    Examples:
      |segmentName      |segmentDescription           |     
      |SegmentAuto      |TestSegment_Auto Description  |
    

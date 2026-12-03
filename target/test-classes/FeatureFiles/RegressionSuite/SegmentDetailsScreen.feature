@SegmentDetailsScreen
@Segment
@Regression
Feature: Segment Details Screen Validation

  Scenario Outline: Validate the Details screen - Create Segment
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
    
    Examples:
      |segmentName |  segmentDescription     |     
      |SegmentAuto |Segment_Auto Description |
      
      
@SegmentDetailsScreenErrorValidation
      Scenario Outline: Segment details screen warning validation with mandatory fields
      Scenario Outline: Validate all the field and the data entered while creating the Segment
  	Then the homepage title "Product Catalog" should be displayed
    And the User click on + icon
    And the user click on Create Segment in Home page
    And the User enter segment name <segmentName> in name field in Segment Details Page
    And the User click on next button in Segment Details Page
    And the user should be able to encounter the warning message as "Error Cannot be blank" for SegmentDescription.
    And the User enter segment description <segmentDescription> in description field in Segment Details Page
    And the user clear the value entered in Segment name filed
    And the User click on next button in Segment Details Page
    And the user should be able to encounter the warning message as "Error Cannot be blank" for SegmentName.
    And the User enter segment name <segmentName> in name field in Segment Details Page
    And the User click on next button in Segment Details Page
    
    
     Examples:
      |segmentName  |  segmentDescription     |     
      |SegmentQaAuto|Segment_Auto Description |

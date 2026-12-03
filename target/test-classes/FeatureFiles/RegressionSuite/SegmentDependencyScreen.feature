@DependenciesScreen
@Regression
@Segment
Feature: Dependencies Screen Validation

  	  Scenario Outline: Validate the Dependencies screen - Create Segment
      Scenario Outline: Validate the status of the segment before Approval.
  	  Scenario Outline: Validate the Get Approval screen - Create Segment
      Scenario Outline: Validate the Status of the Segment after Approval
      Scenario Outline: Validate the status of the segment after Reject
      Scenario Outline: Validate the Approval name and Updated name of the approval Segment.
     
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
    And the user should navigate to "Dependencies" Dependencies screen in Segment Details Page
    And the user click on add master list filters in Segment Details Page
    And the user select condition group <Condition Group> from master list filters in Segment Details Page
    And the user select attribute <Attribute> from master list filters in Segment Details Page
    And the user select comparator <Comparator> from master list filters in Segment Details Page
    And the user select value <Value> from master list filters in Segment Details Page
    And the user select operator <Operator> from master list filters in Segment Details Page
    And the user click on submit button in Segment Details Page
    And the user click on go to review button in Segment Details Page
    And the user clicks on the logout icon
    
    Examples: 
      |segmentName      |segmentDescription            |release value|Condition Group|Attribute  | Comparator| Value| Operator|
      |SegmentAuto      |TestSegment_Auto Description  | Release 1   | A             |State      | =         |  ME  | N/A     |
    

    
@SegmentDependencyScreenErrorValidation
    Scenario Outline: SegmentDependencyScreenErrorValidation.
      
    Given the user navigates to the application URL
  	When the user enters valid login credentials
  	And clicks on the login button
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
    And the user should navigate to "Dependencies" Dependencies screen in Segment Details Page
    And the user click on add master list filters in Segment Details Page
    And the user select condition group <Condition Group> from master list filters in Segment Details Page
    And the user select attribute <Attribute> from master list filters in Segment Details Page
    And the user select comparator <Comparator> from master list filters in Segment Details Page
    And the user select value <Value> from master list filters in Segment Details Page
    And the user select operator <Operator> from master list filters in Segment Details Page
    And the user click on submit button in Segment Details Page
    And the user click on go to review button in Segment Details Page  
    
    
   Examples: 
      |segmentName   |segmentDescription       |release value|Condition Group|Attribute  | Comparator| Value| Operator|
      |SegmentQaAuto |Segment_Auto Description | Release 1   | A             |State      | =         |  ME  | N/A     |
      
 
 @SegmentNotificationValidation
     Scenario Outline: Validate whether user received Notification before the Approval for Segment
     Scenario Outline: Validate whether user received Rejection Notifications for Segment
 
    
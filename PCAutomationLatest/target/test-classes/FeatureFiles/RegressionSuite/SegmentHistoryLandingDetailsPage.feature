@SegmentHistoryLandingDetailsScreen
@Regression
Feature: Segment History Landing  Details screen
  As a user, I want to create a segment.


  Scenario Outline: Validation of Segment history landing  Details screen
    Given the user navigates to the application URL
  	When the user enters valid login credentials
  	And clicks on the login button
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
    And the user click on Submit for Approval button  in ReviewAndSubmit Page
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
    And the user should navigate to Details "Details" screen
    And the user should view Segment Details "Segment Details" section
    And the user should view Name "Name" label
    And the user should view Description "Description" label
    And the user should view Start Date "Start Date" label
    And the user should view End Date "End Date" label
    And the user should view Release "Release" label
    And the user should view All Companies "All Companies" label
    And the user should view Companies "Company" label
    And the user should view All Service Type Classes "All Service Type Classes" label
    And the user should view Service Type Class "Service Type Class" label
    And the user should view Dependencies "Dependencies" label section
    And the user should view Advanced Filters "Advanced Filters" label 
    And the user should view Master List Filters "Master List Filters" label
    And the user should view Condition Group "Condition Group" label
    And the user should view Attribute "Attribute" label
    And the user should view Comparator "Comparator" label
    And the user should view Value "Value" label
    And the user should view Operator "Operator" label
    And the user click on backword button
    And the user should navigate back to segment landing page title "Segments"
    And the user click on History button
    And the user validate the column Names in History landing page
    #And the user click on search icon
    And the user search with SegmentName <segmentName> in search bar in segment history landing page and click on Enter
    And the user click on <segmentName> Segment Name in table in segment history landing page
    And the user should navigate to Details "Details" screen
    And the user should view Segment Details "Segment Details" section
    And the user should view Name "Name" label
    And the user should view Description "Description" label
    And the user should view Start Date "Start Date" label
    And the user should view End Date "End Date" label
    And the user should view Release "Release" label
    And the user should view All Companies "All Companies" label
    And the user should view Companies "Company" label
    And the user should view All Service Type Classes "All Service Type Classes" label
    And the user should view Service Type Class "Service Type Class" label
    And the user should view Dependencies "Dependencies" label section
    And the user should view Advanced Filters "Advanced Filters" label 
    And the user should view Master List Filters "Master List Filters" label
    And the user should view Condition Group "Condition Group" label
    And the user should view Attribute "Attribute" label
    And the user should view Comparator "Comparator" label
    And the user should view Value "Value" label
    And the user should view Operator "Operator" label
     And the user clicks on the logout icon
    Examples:
      |segmentName     |segmentDescription            |releasevalue|Condition Group|Attribute  | Comparator| Value| Operator| Comments  |
      |SegmentAuto     |TestSegment_Auto Description  | Release 1   | A            |State      | =         |  ME  | N/A     | TestAuto  |
      
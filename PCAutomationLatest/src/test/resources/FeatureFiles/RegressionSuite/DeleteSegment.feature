@DeleteSegment 
@Regression
Feature: Login into the Product Catalog PEGA Desktop application
  This feature verifies that users can successfully log in and log out of the Product Catalog PEGA Desktop application.

@VerifyDeleteForSegment
   Scenario Outline: Verify Delete Functionality in Product Catalog PEGA Desktop Application
  Given the user navigates to the application URL
  When the user enters valid login credentials
  And clicks on the login button
  Then the homepage title "Product Catalog" should be displayed
  And the user expand the navigation button
  And the user click on SegmentFolder
  And the user search with SegmentName <segmentName> in search bar in segment landing page
  And the user click on <segmentName> SegmentName in table 
  And the user click on Ellipsis 
  And the user click Delete button
  And the user should see "Delete Segment" Delete Segment
  And the user should see "Are you sure you want to delete this segment? This action cannot be undone." befor delete segment
  And the user click on Submit button to delete segment
  And the user click on SegmentFolder
  And the user search with SegmentName <segmentName> in search bar in segment landing page
  And the user click on <segmentName> SegmentName in table 
  
 
  
   Examples:
      |segmentName | 
      |SegmentAuto |
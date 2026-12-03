@DeleteFlow
Feature: Delete for all 3 flows Segment , Product and Promotion
  As a user, I want to Delete for all 3 flows Segment , Product and Promotion

@VerifyDeleteForSegment
   Scenario Outline: Verify Delete Functionality in Product Catalog PEGA Desktop Application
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
  
   Examples:
      |segmentName | 
      |SegmentQaAuto |
      
      
      
@VerifyDeleteForPromotion
  Scenario Outline: Validate Promotion Details Screen
 	Then the homepage title "Product Catalog" should be displayed
 	And the user expand the navigation button
  	And the user click on PromotionFolder
  	And the user search with PromotionName <promotionName> in search bar in Promotion landing page
    And the user click on <promotionName> PromotionName in table 
  	And the user click on Ellipsis 
  	And the user click Delete button for Promotion
 	And the user should see "Delete Promotion" Delete Promotion
 	And the user should see "Are you sure you want to delete this Promotion? This action cannot be undone." befor delete promotion
 	And the user click on Submit button to delete promotion
    And the user click on PromotionFolder
    And the user search with PromotionName <promotionName> in search bar in Promotion landing page
    
    Examples:
    |promotionName  |
	|PromotionQaAuto|
	
	
@VerifyDeleteForProduct
  Scenario Outline: Create Product for Standalone
  	And the homepage title "Product Catalog" should be displayed
  	And the user expand the navigation button
  	And the user click on ProductFolder
  	And the user search with ProductName <productName> in search bar in Product landing page
  	And the user click on <productName> ProductName in table 
  	And the user click on Ellipsis 
  	And the user click Delete button for Product
 	And the user should see "Delete Product" Delete Product
 	And the user should see "Are you sure you want to delete this product? This action cannot be undone." befor delete product
 	And the user click on Submit button to delete product
    And the user click on ProductFolder
    And the user search with ProductName <productName> in search bar in Product landing page
    
    Examples:
    |productName  |
	|ProductQaAuto|
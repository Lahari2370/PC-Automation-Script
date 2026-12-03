@DeletePromotion
@Regression

Feature: Promotion Details Screen
  As a user, the user want to create a Promotion.

@VerifyDeleteForPromotion
  Scenario Outline: Validate Promotion Details Screen
    Given the user navigates to the application URL
  	When the user enters valid login credentials
  	And clicks on the login button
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
    And the user click on <promotionName> PromotionName in table 
    
    Examples:
    |promotionName  |
	|PromotionQaAuto|
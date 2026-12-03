@DeleteProduct
@Regression
Feature: Create Standalone Product
  As a user, I want to create a standalone product with all required details.

@VerifyDeleteForProduct
  Scenario Outline: Create Product for Standalone
    Given the user navigates to the application URL
  	When the user enters valid login credentials
 	And clicks on the login button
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
    And the user click on <productName> ProductName in table 
    
    Examples:
    |productName  |
	|ProductQaAuto|
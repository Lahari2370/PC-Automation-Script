@Regression
Feature: Login into the Product Catalog PEGA application
  This feature verifies that users can successfully log in and log out of the Product Catalog PEGA application.

@VerifyLogin
   Scenario Outline: Verify Login Functionality in Product Catalog PEGA Application
  Given the user navigates to the application URL
  When the user enters valid login credentials
  And clicks on the login button
  Then the homepage title "Product Catalog" should be displayed
  And the user clicks on the logout icon

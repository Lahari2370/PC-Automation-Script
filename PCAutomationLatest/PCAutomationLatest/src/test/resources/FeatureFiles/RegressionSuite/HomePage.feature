@Regression
Feature: Login into the Product Catalog PEGA Desktop application
  This feature verifies that users can successfully log in and log out of the Product Catalog PEGA Desktop application.

@VerifyHomePage
   Scenario Outline: Verify Login Functionality in Product Catalog PEGA Desktop Application
  Given the user navigates to the application URL
  When the user enters valid login credentials
  And clicks on the login button
  Then the homepage title "Product Catalog" should be displayed
  And the user click on Create Segment in Home page
  And the user click on Create Product in Home Page
  And the user click on Create Promotion in Home Page
  And the user clicks on the logout icon

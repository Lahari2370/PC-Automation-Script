@PromotionDetailsScreen
@Regression
@Promotion
Feature: Promotion Details Screen
  As a user, the user want to create a Promotion.

  Scenario Outline: Validate Promotion Details Screen
 	Then the homepage title "Product Catalog" should be displayed
 	And the User click on + icon
    And the user click on Create Promotion in Home Page
    And the user should navigate to Promotion Details "Promotion Details" screen
    And the user click the All companies checkbox in Promotion Details Page
    And the user click the All Service Type Classes checkbox in Promotion Details Page
    And the user click the All Customer Interaction Type value from Active dropdown in Promotion Details Page
    And the user click the All Product Types checkbox in Promotion Details Page
    And the user enter promotion name in <PromotionName> name field in Promotion Details Page
    #And the user enter start date in calander field in Promotion Details Page
    #And the user enter end date in calander filed in Promotion Details Page
    #And the user select release value<release value> from release dropdown in Promotion Details Page
    And the user enter the value into <PromotionShortDescription> promotion short description field in Promotion Details Page
    And the user enter <DisplayPriority> in display priority field in Promotion Details Page
    And the user enter the value into <CartPriority> cart priority field in Promotion Details Page
    And the user select Promotion type from <PromotionType> promotion type dropdown in Promotion Details Page
    And the user enter the value into <LegacyID> legacy id field in Promotion Details Page
    And the user enable all channels checkbox in Promotion Details Page
    
    Examples:
      | PromotionName   |PromotionType| PromotionShortDescription   |DisplayPriority |CartPriority  |LegacyID|
      | PromotionQaAuto | Included    | Promotion_Short_Description |       23       |      25      | 12     |
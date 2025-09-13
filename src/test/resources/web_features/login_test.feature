Feature: Login Feature
  1. Verify number of products on the products page

  @LT1 @Smoke @Regression
  Scenario: Verify number of products on the products page
    Given user on the login page
    When user login with valid credentials
    Then user on the products page
    When user count the number of displayed products
    Then user should see 6 products on the page

  @LT2 @Regression
  Scenario: Verify products list on the products page
    Given user on the login page
    When user login with valid credentials "standard_user" and "secret_sauce"
    Then user on the products page
    When user count the number of displayed products
    Then user should see 6 products on the page

  @LT3 @Regression @NewFeature
  Scenario Outline: Verify products list on the products page using examples
    Given user on the login page
    When user login with valid credentials "<username>" and "<password>"
    Then user on the products page
   # When user count the number of displayed products
    Then user should see 6 products on the page

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
      | security_user | secret_sauce |
      | visual_user   | secret_sauce |

  @LT4 @Smoke @Regression
  Scenario: Verify number of products on the products page, datatable without header
    Given user on the login page
    When user login with valid data
      | standard_user | secret_sauce | 123456|
    Then user on the products page
    When user count the number of displayed products
    Then user should see 6 products on the page


  @LT5 @Smoke @Regression
  Scenario: Verify number of products on the products page, datatable with header
    Given user on the login page
    When user login with valid data with header
      | username      | password     | code   | phone     |
      | standard_user | secret_sauce | 123456 | 098876544 |
    Then user on the products page
    When user count the number of displayed products
    Then user should see 6 products on the page
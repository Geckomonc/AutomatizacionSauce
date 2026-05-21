Feature: I as user, I need to buy electronic something

  Scenario: Log on main page of electronic products
    Given I am in the main page
    When I try to enter with my credentials
    Then I can see the products

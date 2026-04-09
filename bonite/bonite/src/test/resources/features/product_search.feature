Feature: Check product availability
  Me as a store user
  I want to Product search
  To check its availability

  Scenario: Successful product search
    Given that the user navigates to the online store
    When they search for the product “tenis”
    Then they should see results related to “tenis”


Feature: Search functionality

@UI
  Scenario: Search using Keyword
    Given User is on login page
    When User search product using desired keyword in search
    Then User should be able to see the list of products as per search criteria
 
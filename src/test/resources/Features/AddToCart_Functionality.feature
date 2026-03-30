Feature: Add To Cart functionality

@UI
  Scenario: Search using Keyword
	Given User is on login page
    	When User search product using desired keyword in search
    	Then User should be able to see the list of products as per search criteria

	##Scenario: Add to cart
	When User click on Add to cart button for selected item
	Then User should be able to see the same product in Cart
 
Feature: Search Product API Testing
Background:
#Given user sets base API URL

@PositiveSearch_Product
Scenario: Verify user can search product with valid keyword
When  user send POST request with search product "top"
Then response status code should be 200
And response should contain searched products "Top"

@NegativeScenarioSearch_Product
Scenario: Verify search product without search_product parameter
When user sends POST request to products parameter 
Then response status code should be 200
And  response body code should be 400 
And response message should be "Bad request, search_product parameter is missing in POST request."




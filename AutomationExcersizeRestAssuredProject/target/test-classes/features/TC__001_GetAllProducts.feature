Feature: Product API Testing
Background:
 #Given user sets base API URL
Scenario: Get all products list
  When user sends GET request to products endpoint
  Then response status code should be 200
  And response should contain product list
  
  @NegativeScenarioAllProductListCreated
  Scenario: Verify POST method is not supported for productsList API 
  When  user sends POST request to products endpoint
  Then  response status code should be 200
  And response body code should be 405
  And response message should be  "This request method is not supported."
  
   @AllBrand
  Scenario:  Verify  user can get all  brands List 
  When user sends GET request to products endpoint
  Then response status code should be 200 
  And response should contain brands list
  
  @NegativeBrandsList
  Scenario: Verify PUT method is not supportedfor brandlist API
  When user sends PUT request to products endpoint
  Then response status code should be 200 
  And response body code should be 405 
  And response message should be  "This request method is not supported."
  
  
  


  
  


  
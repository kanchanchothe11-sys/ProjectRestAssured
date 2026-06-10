Feature:  Post Request with Login Functionality
Background:
  #Givenuser sets base API URL
  @PositiveValidLogin
 Scenario: Verify Login with valid details 
 When user sends login request with email "kanchan@gmail.com" and password "12345"
 Then response status code should be 200
 And response message should be "User exists!"
 
 @NegativeInvalidLogin
 Scenario: Verify Login without email parameter password "test123"
 When user send login request without email and password "test123"
 Then response status code should be 200
 And response body code should be 400
 And response message should be "Bad request, email or password parameter is missing in POST request." 
 
 @TC_10_NegativeInvalidUname&Pass
 Scenario: Verify Login with invalid details
 When user sends login request with invalid email "test@.com" and password "12345"
 Then response status code should be 200
  And response body code should be 404
  And response message should be "User not found!"

@TC_9_DeleteRequest
Scenario: Verify DELETE method not supported for login API
When user sends DELETE request to verify login API
Then response status code should be 200
And response body code should be 405
And response message should be "This request method is not supported."
 
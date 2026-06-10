Feature:Create user API
Scenario Outline: Verify user can create account using excel test data
When user sends  create account request using excel sheet row <row>
Then response status code should be 200
And response body code should be 201                                                                       
And response message should be "User created!"                          
 Examples:
| row |                               
|  1   |

@GetUserAccountDetails
Scenario: Verify user account details using email  
When  user send GET request by using email
Then response status code should be 200
And response body code should be 200
Then user email should match request email              

package commonStep;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import validation.Assertion;

public class CommonAssertionStep {

	private TestContext context;

	public CommonAssertionStep( TestContext context) {
		this.context=context;
	}
	//------------------ STATUS CODE VALIDATION--------------------
	@Then("response status code should be {int}")
	public void response_status_code_should_be(Integer expectedcode) {

		Assertion.statusCode(
				context.getResponse(),
				expectedcode);
	}

	//---------------RESPONSE BODY CODE----------

	@Then("response body code should be {int}")
	public void response_body_code_should_be(Integer expectedCode) {

		   int actualCode= context
		    .getResponse()
		    .jsonPath()
		    .getInt("responseCode");
		   System.out.println(actualCode);

		   Assert.assertEquals(
				   actualCode,
				   expectedCode.intValue(),
				   "Response body code mismatch");

	}

	@Then("response message should be {string}")
	public void response_message_should_be(String expectedMessage) {

	    String actualMessage = context
	            .getResponse()
	            .jsonPath()
	            .getString("message");

	    Assert.assertEquals(
	            actualMessage,
	            expectedMessage,
	            "Response message mismatch"
	    );
	}


	//------------- RESPONSE MESSAGE VALIDATION------------------------
//	@Then("response message should be  {string}")
//	public void response_message_should_be(String expectedMessage) {
//
//		String actualmessage=context
//				          .getResponse()
//				          .jsonPath()
//				          .getString("message");
//		System.out.println(actualmessage);
//
//		Assertion.verifyContains(actualmessage, expectedMessage);
//	}



	  // ==========================
    // RESPONSE BODY CONTAINS TEXT
    // ==========================

    @Then("response should contain {string}")
    public void response_should_contain(String expectedText) {

        String responseBody = context
                .getResponse()
                .getBody()
                .asString();

System.out.println(responseBody);

        Assert.assertTrue(
                responseBody.contains(expectedText),
                "Expected text not found in response body"
        );
    }


	}





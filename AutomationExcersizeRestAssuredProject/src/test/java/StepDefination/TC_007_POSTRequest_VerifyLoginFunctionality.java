package StepDefination;

import context.TestContext;
import io.cucumber.java.en.When;
import services.LoginServices;

public class TC_007_POSTRequest_VerifyLoginFunctionality {

	private TestContext context;

	public TC_007_POSTRequest_VerifyLoginFunctionality(TestContext context) {

		this.context=context;
	}

	@When("user sends login request with email {string} and password {string}")
	public void user_sends_login_request_with_email_and_password(String uname, String password) {
		  context.setResponse(
		    		LoginServices.createLoginWithUnamePass(
		    		context.getSpec(), uname, password));

	}


@When("user send login request without email and password {string}")
public void user_send_login_request_without_email_and_password(String password) {
	 context.setResponse(
    		 LoginServices.createLoginWithoutEmail(
    				 context.getSpec(), password));
}

//---TC_10_invalidUnameAndPassword
@When("user sends login request with invalid email {string} and password {string}")
public void user_sends_login_request_with_invalid_email_and_password(String uname, String password) {
	  context.setResponse(
	    		LoginServices.createLoginWithUnamePass(
	    		context.getSpec(), uname, password));
}



@When("user sends DELETE request to verify login API")
public void user_sends_delete_request_to_verify_login_api() {
    context.setResponse(
    		LoginServices.delete(
    				context.getSpec()));

}





}

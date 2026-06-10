package commonStep;
import java.io.FileNotFoundException;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.restassured.specification.RequestSpecification;

public class CommonSteps {

	private TestContext context;
	public CommonSteps(TestContext context) {
		this.context=context;
	}
	protected  RequestSpecification spec;

	@Given("user sets base API URL")
	public void user_sets_base_api_url() throws FileNotFoundException {

	        System.out.println("Base URL already initialized from Hooks");
	    }


}

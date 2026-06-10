package StepDefination;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import services.SearchProductServices;

public class TC_005_verify_SearchProductFun {

	private TestContext context;

	public TC_005_verify_SearchProductFun(TestContext context) {
		this.context=context;
	}


@When("user send POST request with search product {string}")
public void user_send_post_request_with_search_product(String productname) {

         context.setResponse(
        		           SearchProductServices
        		           .postSearchProduct(context
        		        		   .getSpec(), productname)
        		                );
}

@Then("response should contain searched products {string}")
public void response_should_contain_searched_products(String searchProduct) {

	String responseBody=context.getResponse().asString();

	  Assert.assertTrue(responseBody.contains(searchProduct));

}


@When("user sends POST request to products parameter")
public void user_sends_post_request_to_products_parameter() {

	context.setResponse(
			SearchProductServices
			.postformSearchproduct(
					context.getSpec()));


}

}

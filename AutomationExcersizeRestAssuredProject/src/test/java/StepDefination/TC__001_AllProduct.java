package StepDefination;

import java.io.IOException;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import payloadProvider.BrandListPayload;
import payloadProvider.ProductPayload;
import services.BrandServices;
import services.ProductServices;
import validation.Assertion;

public class TC__001_AllProduct {
	//---dependancy injected

	private TestContext context;

	public TC__001_AllProduct(TestContext context) {
		this.context=context;

	}


@When("user sends GET request to products endpoint")
public void user_sends_get_request_to_products_endpoint() {
   context.setResponse(
		   ProductServices.getProducts(
				   context.getSpec()));
}

@Then("response should contain product list")
public void response_should_contain_product_list() {
   Assertion.verifyListShouldNotBeEmpty(context.getResponse(), "products");
}
//negative scenario

@When("user sends POST request to products endpoint")
public void user_sends_post_request_to_products_endpoint() throws IOException {

	         String payload=ProductPayload.postProductPayload();
	          context.setResponse(
	        		  ProductServices
	        		  .createProduct(
	        				  context.getSpec(),payload));

}

//get brand request
@Then("response should contain brands list")
public void response_should_contain_brands_list() {
                String responseBody=
              		  context
              		  .getResponse()
              		  .getBody(
              				  ).asString();
                Assertion.containsBody(context.getResponse(), responseBody);

}
@When("user sends PUT request to products endpoint")
public void user_sends_put_request_to_products_endpoint() throws IOException {
   String payload= BrandListPayload.getBrandPayload();
   context.setResponse(
		   BrandServices
		   .PutBrandLists(
				   context.getSpec(),payload));

}



}

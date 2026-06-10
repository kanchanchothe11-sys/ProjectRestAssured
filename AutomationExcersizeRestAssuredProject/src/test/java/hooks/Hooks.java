package hooks;

import java.io.FileNotFoundException;

import baseAPI.BaseTest;
import context.TestContext;
import io.cucumber.java.Before;
import io.restassured.specification.RequestSpecification;

public class Hooks {

	private  TestContext context;
	public Hooks(TestContext context) {
		this.context=context;
	}
	@Before
	public  void setup() throws FileNotFoundException {

	    System.out.println("HOOK EXECUTED");

	    RequestSpecification spec=BaseTest.getRequestSpec();

        context.setSpec(spec);

		  System.out.println("Hooks : Spec URI initialization"+(spec != null));


}
}
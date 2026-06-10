package StepDefination;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import constant.FrameworkConstant;
import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import reader.ExcelReader;
import requestPojo.RunTimeData;
import services.CreateAccountService;
import services.getAccountService;

public class TC_11_VerifiyRegisterORCreateAcc_Functionality {

	TestContext context ;
	Response response;
	public TC_11_VerifiyRegisterORCreateAcc_Functionality(TestContext context) {

		this.context=context;
	}


	@When("user sends  create account request using excel sheet row {int}")
	public void user_sends_create_account_request_using_excel_sheet_row(Integer row) {

   ExcelReader reader=new ExcelReader(FrameworkConstant.Excel_File_Path,"Sheet1");

    Map<String,String> data=reader.getRowData(row);
    // Generate unique email
   String  uniqueEmail = "user" +System.currentTimeMillis() +"@gmail.com";
   // data put into payloa
   data.put("email", uniqueEmail);

   RunTimeData.setEmail(uniqueEmail);
   //--set for future use
    System.out.println(uniqueEmail);

    // --- Call API (service layer)
   response = CreateAccountService.CreateAccount(
            context.getSpec(),
            data
    );

    // ----Store response
    context.setResponse(response);
}

	//------ get user account detaisls

	@When("user send GET request by using email")
	public void user_send_get_request_by_using_email() {
          //--------------get email    from context
		String email=RunTimeData.getEmail();
		System.out.println("---------Stored email---------"+email);

		Map<String,String> queryParam=new HashMap<>();
		queryParam.put("email", email);

		//------------------attch email as uery param
		RequestSpecification spec=context .getSpec().queryParam("email", email);

		// call api
	 response=getAccountService.getAccontDetails(
                               context.getSpec(),
                               queryParam);
	    System.out.println(response.prettyPrint());

		// store response
     context.setResponse(response);

	}

	@Then("user email should match request email")
	public void user_email_should_match_request_email() {

	    String expectedEmail = RunTimeData.getEmail();
       System.out.println("expectedemail"+expectedEmail);

	    String actualEmail =
	            response.jsonPath().getString("user.email");

	    System.out.println("actualemail"+actualEmail);

	    Assert.assertNotNull(response.jsonPath().get("user"),
	            "User object is missing in response");

	    if (actualEmail == null || actualEmail.isEmpty()) {
	        Assert.fail("Email is missing in API response");
	    }

	    Assert.assertEquals(actualEmail, expectedEmail,
	            "Mismatch between created and fetched email");
	}



}

package validation;

import static org.hamcrest.Matchers.containsString;

import java.io.File;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class Assertion {

	public static void containsBody(Response response,String responseBody) {

		response.then().assertThat().body(containsString(responseBody));
	}


	public static void statusCode(Response response,int expectedStatusCode)
	{
		response.then().assertThat().statusCode(Matchers.equalTo(expectedStatusCode));

	}

	public static void statusLine(Response response,String expectedStatusLine) {
		response.then().assertThat().statusLine(Matchers.containsString(expectedStatusLine));


	}

	public static void verifyResponseTimeShouldLessThan(Response response, int time) {
		response.then().assertThat().time(Matchers.lessThan((long) time));
	}

	public static void verifyValueShouldNotBeNull(Response response, String jsonPath) {
		response.then().assertThat().body(jsonPath, Matchers.notNullValue());
	}

	public static void verifyValueShouldBeString(Response response, String jsonPath) {
		response.then().assertThat().body(jsonPath, Matchers.instanceOf(String.class));
	}

	public static void verifyValueShouldBeInteger(Response response, String jsonPath) {
		response.then().assertThat().body(jsonPath, Matchers.instanceOf(Integer.class));
	}

	public static void verifyValueShouldBeFloat(Response response, String jsonPath) {
		response.then().assertThat().body(jsonPath, Matchers.instanceOf(Float.class));
	}

	public static void verifyValueShouldBeExactMatch(Response response, String jsonPath, String expectedValue) {
		response.then().assertThat().body(jsonPath, Matchers.equalTo(expectedValue));
	}

	public static void verifyKeyNameIsExistOrNot(Response response, String parentJsonPath, String expectedKey) {
		response.then().assertThat().body(parentJsonPath, Matchers.hasKey(expectedKey));
	}

	public static void verifyValueIsExistOrNot(Response response, String parentJsonPath, String expectedValue) {
		response.then().assertThat().body(parentJsonPath, Matchers.hasValue(expectedValue));
	}

	public static void verifyExpectedValueInArray(Response response, String jsonPath, List<Object> expectedValue) {
		response.then().assertThat().body(jsonPath, Matchers.hasItems(expectedValue));
	}

	public static void verifyContentTypeJsonHeader(Response response) {
		response.then().assertThat().header("Content-Type", Matchers.containsString("application/json"));
	}

	public static void verifyContentTypeJXmlHeader(Response response) {
		response.then().assertThat().header("Content-Type", Matchers.containsString("application/xml"));
	}

	public static void verifyResponseHeader(Response response, String headerKeyName, String headerValue) {
		response.then().assertThat().header(headerKeyName, Matchers.containsString(headerValue));
	}

	public static void verifyJsonSchema(Response response, String schemaFilePath) {
		response.then().body(JsonSchemaValidator.matchesJsonSchema(new File(schemaFilePath)));
	}


	public static void verifyListShouldNotBeEmpty(Response response,String jsonPath) {

			    response.then().assertThat()
			    .body(jsonPath + ".size()",
			    Matchers.greaterThan(0));
			}

	public static void verifyEquals(Response response,String jsonPath,String expectedValue) {
		  response.then()
          .assertThat()
          .body(jsonPath, Matchers.equalTo(expectedValue));
}

	public static void verifyContains(String actualResponse, String expectedMessage) {

	    Assert.assertTrue(actualResponse.contains(expectedMessage));
	}

	public static void verifyEquals(int actualCode, int expectedCode) {
		Assert.assertEquals( actualCode, expectedCode, "Actual code and expected code are not matching");

	}
public static void verifyEquals(String actualMessage, String expectedMessage) {
	Assert.assertEquals( actualMessage, expectedMessage, "Actual message and expected message are not matching");
	}

}
//public static void verifyContains(Response response,String jsonPath, int expectedmessage) {
//	response.then().assertThat().body( jsonPath,Matchers.contains(expectedmessage));
//}
//}


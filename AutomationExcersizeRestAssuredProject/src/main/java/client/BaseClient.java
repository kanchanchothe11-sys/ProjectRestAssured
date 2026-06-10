package client;

import java.util.Map;

import baseAPI.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClient extends BaseTest {
    String uniqueEmail;
//<------------------------POST Request--------------------------------->
	public static Response post(RequestSpecification requestSpec,String payload,String endpoint) {

		return RestAssured
				.given()
				  .spec(requestSpec)
				  .headers("Content-Type","application/json")
				  .body(payload)

				 .when()
				    .post(endpoint)

				 .then()
				     .extract()
				     .response();
	}
	//<------------------------PUT Request--------------------------------->

	public static Response put(RequestSpecification requestSpec,Map<String,String> pathParam,String payload,String endpoint) {
		return RestAssured
			.given()
				.spec(requestSpec)
				.headers("Content-Type","application/json")
				.body(payload)
			.when()
			   .put(endpoint)
			 .then()
			     .extract()
			     .response();
	}
	//<------------------------get with queryparam Request--------------------------------->

	public static Response get(RequestSpecification requestSpec, Map<String,String> queryParam,String endpoint) {
		return RestAssured
			.given()
				.spec(requestSpec)
				.queryParams(queryParam)
				.log().all()
			.when()
			    .get(endpoint)
			.then()
			    .extract()
			    .response();
	}
	//<------------------------delete Request--------------------------------->

	public static Response delete(RequestSpecification requestSpec,Map<String,String> pathParam,String endpoint) {
		return RestAssured
				.given()
				    .spec(requestSpec)
				    .pathParams(pathParam)
				.when()
				   .delete(endpoint)
				.then()
				   .extract()
				   .response();

	}
	//<------------------------get request  with endpoint Request--------------------------------->

	public static Response get(RequestSpecification requestSpec, String endpoint) {

	    return RestAssured
	            .given()
	                .spec(requestSpec)

	            .when()
	                .get(endpoint)
	    .then()
		   .extract()
		   .response();


	}

	//<------------------------PUT Request--------------------------------->

	public static Response putRequest(RequestSpecification spec, String endpoint, String payload) {

	    return RestAssured
	            .given()
	            .spec(spec)
	            .body(payload)
	            .when()
	            .put(endpoint)
	            .then()
	            .extract()
	            .response();
	}
	//<----------------------Post request with form Parameters  search product--------------->
	public static Response post(RequestSpecification requestSpec,String endpoint,String key,String value) {
		return RestAssured
				.given()
				.spec(requestSpec)
				.header(key, value)
				.when()
				.post(endpoint);

	}

	//<----------------------Post request with form Parameters  search product--------------->
		public static Response post_AccountCreate(RequestSpecification requestSpec,Map<String,String> data,String endpoint) {




			return RestAssured
					.given()
					.spec(requestSpec)
					//.headers("Content-Type",HeaderConstant.XFORM_CONSTANT_TYPE)
					.formParams(data)
					.when()
					.post(endpoint);

		}




	//<-------------------Negative Scenario without form param for search product------------->
	public static Response postWithoutBody(RequestSpecification requestSpec,String endpoint) {



		return RestAssured
				   .given()
				   .spec(requestSpec)
				  // .header("Content-Type","application/x-www-form-urlencoded");
				   .when()
				   .post(endpoint);

	}

//<--------------------------------POST for login username password-------------------------------------------------------------------------------------->
	public static Response  postLogin(RequestSpecification spec,String contentType,String email,String password,String endpoint) {
		return RestAssured
				       .given()
				       .spec(spec)
				       .contentType(contentType)
				       .formParam("email",email)
				       .formParam("password",password)
				       .post(endpoint);


	}

	//<--------------------------------POST for login without email only password-------------------------------------------------------------------------------------->

	public static Response  postLoginWithoutEmail(RequestSpecification spec, String contentType,String password,String endpoint) {
		return RestAssured
				       .given()
				       .spec(spec)
				       .contentType(contentType)
				       .formParam("password",password)
				       .post(endpoint);


	}

	public static Response deleteVerifyLogin(RequestSpecification spec,String endpoint) {

		System.out.println(spec);

		System.out.println(endpoint);
	    return RestAssured
	    		.given()
	    		.spec(spec)
	    		.header("Content-Type", "application/json")
	    		.when()
	            .delete(endpoint)
	            .then()
	            .extract()
	            .response();
	}




}

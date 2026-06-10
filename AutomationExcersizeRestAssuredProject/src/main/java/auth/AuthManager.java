package auth;

import java.io.FileNotFoundException;

import io.restassured.specification.RequestSpecification;
import reader.ConfigReader;

public class AuthManager {
	 public static RequestSpecification AndAuthentication(RequestSpecification requestSpec,AuthType authType) throws FileNotFoundException {

		  requestSpec.auth().basic(ConfigReader.getProperty("BASIC_AUTH_USERNAME"), ConfigReader.getProperty("BASIC_AUTH_PASSWORD"));
		 return requestSpec;
	 }

}

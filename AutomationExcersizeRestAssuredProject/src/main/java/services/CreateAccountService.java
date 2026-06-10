package services;

import java.util.Map;

import client.BaseClient;
import endPoints.CreatAccountRoute;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CreateAccountService {



	public static final Response CreateAccount(RequestSpecification spec,Map<String, String> data) {

		return BaseClient.post_AccountCreate(spec, data,CreatAccountRoute.POST_Account);
	}
}

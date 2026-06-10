package services;

import client.BaseClient;
import endPoints.BrandRoute;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BrandServices {
	public static Response getBrandLists(RequestSpecification requestSpec) {
		return BaseClient.get(requestSpec,BrandRoute.GET_BRANDLISTS);
	}

	public static Response PutBrandLists(RequestSpecification requestSpec,String payload) {
		return BaseClient.putRequest(requestSpec,BrandRoute.UPDATE_BRANDLIST,payload);
	}
}

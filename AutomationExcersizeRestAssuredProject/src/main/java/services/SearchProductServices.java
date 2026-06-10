package services;

import client.BaseClient;
import constant.ApiConstant;
import endPoints.SearchProduct;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SearchProductServices {
	//positive scenario for searchproduct
	public static Response postSearchProduct(RequestSpecification requestSpec,String productName) {
	return BaseClient.post(requestSpec,SearchProduct.SEARCH_PRODUCT,ApiConstant.SEARCH_PRODUCT_KEY,productName);
	}

	public static Response postformSearchproduct(RequestSpecification requestSpec) {
		return BaseClient.postWithoutBody(requestSpec, SearchProduct.SEARCH_PRODUCT);
	}

}

package services;

import java.util.Map;

import client.BaseClient;
import endPoints.ProductsRoute;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ProductServices {



	public static Response createProduct(RequestSpecification requestSpec, String payload) {
		return BaseClient.post(requestSpec, payload,ProductsRoute.CREATE_PRODUCT);
	}

//	public static Response createProduct(RequestSpecification requestSpec,String Payload) {
//		return BaseClient.post(requestSpec,payloadProductsRoute.CREATE_PRODUCT);
//	}

	public static Response getProductAsPerId(RequestSpecification requestSpec, Map<String, String> pathParams) {
		return BaseClient.get(requestSpec, pathParams, ProductsRoute.GET_PRODUCTLISTASPERID);
	}
	public static Response getProducts(RequestSpecification requestSpec) {
		return BaseClient.get(requestSpec,ProductsRoute.GET_PRODUCTLIST);
	}

	public static Response deleteEmployeeAsPerId(RequestSpecification requestSpec, Map<String, String> pathParams) {
		return BaseClient.delete(requestSpec, pathParams, ProductsRoute.DELETE_PRODUCT_AS_PER_ID);
	}



}

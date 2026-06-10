package services;

import java.util.Map;

import client.BaseClient;
import endPoints.GetAccountRoute;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class getAccountService {


public static final Response getAccontDetails(RequestSpecification spec,Map<String,String> queryParam) {

		return BaseClient.get(spec,queryParam,GetAccountRoute.GET_Account_Details_ASPEREmail);
	}


public static Response getAccontDetails1(RequestSpecification spec, Map<String, String> queryParam) {
	// TODO Auto-generated method stub
	return null;
}}

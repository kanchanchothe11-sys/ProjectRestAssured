package services;

import baseAPI.BaseTest;
import client.BaseClient;
import constant.HeaderConstant;
import endPoints.LoginRoute;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginServices extends BaseTest {

	public static Response createLoginWithUnamePass(RequestSpecification requestSpec,String email,String password) {
		return BaseClient.postLogin(requestSpec,HeaderConstant.XFORM_CONSTANT_TYPE,  email,password,LoginRoute.POST_lOGIN);
	}

	public static Response createLoginWithoutEmail(RequestSpecification requestSpec,String password) {
		return BaseClient.postLoginWithoutEmail(requestSpec, HeaderConstant.XFORM_CONSTANT_TYPE, password, LoginRoute.POST_lOGIN);
	}
	public static Response delete(RequestSpecification requestSpec) {
		return BaseClient.deleteVerifyLogin(requestSpec,LoginRoute.DeleteVerify);
	}

}

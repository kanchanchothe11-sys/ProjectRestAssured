package payloadProvider;

import java.io.IOException;

import constant.FrameworkConstant;
import reader.JsonReader;
import requestPojo.RequestProducts;

public class ProductPayload {
	//not sending body in get so empty
	public static String getProductPayload() {

		return "";

}

public static String postProductPayload() throws IOException {

		RequestProducts product=JsonReader.deserialization(FrameworkConstant.POST_PRODUCT_PAYLOAD_PATH ,RequestProducts.class);

		return JsonReader.serialization(product);

	}

}

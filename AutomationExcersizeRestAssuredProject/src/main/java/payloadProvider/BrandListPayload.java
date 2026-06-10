package payloadProvider;

import java.io.IOException;

import constant.FrameworkConstant;
import reader.JsonReader;
import requestPojo.RequestProducts;

public class BrandListPayload {

	public static String getBrandPayload() throws IOException {

        return JsonReader.readFileAsString(FrameworkConstant.BRANDLIST_PAYLOAD_PATH);
    }

public static String postBrandPayload() throws IOException {

		RequestProducts product=JsonReader.deserialization(FrameworkConstant.PUT_BRANDLIST_PAYLOAD_PATH ,RequestProducts.class);

		return JsonReader.serialization(product);

	}
}

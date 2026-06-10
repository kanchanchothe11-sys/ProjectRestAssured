package responsePojo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductsResponse {
    @JsonProperty(value="responseCode")
	private int responseCode;
    @JsonProperty(value="products")
	private List<Product> products;


}

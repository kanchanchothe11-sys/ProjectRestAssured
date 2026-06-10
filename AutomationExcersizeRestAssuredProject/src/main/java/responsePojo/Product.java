package responsePojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Product {

	@JsonProperty(value="id")
	private int id;

	@JsonProperty(value="name")
	private String name;

	@JsonProperty(value="price")
	private String price;

	@JsonProperty(value="brand")
	private String brand;

	@JsonProperty(value="category")
	private Category category;


}

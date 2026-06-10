package reader;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReader {
//	private static final ObjectMapper mapper=new ObjectMapper();
//
//	public static <T> T deserialization(String filePath,Class<T> classz) throws IOException {
//
//
//			try {
//
//		        File file = new File(filePath);
//
//				return mapper.readValue(file, classz);
//
//
//			} catch (StreamReadException e) {
//				 throw new RuntimeException("Failed to read JSON file: " + filePath, e);
//			}
//}
//
//	public static String serialization(Object object) throws JsonProcessingException {
//		return mapper.writeValueAsString(object);
//
//	}
//	}



    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T deserialization(String filePath, Class<T> classz) {

        try (InputStream is = JsonReader.class.getClassLoader().getResourceAsStream(filePath)) {

            if (is == null) {
                throw new RuntimeException("JSON file not found in resources: " + filePath);
            }

            return mapper.readValue(is, classz);

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize JSON: " + filePath, e);
        }
    }

    public static String serialization(Object object) {

        try {
            return mapper.writeValueAsString(object);

        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize object", e);
        }
    }
	//reading dynamic data
    public static String readFileAsString(String filePath) {

        try {
            return new String(
                    Files.readAllBytes(
                            Paths.get("src/test/resources/" + filePath)
                    )
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to read JSON file: " + filePath, e);
        }
    }



}



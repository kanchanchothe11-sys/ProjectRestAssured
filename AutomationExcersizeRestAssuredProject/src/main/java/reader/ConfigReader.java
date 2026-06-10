package reader;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private final static Properties prop=new Properties();

   private static String path=System.getProperty("user.dir")+"/src/test/resources/TestData/QA_config.properties";

	public static String getProperty(String keyName) throws FileNotFoundException {

		FileInputStream fis=new FileInputStream(path);

		try {
			prop.load(fis);

		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop.getProperty(keyName);


	}

}

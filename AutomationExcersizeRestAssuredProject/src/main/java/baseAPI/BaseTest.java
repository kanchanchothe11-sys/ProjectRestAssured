package baseAPI;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import reader.ConfigReader;

public class BaseTest {
    public static RequestSpecification spec;

	public static RequestSpecification getRequestSpec() throws FileNotFoundException {

		RequestLoggingFilter requestLog=new RequestLoggingFilter();
		ResponseLoggingFilter responseLog=new ResponseLoggingFilter();

		//String path=System.getProperty("user.dir") + "/src/main/resources/Logs/log.txt";


	    String dirPath = System.getProperty("user.dir") + "/src/main/resources/Logs";

	    File logDir = new File(dirPath);
	    if (!logDir.exists()) {
	        logDir.mkdirs();
	    }

	    String path = dirPath + "/log.txt";


		FileOutputStream fio=new FileOutputStream(path);

		PrintStream print=new PrintStream(fio);

		RequestLoggingFilter requestFileLog=new RequestLoggingFilter(print);

		ResponseLoggingFilter responseFileLog=new ResponseLoggingFilter(print);

		RequestSpecBuilder builder=new RequestSpecBuilder();
		builder.setBaseUri(ConfigReader.getProperty("BASE_URI"));
		//set SSL certification
		builder.setRelaxedHTTPSValidation();

		builder.addFilter(requestLog);
		builder.addFilter(responseLog);

		builder.addFilter(requestFileLog);
		builder.addFilter(responseFileLog);

	    RequestSpecification	 spec=builder.build();


		return spec;
	}

}

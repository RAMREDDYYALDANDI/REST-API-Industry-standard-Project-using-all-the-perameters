package Resources;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import Base.BaseClass;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

public class Utils extends BaseClass {
	
	public static PrintStream print;
	public RequestSpecification reqspec;
	
	static  {
		try {
			print = new PrintStream(new FileOutputStream("logging.txt"),true);
		}catch(Exception e) {
			throw new RuntimeException("Failed to Initilized !..", e);
		}
	}
	
	public static String getJsonPath(String response,String key)
	{
		JsonPath js = new JsonPath(response);
		return js.getString(key);
		
	}
	
	public RequestSpecification reqSpecification() throws FileNotFoundException
	{
		print =new PrintStream(new FileOutputStream("logging.txt"));
		
		reqspec = new RequestSpecBuilder().setBaseUri(baseUrl)
				.addFilter(RequestLoggingFilter.logRequestTo(print))
				.addFilter(ResponseLoggingFilter.logResponseTo(print))
				.setContentType(ContentType.JSON)
				.build();
		
		return reqspec;
		
	}
	
	public RequestSpecification multipart()
	{
		return new RequestSpecBuilder().setBaseUri(baseUrl)
				.addFilter(RequestLoggingFilter.logRequestTo(print))
				.addFilter(ResponseLoggingFilter.logResponseTo(print))
				.build();
	}

}

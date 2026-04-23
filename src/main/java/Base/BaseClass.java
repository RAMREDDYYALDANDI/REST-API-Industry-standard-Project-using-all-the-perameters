package Base;

import java.io.IOException;
import static io.restassured.RestAssured.*;
import java.util.Properties;

import Context.TestContext;
import POJO.LoginRequest;
import POJO.Loginresponsepayload;
import Resources.APIResources;
import Resources.Utils;
import io.restassured.specification.RequestSpecification;

public class BaseClass {
	
	protected Properties prop;
	public static String baseUrl;
	public static String email;
	public static String password;
	
	
	
	public void loadconfig() throws IOException
	{
		prop = new Properties();
		prop.load(getClass().getClassLoader().getResourceAsStream("Global.properties"));
		baseUrl = prop.getProperty("baseUrl");
		email = prop.getProperty("email");
		password =prop.getProperty("password");
		
	}
	
	public void login() throws IOException
	{
		loadconfig();
		
		LoginRequest login = new LoginRequest();
		login.setUserEmail(email);
		login.setUserPassword(password);
		
		RequestSpecification req = new Utils().reqSpecification();
		
		Loginresponsepayload loginresponse = given().spec(req)
				.body(login)
				.when()
				.post(APIResources.Login.getResource())
				.then().extract().as(Loginresponsepayload.class);
		
		TestContext.setToken(loginresponse.getToken());
		TestContext.setUserId(loginresponse.getUserId());
		TestContext.setMessage(loginresponse.getMessage());
		
		
		System.out.println("Token: " + TestContext.getToken());
		System.out.println("userID: " + TestContext.getUserId());
		System.out.println("Messge: " + TestContext.getMessage());
	}

}

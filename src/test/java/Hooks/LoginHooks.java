package Hooks;

import java.io.IOException;

import Base.BaseClass;
import Context.TestContext;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class LoginHooks {
	
	BaseClass base = new BaseClass();
	
	@Before("@ecommerce")
	public void setup() throws IOException
	{
		
		base.login();
		 System.out.println("Login completed via Hooks");
		
	}
	
	@After("@ecommerce")
	public void teardown()
	{
		TestContext.cleanUp();
		System.out.println("ThreadLocal cleaned after scenario");
	}

}

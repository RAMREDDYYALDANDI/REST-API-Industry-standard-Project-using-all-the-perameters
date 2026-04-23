package StepDefinitions;

import java.io.FileNotFoundException;

import org.testng.Assert;

import TestLogic.TestLogic;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class stepdefinitions {
	
	TestLogic api = new TestLogic();
	
	Response response;


	@Given("user login to the API and generates the token")
	public void user_login_to_the_api_and_generates_the_token() {
		
		// login already handled in hooks/base
        System.out.println("Login handled in BaseClass");
	    
	}
	@When("User calls AddPlaceAPI with POST request")
	public void user_calls_add_place_api_with_post_request() {
		
	    response = api.addproduct();
	}
	@Then("API call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer code) {
		
		Assert.assertEquals(response.getStatusCode(), code.intValue());
	  
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String expected) {
	  String actual = response.jsonPath().getString(key);
	  Assert.assertEquals(actual, expected);
	}
	@Then("User creates order")
	public void user_creates_order() throws FileNotFoundException {
	   response = api.createOrder();
	}
	@Then("User deletes the product")
	public void user_deletes_the_product() throws FileNotFoundException {
	   response = api.deleteOrder();
	}

		



}

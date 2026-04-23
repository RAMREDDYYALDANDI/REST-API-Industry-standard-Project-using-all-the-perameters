package TestLogic;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import Context.TestContext;
import POJO.OrderDetails;
import POJO.Orders;
import Resources.APIResources;
import Resources.Utils;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class TestLogic {
	
	String productId;
	
	public Response addproduct()
	{
		RequestSpecification addproduct = new Utils().multipart().header("authorization",TestContext.getToken()); 
		
		InputStream Image = getClass().getClassLoader().getResourceAsStream("image/2026.jpg");
		
		Response response = given().spec(addproduct)
				.param("productName", "Laptop")
	            .param("productAddedBy", TestContext.getUserId())
	            .param("productCategory", "electronics")
	            .param("productSubCategory", "gadgets")
	            .param("productPrice", "5500000")
	            .param("productDescription", "Apple")
	            .param("productFor", "MEN")
	            .multiPart("productImage","2026.jpg",Image)
	            .when().post(APIResources.ADD_PRODUCT.getResource());
		String res = response.asString();
		
		productId = Utils.getJsonPath(res, "productId");
		TestContext.setProductId(productId);
		
		System.out.println("The ProductId Got Generated : " + TestContext.getProductId());
		
		return response;            
		
	}
	
	public Response createOrder() throws FileNotFoundException
	{
		OrderDetails orderdetail = new OrderDetails();
		orderdetail.setCountry("America");
		orderdetail.setProductOrderedId(productId);
		
		List<OrderDetails> orderList = new ArrayList<OrderDetails>();
		orderList.add(orderdetail);
		
		
		Orders order = new Orders();
		order.setOrders(orderList);
		
		RequestSpecification createorder = new Utils().reqSpecification().header("authorization",TestContext.getToken());
		
		Response response = given().spec(createorder).body(order).when().post(APIResources.CREATE_ORDER.getResource());
		
		String res = response.asString();
		
		System.out.println("The Order Has Created Brother : " + res);
		
		return response;
				
		
	}

	public Response deleteOrder() throws FileNotFoundException
	{
		RequestSpecification deleteSpec = new Utils().reqSpecification().header("authorization",TestContext.getToken());
		
		Response response = given().spec(deleteSpec).pathParam("productId", TestContext.getProductId())
				.when().delete(APIResources.DELETE_PRODUCT.getResource());
		
		String res = response.asString();
		System.out.println("The Product Got Deleted : " + res);
		return response;
		
	}
}

package Resources;

public enum APIResources {
	
	Login("/api/ecom/auth/login"),
	ADD_PRODUCT("/api/ecom/product/add-product"),
	CREATE_ORDER("/api/ecom/order/create-order"),
	DELETE_PRODUCT("/api/ecom/product/delete-product/{productId}");
	
	
	private String resource;
	
	APIResources(String resource)
	{
		this.resource=resource;
	}
	
	public String getResource()
	{
		return resource;
		
	}

}

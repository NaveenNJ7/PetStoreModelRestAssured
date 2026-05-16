package api.endpoints;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.Order;
import io.restassured.response.Response;
public class OrderEndPoints2 {

	
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createOrder(Order payload) {
		
		String post_url = getURL().getString("post_url");
		
		Response response= given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		
		.when()
		.post(post_url);
		
		return response;
	}
	
	public static Response getOrder(int OrderId) {
		
		String get_url = getURL().getString("get_url");
		Response response = given()
		.pathParam("orderid", OrderId)
		
		.when()
		.get(get_url);
		
		return response;
	}
	// for this api there is no update request
/*	public static Response upadateOrder(Order payload, int OrderId) {
		
		 Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.pathParam("orderid", OrderId)
		.body(payload)
		
		.when()
		.put(Routes.update_url);
		
		return response;
	} */
	
	public static Response deleteOrder(int OrderId) {
		
		String delete_url = getURL().getString("delete_url");
		
		Response response = given()
		.pathParam("orderid", OrderId)
		
		.when()
		.delete(delete_url);
		
		return response;
	}
	
	
}

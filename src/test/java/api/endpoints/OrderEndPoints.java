package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.Order;
import io.restassured.response.Response;
public class OrderEndPoints {

	
	public static Response createOrder(Order payload) {
		
		Response response= given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		
		.when()
		.post(Routes.post_url);
		
		return response;
	}
	
	public static Response getOrder(int OrderId) {
		
		Response response = given()
		.pathParam("orderid", OrderId)
		
		.when()
		.get(Routes.get_url);
		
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
		
		Response response = given()
		.pathParam("orderid", OrderId)
		
		.when()
		.delete(Routes.delete_url);
		
		return response;
	}
	
	
}

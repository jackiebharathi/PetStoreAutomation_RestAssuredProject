package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints {


	public static Response createOrder(Store payload) {
		Response res = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
			  .post(Routes.store_order_post_url);
		
		return res;
	}
	
	public static Response getOrderById(int orderId) {
		Response res = given()
				.pathParam("orderId", orderId)
			.when()
			  .get(Routes.store_order_get_url);
		
		return res;
	}
	
	public static Response deleteOrderById(int orderId) {
		Response res = given()
				.pathParam("orderId", orderId)
			.when()
			  .delete(Routes.store_order_delete_url);
		
		return res;
	}
}

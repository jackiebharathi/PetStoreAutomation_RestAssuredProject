package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTest {

	Faker f;
	Store storePayload;
	
	@BeforeClass
	public void setup() {
		f = new Faker();
		storePayload = new Store();

		storePayload.setId(f.number().numberBetween(1, 10));
		storePayload.setPetId(f.number().numberBetween(1, 10));
		storePayload.setQuantity(f.number().numberBetween(1, 10));
		storePayload.setShipDate("2025-08-07T15:05:18.608+0000");
		storePayload.setStatus("placed");
		storePayload.setComplete(true);
	}
	
	@Test(priority = 1)
	public void testPostStore() {
		 Response response = StoreEndPoints.createOrder(storePayload);
		 response.then().log().all();
		 Assert.assertEquals(response.getStatusCode(), 200);
		 
	}
	@Test(priority = 2)
	public void testGetStore() {
		Response response = StoreEndPoints.getOrderById(storePayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority = 3)
	public void testDeleteStore() {
		Response response = StoreEndPoints.deleteOrderById(storePayload.getId());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}

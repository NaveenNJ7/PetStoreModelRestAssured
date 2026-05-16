package api.test;

import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joda.time.Instant;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.OrderEndPoints;
import api.endpoints.OrderEndPoints2;
import api.payload.Order;
import io.restassured.response.Response;

public class OrderTest2 {

	Faker faker;
	Order orderPayload;
	public Logger logger;
	
	@BeforeTest
	public void setUp()
	{
		 faker = new Faker();
		 orderPayload = new Order();
		 
		 Random random = new Random();
		 
		 orderPayload.setId(faker.number().numberBetween(1, 20));
		 orderPayload.setPetId(faker.number().numberBetween(1, 50));
		 orderPayload.setQuantity(faker.number().numberBetween(1, 10));
		 orderPayload.setShipDate(Instant.now().toString());  // doubt y toString()
		 
		 String[] status = {"placed","approved","delivered"};
		 
		 orderPayload.setStatus(status[random.nextInt(status.length)]);
		 orderPayload.setComplete(faker.bool().bool());
		 
		 logger = LogManager.getLogger(this.getClass());
		 
		 /* status.length=3, random.nextInt(3) generates number between  0 or 1 or 2 
		    status[0] or status[1] or status[2]
		    random.nextInt(10) -> gives 0 to 9
		  
		    Instant.now() -> gives date in number or int format so use toString()
		    
		    BooleanService boolservice =faker.bool(); -> return BooleanService  
		    object contains methods related to Boolean generation
		    faker.bool().bool() -> return random boolean value (true or false)
		  */
	}
	
	@Test(priority=1)
	public void createOrder() {
		
		logger.info("-------Creating Order---------");
		
		Response response =OrderEndPoints2.createOrder(orderPayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("---------Order created---------");
	}
	
	@Test(priority=2)
	public void getOrderById() {
		//this.orderPayload or orderPayload both can use
		logger.info("---------getting single order information ----------");
		Response response =OrderEndPoints2.getOrder(orderPayload.getId());
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("---------Displayed single order information ----------");
	}
	
	//@Test(priority=3)
/*	public void updateOrderById() {
		Response response = OrderEndPoints.upadateOrder(orderPayload, this.orderPayload.getid());
		Assert.assertEquals(response.getStatusCode(), 200); 
	} */
	
	@Test(priority=3)
	public void deleteOrderById() {
		logger.info("----------Deleting Order By Id Started-------------");
		Response response =OrderEndPoints2.deleteOrder(orderPayload.getId());
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("----------Order By Id Deleted-------------");
	}
}

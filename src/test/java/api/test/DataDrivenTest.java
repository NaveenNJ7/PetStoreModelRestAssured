package api.test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import api.endpoints.OrderEndPoints;
import api.payload.Order;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest {

	@Test(priority=1, dataProvider="OrderData", dataProviderClass = DataProviders.class)
	public void testPostOrder(int Oid, int Pid, int quant, String dt, String sts, boolean compl )
	{
		Order orderpayload = new Order();
		
		orderpayload.setId(Oid);
		orderpayload.setPetId(Pid);
		orderpayload.setQuantity(quant);
		orderpayload.setShipDate(dt);
		orderpayload.setStatus(sts);
		orderpayload.setComplete(compl);
	    
		Response response = OrderEndPoints.createOrder(orderpayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=2, dataProvider="OrderId", dataProviderClass=DataProviders.class)
	public void testDeleteOrderById(int Oid)
	{
		Response response = OrderEndPoints.deleteOrder(Oid);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}

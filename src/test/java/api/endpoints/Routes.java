package api.endpoints;

public class Routes {

	//https://petstore.swagger.io/v2/store/order
	
	public static String base_url = "https://petstore.swagger.io/v2";
	public static String post_url = base_url+"/store/order";
	public static String get_url = base_url+"/store/order/{orderid}";
	public static String delete_url = base_url+"/store/order/{orderid}";
	
	//for this api there is not put request, so it wont work, will give error
	//	public static String update_url = base_url+"/store/order/{orderid}";
}

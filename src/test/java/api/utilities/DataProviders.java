package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="OrderData")
	public Object[][] getAllData() throws IOException
	{
		String path  = System.getProperty("user.dir")+"//testdata//Orderdata.xlsx";
		ExcelUtility exl = new ExcelUtility(path);
		
		int rows = exl.getRowCount("sheet1");
		int cols = exl.getCellCount("sheet1", 1);
		
		Object[][] apidata = new Object[rows][cols];
		
		for(int r=1; r<=rows; r++)
		{
		
			apidata[r-1][0] = Integer.parseInt(exl.getCellData("sheet1", r, 0));
			apidata[r-1][1] = Integer.parseInt(exl.getCellData("sheet1", r, 1));
			apidata[r-1][2] = Integer.parseInt(exl.getCellData("sheet1", r, 2));
			apidata[r-1][3] = exl.getCellData("sheet1", r, 3);
			apidata[r-1][4] = exl.getCellData("sheet1", r, 4);
			apidata[r-1][5] = Boolean.parseBoolean(exl.getCellData("sheet1", r, 5));
			
		}
		return apidata;
	}
	
	
	@DataProvider(name="OrderId")
	public Object[] getOrderId() throws IOException {
		
		String path = System.getProperty("user.dir")+"//testdata//Orderdata.xlsx";
		ExcelUtility exl = new ExcelUtility(path);
		
		int rows = exl.getRowCount("sheet1");
		Object[] data = new Object[rows];
	
		for(int r=1; r<=rows; r++)
		{
			String id =exl.getCellData("sheet1", r, 0);
			data[r-1] = Integer.parseInt(id);
		}
		return data;
	}
}

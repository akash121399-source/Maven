package utility;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderDemo {
	@DataProvider(name="loginData")
	public Object[][] getLoginData() throws IOException{
		return Excel.getData("C:/Users/Akash/Desktop/testdata.xlsx", "Demo");
	}

}

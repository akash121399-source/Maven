package New;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderParallel {
	public WebDriver driver;
	@DataProvider(name = "loginData",parallel = true)
	public Object[][] data()
	{
		Object[][] data	=
			{
					{"pritam" , "pritam123"},
					{"satya" , "satya123"},
					{"acid" , "acid"}
			};
		return data;
	}
	@Test(dataProvider = "loginData")
	public void login(String username, String password)
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it23/login.do");
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
	}

}

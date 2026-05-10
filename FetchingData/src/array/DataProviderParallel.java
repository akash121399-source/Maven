package array;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderParallel {
	@DataProvider(name = "login", parallel = true)
	public Object[][]data(){
		Object[][]data= {
				{"arpita","arpita123"},
				{"akash","akash123"},
				{"priya","priya123"}
		};
		return data;
	}
	
	public WebDriver driver;
	@Test(dataProvider = "login")
	public void login(String username, String password) {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/qman/login.do");
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.name("pwd")).sendKeys(password);
	}

}

package array;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadData1D {
	@DataProvider(name = "username")
	public Object[]data(){
		Object[]data= {"arpita", "akash","Satya","soma"};
		return data;
	}
	public WebDriver driver;
	@Test(dataProvider = "username")
	public void enterUsername(String username) {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/qman/login.do");
		driver.findElement(By.id(username)).sendKeys(username);
	}

}

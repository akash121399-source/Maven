package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import pages.LogOut;
import pages.Login;

public class BaseTest {
	public WebDriver driver;
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/qman/login.do");
		
		Login login=new Login(driver);
		login.login();
	}
	
	@AfterClass
	public void teardown() {
		LogOut logout =new LogOut(driver);
		logout.logoutPage();
		
		driver.quit();
	}

}

package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {
	 @Test
	    public void testLogin() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://online.actitime.com/qman/login.do");

	        LoginPage lp = new LoginPage(driver);
	        lp.login("satyaprakashpatra91@gmail.com", "Satya123");

	        driver.quit();
	    }

}

package testcase2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import page2.Login;

public class TectCase {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		
		Login login=new Login(driver);
		login.login();
	}

}

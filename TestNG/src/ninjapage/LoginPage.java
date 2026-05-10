package ninjapage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	By username=By.name("username");
	By password=By.name("Password");
	By loginButton=By.xpath("//button[text()='Sign In']");
	
	  public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }
	
	public void login(String user, String pass){
		driver.findElement(username).sendKeys();
		driver.findElement(password).sendKeys();
		driver.findElement(loginButton).click();
		
	}

}

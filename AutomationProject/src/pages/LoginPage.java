package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	 WebDriver driver;

	    public LoginPage(WebDriver driver2) {
	    	this.driver = driver;
			// TODO Auto-generated constructor stub
		}

		// Locators
	    By username = By.id("username");
	    By password = By.name("pwd");
	    By loginBtn = By.id("loginButton");

         // Methods
		public void login(String user, String pass) {
			driver.findElement(username).sendKeys(user);
	        driver.findElement(password).sendKeys(pass);
	        driver.findElement(loginBtn).click();
			// TODO Auto-generated method stub
			
		}

}

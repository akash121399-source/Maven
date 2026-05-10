package page2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {
	public WebDriver driver;
	public WebDriverWait wait;
	By usernameTextbox=By.id("username");
	By passwordTextbox=By.name("pwd");
	By keepmeloggedinCheckbox=By.id("keepLoggedInCheckBox");
	By loginButton=By.id("loginButton");
	
	public Login(WebDriver driver) {
		this.driver=driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	public void login() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(usernameTextbox));
		driver.findElement(usernameTextbox).sendKeys("sahoopratingya@gmail.com");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(passwordTextbox));
		driver.findElement(passwordTextbox).sendKeys("pratingya123");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(keepmeloggedinCheckbox));
		driver.findElement(keepmeloggedinCheckbox).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
		driver.findElement(loginButton).click();
	}

}

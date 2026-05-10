package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it22/login.do");
		
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("sahunitbday@gmail.com");
		
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("abhijit123");
		
		driver.findElement(By.id("loginButton")).click();
		
		driver.quit();
	}

}

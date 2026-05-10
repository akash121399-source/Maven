package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Netflix_SignIn {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		driver.findElement(By.linkText("SignIn")).click();
		driver.findElement(By.name("userLoginld")).sendKeys("9876543210");
		
		driver.quit();
	}

}
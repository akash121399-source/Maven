package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyPast {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.findElement(By.name("email")).sendKeys("Arpita Priyadarshni");
		driver.findElement(By.name("email")).sendKeys(Keys.CONTROL,"a");
		driver.findElement(By.name("email")).sendKeys(Keys.CONTROL,"c");
		driver.findElement(By.name("email")).sendKeys(Keys.CONTROL,"v");
	}

}

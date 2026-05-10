package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q12 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("qspider");
		
		username.sendKeys(Keys.HOME);
		username.sendKeys(Keys.CONTROL);
		username.sendKeys(Keys.ARROW_UP);
		username.sendKeys("pyspider");
	}

}

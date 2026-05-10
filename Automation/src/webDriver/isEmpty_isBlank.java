package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isEmpty_isBlank {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");
	        WebElement username = driver.findElement(By.id("email"));
	        username.sendKeys("AKASH");
	        username.clear();
	        System.out.println(username.getAttribute("value").isEmpty());
	        System.out.println(username.getAttribute("value").isBlank());
	}

}

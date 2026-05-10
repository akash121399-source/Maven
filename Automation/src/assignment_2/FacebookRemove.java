package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookRemove {
	public static void main(String[] args) {
	     ChromeDriver driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");

	        WebElement username = driver.findElement(By.id("email"));
	        username.sendKeys("qspiders");

	        // Keyboard logic
	        username.sendKeys(Keys.CONTROL + "a");
	        username.sendKeys(Keys.BACK_SPACE);

	        // Java logic
	        String s = "qspiders";
	        s = s.replace("e", "").replace("p", "");
	        username.sendKeys(s);

	        driver.quit();
	}

}

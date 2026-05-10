package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValue {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		System.out.println(username.getCssValue("font-size"));
		System.out.println(username.getCssValue("height"));
		System.out.println(username.getCssValue("color"));
		System.out.println(username.getCssValue("border-radius"));
	}

}

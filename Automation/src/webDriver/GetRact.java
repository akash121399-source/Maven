package webDriver;

import java.awt.Rectangle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRact {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	WebElement username = driver.findElement(By.id("email"));
	
	org.openqa.selenium.Rectangle rect = username.getRect();
	System.out.println(rect.getDimension());
	System.out.println(rect.getPoint());
	
	
	System.out.println(rect.getWidth());
	System.out.println(rect.getHeight());
	System.out.println(rect.getX());
	System.out.println(rect.getY());
	
}
}

package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Click_Submit1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.name("email")).sendKeys("arpita");
		driver.findElement(By.name("pass")).sendKeys("12345");
		
		// by using click() ------- click on login button
		//driver.findElement(By.xpath("//div[@aria-label='Log in']")).click();
		
		
		// by using submit() ------- click on login button
		//driver.findElement(By.name("pass")).submit();
	}

}

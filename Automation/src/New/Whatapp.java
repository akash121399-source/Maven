package New;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Whatapp {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/Whatapp.html");
	        
	        // Enter phone number
	        driver.findElement(By.id("phone")).sendKeys("9876543210");

	        // Click login button
	        driver.findElement(By.xpath("//button[text()='Login']")).click();


	        // Click on Chats tab
	        driver.findElement(By.xpath("//div[text()='Chats']")).click();

	        // Click on Status tab
	        driver.findElement(By.xpath("//div[text()='Status']")).click();

	        // Click on Calls tab
	        driver.findElement(By.xpath("//div[text()='Calls']")).click();

	        // Close browser
	        driver.quit();
	        
	}

}

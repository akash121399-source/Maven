package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrame {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/Frames.html");
		driver.findElement(By.id("mobile_number")).sendKeys("9887666550");
		
	//	driver.switchTo().frame("frame_one"); // Frame ID
		driver.switchTo().frame("frame_one");  // Frame Name
	//	driver.switchTo().frame(driver.findElement(By.xpath("]")));
	//	driver.switchTo().frame(0); // Frame Index
		
		driver.findElement(By.id("first_name")).sendKeys("Akash");
		
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame_two"); 
		driver.findElement(By.id("last_name")).sendKeys("Sabar");
		
		driver.switchTo().frame("nested_email_frame"); 
		driver.findElement(By.id("email")).sendKeys("Sabar@gmail.com");
	}

}

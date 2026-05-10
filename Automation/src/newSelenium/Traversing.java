package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Traversing {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/qs.html");
		//driver.findElement(By.xpath("/html//div[4]/a")).click();
		
		
		//fordward traversing---------->body to bhubanswer
		driver.findElement(By.xpath("//body//div[3]/input[2]")).click();
		
		//forward traversing--------->html to username
		driver.findElement(By.xpath("/html//div[1]/input")).sendKeys("AKASH");
		
		//fordward traversing--------->html to password
		driver.findElement(By.xpath("/html//div[2]/input")).sendKeys("123");
	}

}

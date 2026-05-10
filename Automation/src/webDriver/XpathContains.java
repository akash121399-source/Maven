package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		//dynamic attribute Value
		driver.findElement(By.xpath("//input[contains(@placeholder.'phone number']")).sendKeys("akash");
		
		//dynamic text value
		driver.findElement(By.xpath("//a[contains(text().'Forgotten')]")).click();
	}

}

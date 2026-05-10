package New_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Q45_FlipkartSlider {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(@class,'b3wTlE')]")).click();
		//driver.findElement(By.xpath("//span[@role='button']")).click();
		//driver.findElement(By.xpath("//button[text()='✕']")).click();
		driver.findElement(By.name("q")).sendKeys("mobiles");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//div[contains(text(),'5G')]")).click();
		
	   WebElement minSlider = driver.findElement(By.xpath("//div[@aria-label='Minimum Price']"));
	   WebElement maxSlider = driver.findElement(By.xpath("//div[@aria-label='Maximum Price']"));
	 
		 Actions actions = new Actions(driver);
		 actions.dragAndDropBy(minSlider, 50, 0).perform(); // Min (10000)
		 
		 actions.dragAndDropBy(maxSlider, -50, 0).perform(); // Max (20000)
	 

	}

}

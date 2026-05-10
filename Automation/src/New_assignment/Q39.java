package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q39 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yahoo.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("ybar-sbq")).sendKeys("selenium");
		List<WebElement>suggestion = driver.findElements(By.xpath("//li//span"));
		
		 for (WebElement sug : suggestion) {
	            String text = sug.getText();

	            if (text.equalsIgnoreCase("selenium webdriver")) {
	                sug.click();
	                break;
	            }
	        }
	}

}

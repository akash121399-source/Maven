package assignment_5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q42 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yahoo.com/");
		Thread.sleep(5000);
		driver.findElement(By.id("ybar-sbq")).sendKeys("selenium");
		List<WebElement>suggestion = driver.findElements(By.xpath("//b[text()='selenium']"));
		
		for(WebElement sug : suggestion) {
			if(sug.getText().equals("selenium webdriver")) {
				sug.click();
				break;
			}
			else {
				System.out.println("ELEMENT NOT FOUND");
			}
		}
	}

}

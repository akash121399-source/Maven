package webDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildBrowser_ForEach {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it23/login.do");
		driver.findElement(By.xpath("//a[text()='actiTIME inc.']")).click();
		
		String parentWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
		
		for(String str : allWindows) {
			driver.switchTo().window(str);
			if(driver.getTitle().contains("Time Tracking")) {
				driver.findElement(By.id("")).sendKeys("");
				driver.findElement(By.id("")).sendKeys("");
				driver.findElement(By.id("")).sendKeys("");
				driver.findElement(By.id("")).sendKeys("");
				driver.close();
			}
		}
		driver.switchTo().window(parentWindow);
		driver.findElement(By.id("")).sendKeys("");
	}

}

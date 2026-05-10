package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChatbot {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://irctc.com/index-english.php");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", driver.findElement(By.id("chat-circle")));
		Thread.sleep(3000);
		driver.findElement(By.id("chat-input")).sendKeys("Tatkal");
		driver.findElement(By.id("chat-submit")).click();
	}

}

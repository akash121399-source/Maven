package assignment_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q37Actitime {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it/login.do");
		Thread.sleep(1000);
		driver.findElement(By.id("username")).sendKeys("aryadutta306@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("arya123");
		driver.findElement(By.id("loginButton")).click();
		driver.findElement(By.id("//span[text()='List Management']")).click();
		driver.findElement(By.xpath("//span[text()='Types of Work']")).click();
		driver.findElement(By.xpath("//div[text()='New Type']")).click();
		driver.findElement(By.id("title")).sendKeys("pritam");
		javascriptExecutor js=(javascriptExecutor)driver;
//		js.executeScript("arguments[0].click()"driver.findElement(By.xpath("//span[text()='Save']")));
//		driver.findElement(By.xpath("//span[text()='pritam']/)
		
	}

}

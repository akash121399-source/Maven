package assignment_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q33Actitime {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		driver.findElement(By.id("username")).sendKeys("sahoopratingya@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("pratingya123");
		driver.findElement(By.id("loginButton")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[ext()='List Management']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Types of Work']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='New Type']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("title")).sendKeys("qspiders");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Save']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(span[text()='qspider']/../../../../..//*[@xmlns='http://www.w3.org/2000/svg'])[1]")).click();
	}

}

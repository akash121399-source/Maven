package newSelenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertConfirmation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		driver.findElement(By.id("username")).sendKeys("sahoopratingya@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("pratingya123");
		Thread.sleep(6000);
		driver.findElement(By.id("loginButton")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()=Tasks']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='New Customer']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Enter Customer Name'])[2]")).sendKeys("javaSelenium");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='greyButton cancelßtn']")).click();
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
        alert.accept();
		//alert.dismiss():
	}

}

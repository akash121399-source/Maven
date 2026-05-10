package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertConfirmation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it23/login.do");
		Actions actions = new Actions(driver);
		actions.sendKeys("aryadutta306@gmail.com").sendKeys(Keys.TAB).sendKeys("arya123").sendKeys(Keys.ENTER).perform();
		Thread.sleep(6000);
		driver.findElement(By.xpath("//span[text()='Tasks']")).click();
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		driver.findElement(By.xpath("//(input[@placeholder='Enter Customer Name'])[2]")).sendKeys("satya");
		driver.findElement(By.xpath("//div[@class='greyButton cancelBtn']")).click();
		
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();
	}

}

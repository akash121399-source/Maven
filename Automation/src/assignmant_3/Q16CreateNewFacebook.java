package assignmant_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q16CreateNewFacebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector("a[data-testid='open-registration-form-button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name='firstname']")).sendKeys("Akash");
		driver.findElement(By.cssSelector("input[name='lastname']")).sendKeys("Sabar");
		driver.findElement(By.cssSelector("input[name='reg_email__']")).sendKeys("1234567890");
		driver.findElement(By.cssSelector("input[name='reg_passwd__']")).sendKeys("AKASH");
		
		driver.quit();
	}

}

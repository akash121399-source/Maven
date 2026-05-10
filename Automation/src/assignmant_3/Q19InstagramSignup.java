package assignmant_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q19InstagramSignup {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		driver.findElement(By.cssSelector("a[href*='signup']")).click();
		driver.findElement(By.cssSelector("input[name='emailOrPhone']")).sendKeys("9876543210");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("aka123");
		driver.findElement(By.cssSelector("input[name='fullName']")).sendKeys("Akash Sabar");
		driver.findElement(By.cssSelector("input[name='username']")).sendKeys("akash");
		
	}

}

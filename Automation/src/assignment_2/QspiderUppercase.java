package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspiderUppercase {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement we=driver.findElement(By.name("email"));
		String usernameValue="qspider";
		we.sendKeys(usernameValue.toUpperCase());
		driver.findElement(By.name("pass")).sendKeys("");
		driver.findElement(By.name("email")).sendKeys(Keys.ENTER);
	}

}

package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Forgotten {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it22/login.do");
		driver.findElement(By.linkText("Forgot your password?")).click();
//		System.out.println(forgotpassword.getText());
//		
//		forgotpassword.click();
//		System.out.println(driver.getTitle());
		
		driver.quit();
		
	}
	

}

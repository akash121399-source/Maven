package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q11 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("qspider");
		String usernameValue=username.getAttribute("value");
		
		for(int i=usernameValue.length()-1;i>=0;i--)
		{
			if(usernameValue.charAt(i)=='e' || usernameValue.charAt(i)=='p')
				username.sendKeys(Keys.BACK_SPACE);
			else
				username.sendKeys(Keys.ARROW_LEFT);
				
		}
	}

}

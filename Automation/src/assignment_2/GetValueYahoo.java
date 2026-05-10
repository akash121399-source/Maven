package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetValueYahoo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/account/create");
		WebElement username = driver.findElement(By.id("reg-firstName"));
		username.sendKeys("Sandeep");
		System.out.println(username.getAttribute("value"));
		
		if(username.getAttribute("value").equals("Sandeep"))
			System.out.println("Validated");
	}

}

package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplay_isEnable_isSelected {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it22/login.do");
		
		WebElement username = driver.findElement(By.id("username"));
		if(username.isDisplayed() && username.isEnabled())
			username.sendKeys("pritam");
		else
			System.out.println("username is not display or enabled");
		
		WebElement keepmeloggedinCheckbox = driver.findElement(By.id("keepLoggedlnCheckBox"));
		System.out.println(keepmeloggedinCheckbox.isDisplayed());
		System.out.println(keepmeloggedinCheckbox.isEnabled());
		System.out.println(keepmeloggedinCheckbox.isSelected());
		keepmeloggedinCheckbox.click();
		System.out.println(keepmeloggedinCheckbox.isSelected());
		

	}

}

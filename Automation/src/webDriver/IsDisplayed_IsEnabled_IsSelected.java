package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed_IsEnabled_IsSelected {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/nothing/login.do");
		WebElement checkbox=driver.findElement(By.id("keepLoggedInCheckBox"));
		System.out.println(checkbox.isDisplayed());
		System.out.println(checkbox.isEnabled());
		checkbox.click();
		System.out.println(checkbox.isSelected());
	}

}

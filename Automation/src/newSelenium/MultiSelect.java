package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/Dropdown.html");
		 WebElement dropdown = driver.findElement(By.xpath("//select[@name='students']"));
				
		Select select=new Select(dropdown);
		select.selectByVisibleText("Pratingya");
		select.selectByVisibleText("Satya");
		select.selectByVisibleText("Soumya");
		
		
		select.deselectAll();
		select.deselectByVisibleText("Pratingya");
		select.deSelectByContainsVisibleText("Sou");
		select.deselectByValue("SP");
		select.selectByIndex(2);
	}

}

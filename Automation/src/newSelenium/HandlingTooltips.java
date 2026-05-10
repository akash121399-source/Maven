package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTooltips {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/tooltips.html");
		
		WebElement tooltips = driver.findElement(By.id("tooltipElement"));
		if(tooltips.getAttribute("title").equals("This is a tooltip message for Selenium testing"))
			System.out.println("Tooltips Text Validated");
	}

}

package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickHoldAndRelease {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/DragDrop.html");
		
		WebElement source = driver.findElement(By.id("country_india"));
		WebElement target = driver.findElement(By.id("capital_newdelhi"));
		
		Actions actions = new Actions(driver);
		actions.clickAndHold(source).release(target).perform();
		actions.moveToElement(source).clickAndHold().moveToElement(target).release().perform();
	}

}

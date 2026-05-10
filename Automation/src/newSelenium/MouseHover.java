package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		
		Actions actions = new Actions(driver);
		try {
			actions.moveToElement(men).perform();
		}
		catch(Exception e) {
			men=driver.findElement(By.xpath("//a[@data-group='men']"));
			actions.moveToElement(men).perform();
			actions.moveToElement(driver.findElement(By.xpath("//a[text()='Sweatshirts']"))).perform();
		}
	}

}

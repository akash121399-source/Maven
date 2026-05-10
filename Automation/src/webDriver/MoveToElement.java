package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		WebElement beautyLink = driver.findElement(By.xpath("//a[@data.group='beauty']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(beautyLink).perform();
		actions.click(driver.findElement(By.xpath("//a[text()='Eyeshadow']"))).perform();
	}

}

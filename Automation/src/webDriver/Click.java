package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement forgotpasswordLink = driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
		Actions actions = new Actions(driver);
		actions.click(forgotpasswordLink).perform();
		actions.moveToElement(forgotpasswordLink).click().perform();
	}

}

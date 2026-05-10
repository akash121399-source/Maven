package webDriver;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EnterData {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it23/login.do");
		Actions actions = new Actions(driver);
		actions.sendKeys("aryadutta306@gmail.com").sendKeys(Keys.TAB).sendKeys("arya123").sendKeys(Keys.ENTER).perform();
	}

}

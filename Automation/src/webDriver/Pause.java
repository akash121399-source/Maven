package webDriver;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Pause {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it23/login.do");
		Actions actions = new Actions(driver);
		actions.sendKeys("aryadutta306@gmail.com").pause(Duration.ofSeconds(2))
		.sendKeys(Keys.TAB).pause(2000).sendKeys("arya123").sendKeys(Keys.ENTER).perform();
	}

}

package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterData2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		//String argument
		username.sendKeys("Arpita");
		//StringBuffer argument
		StringBuffer buffer = new StringBuffer("Priyadarshni");
		username.sendKeys(buffer);
		//StringBuilder argument
		StringBuilder builder = new StringBuilder("_Tester");
		username.sendKeys(builder);
		// code optimization
		driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("_Automation");
	}

}

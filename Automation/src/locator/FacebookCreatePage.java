package locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookCreatePage {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		
		WebElement createPageLink = driver.findElement(By.linkText("Create a Page"));
		String linkText = CreatePageLink.linkText();
		System.out.println("Link Text is:" + linkText);
		
		createPageLink.click();
		
		if(linkText.equals("Create a Page")) {
			System.out.println("Valid Page");
		}else {
			System.out.println("Not a Valid Page");
		}
		driver.quit();
	}

}

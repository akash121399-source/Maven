package locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreatePageLink {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement createPageLink=wait.until(ExpectedConditions.elementToBeClickable(By.id("//a[contains(text(),'Create a Page')]")));
		
		String linkText = createPageLink.getText();
		System.out.println("Link Text is:" + linkText());
		createPageLink.click();
		
		if(linkText.equals("Create a Page")) {
			System.out.println("Text Valid Page");
		}else {
			System.out.println("Text Not Valid page");
		}
	}

	static String linkText() {
		// TODO Auto-generated method stub
		return null;
	}

}

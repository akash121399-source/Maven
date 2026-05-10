package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollElement {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		WebElement cancellation = driver.findElement(By.xpath("//a[text()='Cancellation']"));
		
		Actions actions=new Actions(driver);
		
		try {
			actions.scrollToElement(cancellation).perform();
		}
		catch(Exception e) {
			cancellation = driver.findElement(By.xpath("//a[text()='Cancellation']"));
			actions.scrollToElement(cancellation).perform();
		}
	}

}

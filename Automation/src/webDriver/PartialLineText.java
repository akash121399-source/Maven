package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLineText {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		//driver.findElement(By.partialLinkText("Forgotten")).click();
		WebElement forgotPassword = driver.findElement(By.partialLinkText("Forgotten"));
		System.out.println("element located by partialLinkText locator");
	}

}

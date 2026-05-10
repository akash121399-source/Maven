package newSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronisationMethod {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Facebook"));
		wait.until(ExpectedConditions.titleContains("Face"));
		wait.until(ExpectedConditions.urlToBe("https://www.facebook.com/"));
		wait.until(ExpectedConditions.urlToBe(""));
		wait.until(ExpectedConditions.urlMatches(""));
		wait.until(ExpectedConditions.urlMatches("https://www.facebook.com/"));
		wait.until(ExpectedConditions.urlContains("facebook"));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
		wait.until(ExpectedConditions.alertIsPresent());
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("")));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("")));
		wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(""), 10));
		wait.until(ExpectedConditions.numberOfElementsToBeLessThan(By.xpath(""), 10));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(""), 10));
		wait.until(ExpectedConditions.titleIs(""));
		wait.until(ExpectedConditions.titleIs(""));
		}

}

package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDouble?sublist=2");
		WebElement yesButton = driver.findElement(By.id("btn_a"));
		Actions actions = new Actions(driver);
		actions.doubleClick(yesButton).perform();
		actions.moveToElement(yesButton).doubleClick().perform();
		if(driver.findElement(By.xpath("//span[contains(text().'You selected')]")).getText().equals("You selected\"Yes\""))
		System.out.println("validated");
	}

}

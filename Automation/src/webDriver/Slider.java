package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/p/page3.html");
		WebElement minSlider = driver.findElement(By.xpath("//a[@aria-labelledby='price-min-label']"));
		Actions actions = new Actions(driver);
		String stringValue = minSlider.getAttribute("title");
		int intValue = Integer.parseInt(stringValue);
		while(intValue<400) {
			actions.pause(1000).dragAndDropBy(minSlider, 10, 0).perform();
			minSlider = driver.findElement(By.xpath("//a[@aria-labelledby='price-min-label']"));
			stringValue = minSlider.getAttribute("title");
			intValue = Integer.parseInt(stringValue);
		}
	}

}

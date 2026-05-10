package newSelenium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/p/page3.html");
		
		WebElement minSlider = driver.findElement(By.xpath("//a[@aria-labelledby='price-min-label']"));
		WebElement maxSlider = driver.findElement(By.xpath("//a[@aria-labelledby='price-max-label']"));
		
		@Nullable
		String stringminvalue = minSlider.getAttribute("aria-valuenow");
		int intminvalue = Integer.parseInt(stringminvalue);
		
		while(intminvalue < 300) {
			Actions actions=new Actions(driver);
			actions.dragAndDropBy(minSlider, 10, 0).perform();
			minSlider = driver.findElement(By.xpath("//a[@aria-labelledby='price-min-label']"));
			stringminvalue = minSlider.getAttribute("aria-valuenow");
			intminvalue = Integer.parseInt(stringminvalue);
		}
	}

}

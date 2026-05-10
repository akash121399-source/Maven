package newSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownWithAutosuggestion {
	public static void main(String[] args){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/DropDownWithAutosuggestion.html");
		// From City
		driver.findElement(By.id("from_input")).sendKeys("Mumbai");
		
		List<WebElement> fromList = driver.findElements(By.xpath("//ul[@id='fromCityList']//li"));
		for (WebElement city : fromList) {
			if (city.getText().equalsIgnoreCase("Mumbai (BOM)")) {
				city.click();
				break;
			}
		}
		// To City
		driver.findElement(By.id("to_input")).sendKeys("Kolkata");

		List<WebElement> toList = driver.findElements(By.xpath("//ul[@id='toCityList']//li"));
		for (WebElement city : toList) {
			if (city.getText().equalsIgnoreCase("Kolkata (CCU)")) {
				city.click();
				break;
			}
		}
		// Departure Date
		driver.findElement(By.id("depart_day")).sendKeys("10");
		driver.findElement(By.id("depart_month")).sendKeys("April");
		driver.findElement(By.id("depart_year")).sendKeys("2026");
		// Return Date
		driver.findElement(By.id("return_day")).sendKeys("12");
		driver.findElement(By.id("return_month")).sendKeys("May");
		driver.findElement(By.id("return_year")).sendKeys("2026");
		// Passengers
		driver.findElement(By.id("adults_select")).sendKeys("4");
		driver.findElement(By.id("children_select")).sendKeys("4");
		
		driver.findElement(By.id("search_btn")).click();
		
		String title = driver.getTitle();
		String url = driver.getCurrentUrl();

		if (title.contains("Flights") || url.contains("search")) {
			System.out.println("Validate");
		} else {
			System.out.println("Not Validate");
		}
	}

}

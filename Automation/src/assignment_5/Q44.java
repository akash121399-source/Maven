package assignment_5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q44 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.className("desktop-searchBar")).sendKeys("tommy Hilfiger wallets");
		
		List<WebElement> allSuggestions = driver.findElements(By.xpath("//li[@class='desktop-suggestion']"));
		
		for(WebElement as :allSuggestions ) {
			if(as.getText().toLowerCase().contains("tommy Hilfiger wallets")) {
				as.click();
				break;
		
			}
				
		}
		if(driver.getCurrentUrl().toLowerCase().contains("tommy-hilfiger")) {
			System.out.println("Myntra Test Passed");
		}else {
			System.out.println("Myntra Test Failed");
		}
		driver.quit();
	}

}

package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q41 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.className("desktop-searchBar")).sendKeys("tommy");
		Thread.sleep(3000);
		List<WebElement> allSuggestions = driver.findElements(By.xpath("//li[contains(@class='desktop-suggestion')]"));
		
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

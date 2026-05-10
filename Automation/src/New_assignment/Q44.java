package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q44 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.americanairlines.in/intl/in/index.jsp?locale=en_IN");
	    driver.findElement(By.id("reservationFlightSearchForm.originAirport")).sendKeys("San Diego");
		
		List<WebElement> fromList = driver.findElements(By.xpath("//ul[contains(@class,'ui-autocomplete')]//li"));
		for (WebElement city : fromList) {
			if (city.getText().equalsIgnoreCase("San Diego (SAN)")) {
				city.click();
				break;
			}
		}
	}

}

package webDriver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_30Days {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/CalenderEnter.html");
		
		LocalDate futureDate = LocalDate.now().plusDays(30);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String dateToSelect = futureDate.format(formatter);
		driver.findElement(By.id("dateinput")).sendKeys(dateToSelect);
	}

}

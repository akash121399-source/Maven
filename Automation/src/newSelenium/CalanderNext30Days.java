package newSelenium;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalanderNext30Days {
	public static void main(String[] args) {
		 LocalDate futureDate = LocalDate.now().plusDays(30);
		 LocalDate.now().plusMonths(3);
		 LocalDate.now().plusWeeks(6);
		 LocalDate.now().plusYears(3);
		 
		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		 String formattedDate = futureDate.format(formatter);
		 System.out.println(formattedDate);
		 
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("file:///C:/Users/Akash/Downloads/CalenderEnter%20(1).html");
		 driver.findElement(By.id("dateInput")).sendKeys(formattedDate);
	}

}

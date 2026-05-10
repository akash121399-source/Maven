package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/DualCalendar.html");
		WebElement monthyear = driver.findElement(By.xpath("(//div[@class='month-title'])[2]"));
		String month = monthyear.getText().split(" ")[0];
		String year = monthyear.getText().split(" ")[1];
		while(!(month.equals("November") && year.equals("2026"))) {
			Thread.sleep(1000);
			driver.findElement(By.id("next")).click();
			monthyear= driver.findElement(By.xpath("(//div[@class='month-title'])[2]"));
			month = monthyear.getText().split(" ")[0];
			year = monthyear.getText().split(" ")[1];
		}
		//driver.findElement(By.xpath("//div[text()='November 2026']/..//td[text()='20']")).click();
		//driver.findElement(By.xpath("//div[@class='month-title' and contains(text(),'November 2026')]/following::table[1]//td[text()='20']")).click();
	   driver.findElement(By.id("selected-date"));
	   }
	
}


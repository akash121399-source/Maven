package webDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/CalenderEnter.html");
		Thread.sleep(1000);
		WebElement monthyear = driver.findElement(By.xpath("(//div[@class=title])[2]"));
		
		String month = monthyear.getText().split("")[0];
		String year = monthyear.getText().split("")[1];
		
		while(!(month.equals("December")&& year.equals("2026")));
		{
			driver.findElement(By.xpath("//span[@onclick=changeMonth(1)']")).click();
			monthyear=driver.findElement(By.xpath("(//div[@class='title'])[2]"));
			month = monthyear.getText().split("")[0];
			year = monthyear.getText().split("")[1];
		}
		driver.findElement(By.xpath("(//div[@class='title'])[2]/..//td[text()='17")).click();
		}

}

package assignment_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q39WorldBank {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://data.worldbank.org/indicator/SP.POP.TOTL");
		
		driver.findElement(By.xpath("//a[text()='India']")).click();
		
		String value = driver.findElement(By.xpath("//div[contains(@class,'indicator-value')]")).getText();
		System.out.println("Economy Value of India :" + value);
		
	}

}

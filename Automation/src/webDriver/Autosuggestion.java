package webDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		driver.findElement(By.name("q")).sendKeys("selenium");
		Thread.sleep(2000);
		List<WebElement>allSuggestions = (List<WebElement>) driver.findElement(By.xpath("//span[text()='selenium']"));
		System.out.println(allSuggestions.size());
		for(WebElement ele:allSuggestions)
		{
			if(ele.getText().equals("selenium interview questions"))
			{
				ele.click();
				break;
			}
		}
	}

}

package newSelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAutosuggestion {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("APjFqb")).sendKeys("selenium");
		Thread.sleep(3000);
		List<WebElement> allSuggestion = driver.findElements(By.xpath("//span[text()='selenium']"));
		System.out.println(allSuggestion.size());
		
		for(int i=0;i<allSuggestion.size();i++) {
			if(allSuggestion.get(i).getText().equals("selenium rich foods")) {
				allSuggestion.get(i).click();
				break;
			}
		}
	}

}

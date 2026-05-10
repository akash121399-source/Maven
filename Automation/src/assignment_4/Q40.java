package assignment_4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q40 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com");
		Thread.sleep(2000);
		List<WebElement> allHyperlink = driver.findElements(By.xpath("//a"));
		System.out.println(allHyperlink.size());
		System.out.println("******");
		
		for(int i=0; i<allHyperlink.size(); i++) {
			System.out.println(allHyperlink.get(i).getText());
			System.out.println(allHyperlink.get(i).getAttribute("href"));
			System.out.println(allHyperlink.get(i).getDomAttribute("href"));
			System.out.println("*****");
			
			driver.quit();
		}
	}

}

package assignment_4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q41 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
//		WebElement men = driver.findElement(By.linkText("Men"));
//		System.out.println(men.getText());
//		WebElement women = driver.findElement(By.linkText("Women"));
//		System.out.println(women.getText());
//		WebElement kid = driver.findElement(By.linkText("Kids"));
//		System.out.println(kid.getText());
		List<WebElement> links = driver.findElements(By.xpath("//a[@data-group]"));
		
		for(WebElement link : links) {
			System.out.println(link.getText());
			System.out.println(link.getAttribute("href"));
			System.out.println("*******");
		}
	}

}

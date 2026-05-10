package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q37 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
List<WebElement> links = driver.findElements(By.xpath("//a[@data-group]"));
		
		for(WebElement link : links) {
			System.out.println(link.getText());
			System.out.println(link.getAttribute("href"));
			
			if (link.equals("Men") || link.equals("Women") || link.equals("Kids") ||
	                link.equals("Home & Living") || link.equals("Beauty") ||
	                link.equals("Genz") || link.equals("Studio")) {
	                
	                System.out.println(link);
			}
		}
	}

}

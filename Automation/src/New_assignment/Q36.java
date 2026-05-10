package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q36 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElements(By.tagName("a"));
		List<WebElement>allHyperlinks = driver.findElements(By.xpath("//a"));
		System.out.println(allHyperlinks.size());
		//get the text and url of all the hyperlinks
		for(WebElement ele : allHyperlinks) {
			System.out.println(ele.getText());
			System.out.println(ele.getAttribute("href"));
		}
	}

}

package New_assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q38 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		List<WebElement> allHyperlinks = driver.findElements(By.xpath("//a[@data-group]"));
		System.out.println(allHyperlinks.size());
		
		for(int i=0;i<allHyperlinks.size();i++) {
			WebElement ele=allHyperlinks.get(i);
			try {
				System.out.println(ele.getText());
				System.out.println(ele.getAttribute("href"));
				ele.click();
				driver.navigate();
			}
			catch(Exception e) {
				allHyperlinks = driver.findElements(By.xpath("//a[@data-group]"));
				 ele=allHyperlinks.get(i);
				 System.out.println(ele.getText());
					System.out.println(ele.getAttribute("href"));
					ele.click();
					driver.navigate().back();
			}
		}
	}

}

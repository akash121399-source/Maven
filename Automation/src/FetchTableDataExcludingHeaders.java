import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTableDataExcludingHeaders {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		List<WebElement> allData = driver.findElements(By.xpath("//table[@id='table1']//td"));
		System.out.println("data count :"+allData.size());
		
		for(WebElement ele : allData) {
			System.out.println(ele.getText());
		}
			
	}

}

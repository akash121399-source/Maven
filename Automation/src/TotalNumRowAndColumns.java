import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalNumRowAndColumns {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		List<WebElement> TotalNoRowAndColumns = driver.findElements(By.xpath("//table[@id='table1']//tr"));		
		for(WebElement ele : TotalNoRowAndColumns) {
			System.out.println(ele.getText());
		}
	}

}

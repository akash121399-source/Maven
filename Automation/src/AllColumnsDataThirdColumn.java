import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllColumnsDataThirdColumn {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		List<WebElement> AllColumnsDataThirdRow = driver.findElements(By.xpath("//table[@id='table1']//tbody/tr/td[3]"));		
		for(WebElement ele : AllColumnsDataThirdRow) {
			System.out.println(ele.getText());
		}
	}

}

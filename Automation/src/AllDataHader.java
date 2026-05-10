import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllDataHader {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		List<WebElement> allHeaders = driver.findElements(By.xpath("//table[@id='table1']//th"));
		List<WebElement> allData = driver.findElements(By.xpath("//table[@id='table1']//td"));
		
		ArrayList<String> data = new ArrayList<String>();
		for(WebElement ele : allHeaders) {
			data.add(ele.getText());
		}
		for(WebElement ele : allData) {
			data.add(ele.getText());
		}
		System.out.println(data.size());
		
		for(String str : data) {
			System.out.println(str);
		}
	}

}

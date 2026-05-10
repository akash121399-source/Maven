import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NumericValueSum {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		List<WebElement> allNumberic = driver.findElements(By.xpath("//table[@id='table1']//tbody/tr/td[2]"));
		System.out.println("numeric count :" +allNumberic.size());
		
		ArrayList<String> al = new ArrayList<String>();
		for(WebElement ele : allNumberic) {
			al.add(ele.getText());
		}
		int sum=0;
		for(String str:al) {
			int value=Integer.parseInt(str);
			sum+=value;
		}
		System.out.println(sum);
	}

}

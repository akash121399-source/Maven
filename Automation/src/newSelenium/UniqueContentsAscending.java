package newSelenium;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UniqueContentsAscending {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/Dropdown.html");
		 WebElement dropdown = driver.findElement(By.xpath("//select[@name='students']"));
		 
		 Select select=new Select(dropdown);
		 List<WebElement> allOptions = select.getOptions();
		 
		 Set<String> ts=new TreeSet<String>();
		 for(WebElement ele : allOptions) {
			 ts.add(ele.getText());
		 }
		 System.out.println(ts);
	}

}

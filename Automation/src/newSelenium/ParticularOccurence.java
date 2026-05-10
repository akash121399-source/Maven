package newSelenium;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ParticularOccurence {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/Dropdown.html");
		 WebElement dropdown = driver.findElement(By.xpath("//select[@name='students']"));
		 
		 Select select=new Select(dropdown);
		 List<WebElement> allOptions = select.getOptions();
		 
		Map<String, Integer> map = new HashMap<String,Integer>();
		
		for(int i=0;i<allOptions.size();i++) {
			if(map.containsKey(allOptions.get(i).getText())) {
				map.put(allOptions.get(i).getText(), map.get(allOptions.get(i).getText())+1);
			}
			else {
				map.put(allOptions.get(i).getText(), 1);
			}
		}
		System.out.println("occurence of pratingya is :" +map.get("Pratingya"));
	}

}

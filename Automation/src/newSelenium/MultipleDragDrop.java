package newSelenium;


import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleDragDrop {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Downloads/DragDrop.html");
		Map<String, String> map = new HashMap<String,String>();
		map.put("country_india", "//div[text()='New Delhi']");
		map.put("country_france", "//div[text()='Paris']");
		map.put("country_japan", "//div[text()='Tokyo']");
		map.put("country_brazil", "//div[text()='Brasília']");
		map.put("country_canada", "//div[text()='Ottawa']");
		for(Entry<String, String> entry : map.entrySet()) {
			Actions actions=new Actions(driver);
			actions.dragAndDrop(driver.findElement(By.id(entry.getKey())), driver.findElement(By.xpath(entry.getValue()))).perform();
		}
	}

}

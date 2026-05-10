package assignment_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q83 {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspider.com/ui/table/tableSort");
	List<WebElement> allPriceBeforeClick = driver.findElements(By.xpath("//tr//td[4]"));
	List<String> al = new ArrayList<String>();
	for(WebElement ele : allPriceBeforeClick) {
		al.add(ele.getText());
		Collections.sort(al);
		driver.findElement(By.xpath("//section[text()='Price']/..")).click();
		List<WebElement> allPriceAfterClick = driver.findElements(By.xpath("//tr//td[4]"));
		List<String> al1 = new ArrayList<String>();
		for(WebElement ele1 : allPriceAfterClick) {
			al1.add(ele1.getText());
			System.out.println(ele1.getText());
		}
			if(al.equals(al1))
				System.out.println("prices sorted in ascending order");
			Collections.sort(al,Collections.reverseOrder());
			driver.findElement(By.xpath("//section[text()='Price']/..")).click();
			List<WebElement> allPriceAfterClick1 = driver.findElements(By.xpath("//tr//td[4]"));
			List<Integer> al2 = new ArrayList<Integer>();
			for(WebElement ele3 : allPriceAfterClick) {
				al2.add(Integer.parseInt(ele.getText()));
				System.out.println(ele.getText());
			}
			if(al.equals(al2))
				System.out.println("prices sorted in descending order");
		}
	
	}

}

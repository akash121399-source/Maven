package newSelenium;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/checkbox.html");
		
		List<WebElement> allCheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println("number of checkbox present:" + allCheckboxes.size());
		
		
		//Click on all checkboxes
		for(int i=0;i<allCheckboxes.size();i++) {
			Thread.sleep(1000);
			allCheckboxes.get(i).click();
		}
		
		//Click on alternate checkboxes
		for(int i=0;i<allCheckboxes.size();i+=2) {
			Thread.sleep(1000);
			allCheckboxes.get(i).click();
		}
		
		//Check on alternate checkboxes in reverse order
		for(int i=allCheckboxes.size()-1;i>=0;i-=2) {
			Thread.sleep(1000);
			allCheckboxes.get(i).click();
		}
		
		//click on all checkboxes using for each loop
		for(WebElement ele : allCheckboxes) {
			Thread.sleep(1000);
			ele.click();
		}
	}

}

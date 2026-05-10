package New_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q44_Slider {
	public static void main(String[] args){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/slider?sublist=0");
		WebElement slider = driver.findElement(By.xpath("//input[@type='range']"));
		slider.sendKeys("$55");
		String stringvalue = slider.getAttribute("value");
		int intvalue = Integer.parseInt(stringvalue);
		System.out.println("Slider Value: " + stringvalue);
		
		driver.quit();
	}

}

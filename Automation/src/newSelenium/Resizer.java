package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Resizer {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/resizable/");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		WebElement resizer=driver.findElement(By.xpath("//div[@class='ui-resizable-handle ui-resizable-e']"));
		
		Actions actions=new Actions(driver);
		actions.pause(3000).dragAndDropBy(resizer, 100, 80).perform();
	}

}

package New_assignment;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EnterData {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		Actions actions=new Actions(driver);
		actions.pause(2000).sendKeys("Arpita").sendKeys(Keys.TAB).sendKeys("1234").perform();
		
		driver.get("https://www.facebook.com/reg/?entry_point=login&next=");
		Actions actions1=new Actions(driver);
		actions1.sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys("Arpita").sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys("Priyadarshini").perform();
	}

}

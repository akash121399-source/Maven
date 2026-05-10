package ninjatestcase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
public WebDriver driver;
	
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
	}
		  public void tearDown() {
		        driver.quit();
		    }

}

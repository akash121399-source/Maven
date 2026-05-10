package pageload;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DifferentWaysEnterData {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement username = driver.findElement(By.name("email"));
		
		//by using JavascriptExecutor Interface
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='a'", username);
		//by using sendKeys() of WebElement Interface
		username.sendKeys("b");
		//by using sendKeys() of Actions Class
		Actions actions=new Actions(driver);
		actions.sendKeys("c").perform();
		//by using sendKeys() of WebElement Interface and passing argument of StringBuffer and StringBuilder
		StringBuffer buffer=new StringBuffer("d");
		StringBuilder builder=new StringBuilder("e");
		username.sendKeys(buffer);
		username.sendKeys(builder);
	}

}

package spicalllocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ByIdOrName;
import org.openqa.selenium.support.pagefactory.ByAll;

public class SpicalLocators {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		WebElement username = driver.findElement(new ByIdOrName("username"));
		username.sendKeys("Akash");
		
		 // ByAll locator (correct syntax)
        WebElement userName = driver.findElement(
                new ByAll(
                        By.id("username"),
                        By.name("username"),
                        By.xpath("//input[@placeholder='Username']")
                )
        );

        userName.sendKeys("Akash123");
		
	}

}

package assertion;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class IntValidation {
	public WebDriver driver;
	@Test
	public void demo() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath("//span[text()='selenium']"), 10));
		List<WebElement> allOptions = driver.findElements(By.xpath("//span[text()='selenium']"));
		
		
		if(allOptions.size() == 10)
			System.out.println("all options present");
		else
			System.out.println("all options not present");
		
		Assert.assertEquals(allOptions.size(), 10,"all options not present");
		Reporter.log("all options present",true);
		
		driver.quit();
	}

}

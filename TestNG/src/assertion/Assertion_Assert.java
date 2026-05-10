package assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_Assert {
	public WebDriver driver;
		@Test
		public void titleValidate() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("actiTIME-Login"));
		
		Assert.assertEquals(driver.getTitle(),"actiTIME-Login","user has not navigated to login page");
		System.out.println("user has navigated to login page");
		
		driver.findElement(By.id("username")).sendKeys("sahoopratingya@gmail.com");
	}
		@Test(dependsOnMethods="titleValidate")
		public void aebra() {
			System.out.println("zebra");
		}

}

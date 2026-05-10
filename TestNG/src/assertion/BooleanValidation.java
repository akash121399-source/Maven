package assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class BooleanValidation {
	public WebDriver driver;
	@Test
	public void demo() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement usernameTextbox=driver.findElement(By.name("email"));
		Assert.assertEquals(usernameTextbox.isDisplayed(),true,"element is not displayed");
		Assert.assertTrue(usernameTextbox.isDisplayed(),"element is not displayed");
		Reporter.log("element is displayed", true);
		driver.quit();
	}

}

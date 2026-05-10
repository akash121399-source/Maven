package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DependentIndependent {
	public static void main(String[] args) {
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.selenium.dev/downloads/");
//		WebElement javaChangelog=driver.findElement(By.xpath("//p[text()='Java']/..//a[text()='Changelog']"));
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click();",javaChangelog);
		
		
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/downloads/");
		WebElement javaChangelog=driver.findElement(By.xpath("//p[text()='Java']/..//a[text()='Changelog']"));
		driver.executeScript("arguments[0].click();",javaChangelog);
	}

}

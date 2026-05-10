package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathFunctions {
	public static void main(String[] args) {
		//String Function
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		//1. text()----exact text matching
		//driver.findElement(By.xpath("//span[text()='Forgotten password?']")).click();
		//2. contains()---dynamic text or attribute or ID
		//driver.findElement(By.xpath("//a[contains(text().'?')]")).click();
		//3. starts-with()-----dynamic prefix
		driver.findElement(By.xpath("//span[starts-with(text().'Forgotten')]")).click();
		driver.findElement(By.xpath("//input[starts-with(@autocomplete'username')]")).sendKeys("123");
		//4. normalize-space()----extra space issue
		driver.findElement(By.xpath("//a[normalize-space()='google']"));
		//5. string-length()-----get the string length
		driver.findElement(By.xpath("//a[string-length()<10]"));
	}

}

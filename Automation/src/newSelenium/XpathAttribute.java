package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAttribute {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.findElement(By.xpath("//input[@autocomplete='username webauthn']")).sendKeys("Akash");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("12345");
	}

}

package properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadData {
	public WebDriver driver;
	@Test
	public void readDataProperties() throws IOException {
		FileInputStream fis=new FileInputStream("src/test/resources/properties/data.properties");
		Properties p=new Properties();
		p.load(fis);
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(p.getProperty("url"));
		
		driver.findElement(By.id(p.getProperty("usernamelocator"))).sendKeys(p.getProperty("username"));
		driver.findElement(By.name(p.getProperty("passwordlocator"))).sendKeys(p.getProperty("password"));
		driver.findElement(By.id(p.getProperty("loginlocator"))).click();
	}

}

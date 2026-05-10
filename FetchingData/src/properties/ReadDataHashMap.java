package properties;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataHashMap {
	public static HashMap<String,String>getCredentials(){
		HashMap<String,String>map=new HashMap<String,String>();
		map.put("doctor", "akash:akash123");
		map.put("patient", "arpita:arpita123");
		map.put("accountant", "swati:queen123");
		map.put("pharmacy", "satya:satya123");
		return map;
	}
	public static String getUsername(String role) {
		String username=getCredentials().get(role).split(":")[0];
		return username;
	}
	@Test
	public void login() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/qman/login.do");
		driver.findElement(By.id("username")).sendKeys(getUsername("patient"));
		driver.findElement(By.name("pwd")).sendKeys(getCredentials().get("patient").split(":")[1]);
	}
	

}

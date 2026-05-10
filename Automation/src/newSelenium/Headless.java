package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Headless {
	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("headless");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/google2/login.do");
		if(driver.getTitle().equals("actiTIME-Login"))
			System.out.println("login page title validated");
		else
			System.out.println("login page title not validated");
		driver.findElement(By.id("username")).sendKeys("sahoopratingya@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("pratingya123");
		driver.findElement(By.id("loginButton")).click();
		
		if(driver.getTitle().equals("actiTIME-Enter TT"))
			System.out.println("home page title validated");
		else
			System.out.println("home page title not validated");
	}

}
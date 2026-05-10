package testcase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import page.CustomerPage;
import page.LoginPage;
import page.TasksPage;

public class TestCase1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/google2/login.do");
		
		LoginPage login=new LoginPage(driver);
		login.logoDisplay();
		login.login();
		
		  try {
	            Thread.sleep(3000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
		
		TasksPage tasks=new TasksPage(driver);
		tasks.clickTasks();
		
		  try {
	            Thread.sleep(3000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
		
		CustomerPage customer=new CustomerPage(driver);
		customer.createCustomer("Akash");
		
		
		driver.quit();
				
		 		
	}

}

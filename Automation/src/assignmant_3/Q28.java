package assignmant_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q28 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://online.actitime.com/it1/login.do");
		driver.findElement(By.xpath("//a[.='Forgot your password?']")).click();
	}

}

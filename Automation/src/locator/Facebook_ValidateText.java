package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_ValidateText {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		String text = driver.findElement(By.linkText("Create a Page")).getText();
		System.out.println(text);
		
		if(text.equals("Create a Page"))
			System.out.println("Text is Validated");
		else
			System.out.println("Text is not Validated");
		
		driver.quit();
	}

}

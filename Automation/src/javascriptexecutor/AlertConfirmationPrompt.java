package javascriptexecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertConfirmationPrompt {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("alert('Do you want to buy anything ?')");
		js.executeScript("confirm('Are you Shopaholic ?')");
		js.executeScript("prompt('Enter your Name')");
	}

}

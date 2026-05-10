package javascriptexecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RandomScroll {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		for(int i=0;i<=5;i++) {
			Thread.sleep(1000);
			js.executeScript("window.scrollBy(0,500)");
		}
		for(int i=0;i<=5;i++) {
			Thread.sleep(1000);
			js.executeScript("window.scrollBy(0,-500)");
		}
	}

}

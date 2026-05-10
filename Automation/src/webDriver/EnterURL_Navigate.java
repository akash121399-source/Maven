package webDriver;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeDriver;

public class EnterURL_Navigate {
	public static void main(String[] args) throws MalformedURLException {
		ChromeDriver driver = new ChromeDriver();
		
		//String argument
		driver.navigate().to("https://www.google.com");
		
		//URL Class object argument
		URL url = new URL("https://www.amazon.in");
		driver.navigate().to(url);
	}

}

package webDriver;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MultipleOptions {
	public static void main(String[] args) {
		List<String> al = new ArrayList<String>();
		al.add("disable.notifications");
		al.add("start-maximized");
		al.add("incognito");
		ChromeOptions options = new ChromeOptions();
		options.addArguments(al);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.singaporeair.com/en_UK/in/home#/book/bookflight");
	}

}

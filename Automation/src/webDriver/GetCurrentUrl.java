package webDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		System.out.println("current url is:" + driver.getCurrentUrl());
		
		if(driver.getCurrentUrl().equals("https://www.facebook.com"))
		System.out.println("current url is validated");
		else
			System.out.println("current url is not validated");
	}

}

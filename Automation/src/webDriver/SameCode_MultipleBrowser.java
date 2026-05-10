package webDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SameCode_MultipleBrowser {
	public static void test(ChromeDriver driver) {
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		System.out.println("title is :" +driver.getTitle());
		if(driver.getTitle().equals("Google"))
			System.out.println("title is validated");
		System.out.println("title is :" +driver.getCurrentUrl());
		if(driver.getCurrentUrl().equals("https://www.google.com/"))
			System.out.println("url is validated");
	}
	
	public static void test(EdgeDriver driver) {
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		System.out.println("title is :" +driver.getTitle());
		if(driver.getTitle().equals("Google"))
			System.out.println("title is validated");
		System.out.println("title is :" +driver.getCurrentUrl());
		if(driver.getCurrentUrl().equals("https://www.google.com/"))
			System.out.println("url is validated");
		
	}

	public static void main(String[] args) {
		ChromeDriver driver1=new ChromeDriver();
		test(driver1);
		
		EdgeDriver driver2=new EdgeDriver();
		test(driver2);
		// TODO Auto-generated method stub

	}

}

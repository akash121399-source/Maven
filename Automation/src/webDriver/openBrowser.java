package webDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class openBrowser {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.close();
		driver.quit();
	}

}

//public class openBrowser{
//	public static void main(String[] args) {
//		ChromeDriver driver=new ChromeDriver();
//		driver.get("htpps://facebook.com");
//		System.out.println("title is:" + driver.getTitle());
//		
//		if(driver.getTitle().contentEquals("Facebook-log in or sign up"))
//				System.out.println("title is validated");
//				else
//					System.out.println("title is not validated");
//	}
//}

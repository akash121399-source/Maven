package webDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		System.out.println("title is :" + driver.getTitle());
		
	//	if(driver.getTitle().equals("Facebook-log in or sign up"))
		//	if(driver.getTitle().equalsIgnoreCase("Facebook – log in or sign up"))
//				if(driver.getTitle().contains("log in or sign up"))
		
		if(driver.getTitle().contentEquals("Facebook – log in or sign up"))
			System.out.println("title is validated");
		else
			System.out.println("title is not validated");
		// TODO Auto-generated method stub

	}

}

package webDriver;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookieNamed {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Cookie cookie=driver.manage().getCookieNamed("ACE");
		if(cookie.getName().equals("ACE"))
			System.out.println("ACE cppkies is present");
	}

}

package webDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteCookieNamed {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().deleteCookieNamed("AEC");
		Set<Cookie> allCookies = driver.manage().getCookies();
		List<String> al = new ArrayList<String>();
		for(Cookie cookie : allCookies) {
			al.add(cookie.getName());
		}
		if(al.contains("AEC"))
			System.out.println("cookie is not deleted");
		else
			System.out.println("cookie is deleted");
	}

}

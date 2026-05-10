package webDriver;

import java.util.Set;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteAllCookies {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Set<Cookie> cookiesBeforeDelete=driver.manage().getCookies();
		System.out.println("cookies size before delete:" +cookiesBeforeDelete.size());
		driver.manage().deleteAllCookies();
		Set<Cookie> cookiesAfterDelete=driver.manage().getCookies();
		System.out.println("cookies size before delete:" +cookiesAfterDelete.size());
		if(cookiesAfterDelete.size()==0)
			System.out.println("all cookies are deleted");
	}

}

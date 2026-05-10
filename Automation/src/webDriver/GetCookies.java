package webDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookies {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Set<org.openqa.selenium.Cookie>allCookies=driver.manage().getCookies();
		System.out.println(allCookies.size());
		
		for(org.openqa.selenium.Cookie cookie : allCookies) {
			System.out.println(cookie.getName());
			System.out.println(cookie.getValue());
			System.out.println(cookie.getPath());
			System.out.println(cookie.getExpiry());
			System.out.println("===============");
		}
		List<String>all=new ArrayList<String>();
		for(org.openqa.selenium.Cookie cookie:allCookies) {
			all.add(cookie.getName());
		}
		List<String> al=new ArrayList<String>();
		al.add("_Secure-BUCKET");
		al.add("_Secure-STRP");
		al.add("NID");
		al.add("AEC");
		
		if(all.containsAll(all))
			System.out.println("all cookies are present");
		// TODO Auto-generated method stub

	}

}

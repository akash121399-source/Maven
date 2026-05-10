package testcase1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import page1.Search;

public class TestCase1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		Search search=new Search(driver);
		search.search();
		search.selectOptionFormSuggestion();
	}

}

package newSelenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class EnterUrl {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com");
	}

}

package webDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSetBrowserSize {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		System.out.println(driver.manage().window().getSize());
		Dimension dimension=new Dimension(300,300);
		driver.manage().window().setSize(dimension);
		System.out.println(driver.manage().window().getSize());
		

	}

}

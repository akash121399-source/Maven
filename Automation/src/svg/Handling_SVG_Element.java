package svg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_SVG_Element {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTML/src/svg11.html");
		driver.findElement(By.xpath("//*[local-name()='svg']")).click();
	}

}

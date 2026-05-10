package newSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Function {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/XpathFunction.html");
		
//		//1. String Function
//		//a. text()-----extra text matching
//		driver.findElement(By.xpath("//a[text()='qspiders website']")).click();
//		//b. contains()-----dynamic IDs or text or attribute
//		driver.findElement(By.xpath("//input[contains(@id,'username')]")).sendKeys("Arpita");
//		driver.findElement(By.xpath("//a[contains(text().'qspider')]")).click();
//		//c. start-with()-------dynamic prefix
//		driver.findElement(By.xpath("//input[starts-with(@id,'username')]")).sendKeys("Akash");
//		driver.findElement(By.xpath("//a[starts-with(text().'qspider')]")).click();
//		//d. normalize.space()------extra space issue
//		driver.findElement(By.xpath("//a[normalize-space()='qspider')]")).click();
//		//e. string-length()-------get the string length
//		driver.findElement(By.xpath("//a[string-length()>15]"));
//		driver.findElement(By.xpath("//a[string-length()<15]"));
//		driver.findElement(By.xpath("//a[string-length()=15]"));
//		driver.findElement(By.xpath("//a[string-length()>=15]"));
//		
//		
//		//2. Boolean Functions
//		//a. and-----multiple attributes
//		driver.findElement(By.xpath("//input[@type='text'and@name='username']")).sendKeys("Akash");
//		//b. or------multiple possibilities
//		driver.findElement(By.xpath("//input[@placeholder='firstname' or @name=firstname']")).sendKeys("akash");		
//		//c. not-------exclude fields
//		driver.findElement(By.xpath("//input[@type='text' and not(@disabled)]"));
//		driver.findElement(By.xpath("//input[@type='radio' and not(@value='2')] and not(@value='3')]"));
//		
//		//3. Node Functions
//		//a. last()------last element
//		driver.findElement(By.xpath("//ul/li[last()]"));
//		//b. position()-----find a particular element
//		driver.findElement(By.xpath("//input[@type='radio' and position()=2]"));
		
		//4. Number Functions
		driver.get("https://data.worldbank.org/indicator/SP.POP.TOTL");
		//a. floor()-------round down
		driver.findElement(By.xpath("//a[text()='Iceland']/../..//div[floor(text())='386']"));
		//b. ceiling()------round up
		driver.findElement(By.xpath("//a[text()='Iceland']/../..//div[ceiling(text())='387']"));
	}

}

package page1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Search {
	public WebDriverWait wait;
	@FindBy(id = "q")
	private WebElement searchTextbox;
	
	@FindBy(xpath="//ul[@role='listbox']//li//span")
	private List<WebElement>allOptions;
	
	public Search(WebDriver driver) {
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void search() {
		wait.until(ExpectedConditions.visibilityOf(searchTextbox));
		searchTextbox.sendKeys("selenium");
	}
	
	public void selectOptionFormSuggestion() {
		wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath("//span[text()='selenium']"), 10));
		System.out.println("number of suggestions :" +allOptions.size());
		for(WebElement ele :allOptions) {
			if(ele.getText().toLowerCase().equals("selenium interview questions")) {
				ele.click();
				break;
			}
		}
	}

}

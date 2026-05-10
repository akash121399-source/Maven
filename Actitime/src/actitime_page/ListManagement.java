package actitime_page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ListManagement {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath = "//span[text()='Types of Work']")
	private WebElement typesOfWorkTab;
	
	@FindBy(xpath = "//div[text()='New Type']")
	private WebElement newTypeTab;
	
	public ListManagement(WebDriver driver)
	{
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void typesOfWork()
	{	
		wait.until(ExpectedConditions.elementToBeClickable(typesOfWorkTab));
		typesOfWorkTab.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(newTypeTab));
		newTypeTab.click();
	}

}

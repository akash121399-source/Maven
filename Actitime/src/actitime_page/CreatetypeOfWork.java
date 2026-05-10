package actitime_page;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreatetypeOfWork {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath = "//input[@placeholder='Enter name']")
	private WebElement nameOfWorkText;
	
	@FindBy(xpath = "//span[text()='Save']")
	private WebElement saveButton;
	
	@FindBy(xpath = "(//*[@class='components-Modal-closeIcon--KQNmTbOj'])[2]")
	private WebElement crossButton;
	
	@FindBy(xpath = "//*[@class='components-Modal-closeIcon--KQNmTbOj']")
	private WebElement crossButton2;
	
	public CreatetypeOfWork(WebDriver driver)
	{
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void typesOfWork()
	{	
		try {
		wait.until(ExpectedConditions.visibilityOf(nameOfWorkText));
		nameOfWorkText.sendKeys("Automation Testing");
		}
		catch(Exception e)
		{
			JavascriptExecutor js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click()",nameOfWorkText);
		}
		
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		crossButton.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		crossButton2.click();
	}

}

package actitime_page;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUsers {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(id = "createUserPanel_firstNameField")
	private WebElement firstNameTextField;
	
	@FindBy(id = "createUserPanel_lastNameField")
	private WebElement lastNameTextField;
	
	@FindBy(id = "createUserPanel_emailField")
	private WebElement emailTextField;
	
	@FindBy(xpath = "//div[text()='Save & Send Invitation']")
	private WebElement saveAndSendButton;
	
	@FindBy(xpath = "(//span[text()='Close'])[2]")
	private WebElement crossButton;
	
	
	public AddUsers(WebDriver driver)
	{
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	public void sendInvitationToUsers()
	{
		
		try {
		 wait.until(ExpectedConditions.visibilityOf(firstNameTextField));
		 firstNameTextField.sendKeys("Akash");
		}
		catch(Exception e)
		{
			wait.until(ExpectedConditions.visibilityOf(firstNameTextField));
			JavascriptExecutor js =(JavascriptExecutor)driver;
		    js.executeScript("arguments[0].value='Akash';",firstNameTextField);
		}
		
		try {
		 wait.until(ExpectedConditions.visibilityOf(lastNameTextField));
		 lastNameTextField.sendKeys("Sabar");
		}
		catch(Exception e)
		{
			JavascriptExecutor js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].value='Sabar';",lastNameTextField);
		}
		 
		try
		{
		 wait.until(ExpectedConditions.visibilityOf(emailTextField));
		 emailTextField.sendKeys("akash@gmail.com");
		}
		catch(Exception e)
		{
			JavascriptExecutor js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].value='akash@gmail.com';",emailTextField);

		}
		
		 wait.until(ExpectedConditions.elementToBeClickable(saveAndSendButton));
		 saveAndSendButton.click();
		
		
		 wait.until(ExpectedConditions.invisibilityOf(saveAndSendButton));
		
		
		try 
		{	
			wait.until(ExpectedConditions.elementToBeClickable(crossButton));
			crossButton.click();
		}
		catch(Exception e)
		{
			JavascriptExecutor js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", crossButton);
		}
		 
		 
	}

}

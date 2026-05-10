package actitime_page;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewCustomerAdd {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
	private WebElement enterCustomerText;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Customer Description']")
	private WebElement enterCustomerDescription;
	
	@FindBy(xpath = "//div[text()='Create Customer']")
	private WebElement createCustomerButton;
	
	public NewCustomerAdd(WebDriver driver)
	{
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void createNewCustomer()
	{
		Random random = new Random();
	    int num = random.nextInt(1000);		
		wait.until(ExpectedConditions.visibilityOf(enterCustomerText));
		enterCustomerText.sendKeys("Akash" + num);
		
		 wait.until(ExpectedConditions.visibilityOf(enterCustomerDescription));
		enterCustomerDescription.sendKeys("QA Tester");
		
		 wait.until(ExpectedConditions.visibilityOf(createCustomerButton));
		createCustomerButton.click();
	}

}

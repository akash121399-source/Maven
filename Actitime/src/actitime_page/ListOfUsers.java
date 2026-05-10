package actitime_page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ListOfUsers {
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath = "//div[text()='New User']")
	private WebElement newUserButton;
	
	public ListOfUsers(WebDriver driver)
	{
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void newUsers()
	{
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(newUserButton));
		newUserButton.click();
	}

}

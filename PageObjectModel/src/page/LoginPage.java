package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id="username")
	private WebElement usernameTextbox;
	
	@FindBy(name="pwd")
	private WebElement passwordTextbox;
	
	@FindBy(id="keepLoggedInCheckBox")
	private WebElement keepLoggedInCheckBox;
	
	@FindBy(id="loginButton")
	private WebElement loginButton;
	
	@FindBy(id="toPasswordRecoveryPageLink")
	private WebElement forgotpasswordHyperlink;
	
	@FindBy(xpath="//a[text()='actiTIME Inc.']")
	private WebElement actitimelncHyperlink;
	
	@FindBy(xpath="//div[@class='atLogoImg']")
	private WebElement appLogo;
	
	@FindBy(xpath="//span[@class='components-TruncatedText-oneLine--k4DPsC7f']")
	private WebElement TimeTrack;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void logoDisplay() {
		System.out.println("application logo is displayed :" +appLogo.isDisplayed());
	}
	
	public void login() {
		usernameTextbox.sendKeys("sahoopratingya@gmail.com");
		passwordTextbox.sendKeys("pratingya123");
		keepLoggedInCheckBox.click();
		loginButton.click();
	}
	
	public void forgotPassword() {
		forgotpasswordHyperlink.click();
	}
	
	public void actitimeinc() {
		actitimelncHyperlink.click();
	}
	
	public void timeTrack() {
		TimeTrack.click();
	}

}

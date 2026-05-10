package actitime_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	    //declaration 	
		@FindBy(id = "username")
		private WebElement usermameTextbox;
		
		@FindBy(name ="pwd")
		private WebElement passwordTextbox;
		
		@FindBy(id = "keepLoggedInCheckBox")
		private WebElement keepLoggedInCheckBox;
		
		@FindBy(id = "loginButton")
		private WebElement loginButton;
		
		@FindBy(id = "toPasswordRecoveryPageLink")
		private WebElement forgotPasswordHyperlink;
		
		@FindBy(xpath = "//a[text()='actiTIME Inc.']")
		private WebElement actitimeIncHyperlink;
		
		@FindBy(xpath = "//div[@class='atLogoImg']")
		private WebElement aaplogo;
		
		//initialization
		public Login(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		//utilization
		public void logoDisplay()
		{
			aaplogo.isDisplayed();
		}
		
		public void login()
		{
			usermameTextbox.sendKeys("sahoopratingya@gmail.com");
			passwordTextbox.sendKeys("pratingya123");
			keepLoggedInCheckBox.click();
			loginButton.click();
		}
		
		public void forgotPassword()
		{
			forgotPasswordHyperlink.click();
		}
		
		public void actitimeInc()
		{
			actitimeIncHyperlink.click();
		}

}

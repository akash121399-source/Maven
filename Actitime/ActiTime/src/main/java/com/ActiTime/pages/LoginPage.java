package com.ActiTime.pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ActiTime.utilities.AutoConstant;
import com.ActiTime.utilities.BasePage;
import com.ActiTime.utilities.ExcelLibrary;



public class LoginPage extends BasePage implements AutoConstant
{
	@FindBy(id = "username")
	private WebElement usernameTextbox;
	
	@FindBy(name = "pwd")
	private WebElement passwordTextbox;
	
	@FindBy(id = "loginButton")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void login() throws IOException
	{
		sendKeys(usernameTextbox, ExcelLibrary.getStringValueFromCell(sheet_name_login, 1, 0));
		sendKeys(passwordTextbox, ExcelLibrary.getStringValueFromCell(sheet_name_login, 1, 1));
		click(loginButton);
	}
}
package com.ActiTime.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ActiTime.utilities.BasePage;


public class HomePage extends BasePage
{
	@FindBy(xpath = "//span[text()='Tasks']")
	private WebElement tasksLink;
	
	@FindBy(xpath = "//button[@data-testid='popup_menu_button_profile']")
	private WebElement profileIcon;
	
	@FindBy(xpath = "//div[text()='Logout']")
	private WebElement logoutLink;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnTasks()
	{
		click(tasksLink);
	}
	
	public void logout()
	{
		click(profileIcon);
	    waitForVisibility(logoutLink);
		click(logoutLink);
	}
}
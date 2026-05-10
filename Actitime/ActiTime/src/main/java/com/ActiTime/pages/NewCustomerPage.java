package com.ActiTime.pages;

import java.io.IOException;
import java.util.Random;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ActiTime.utilities.AutoConstant;
import com.ActiTime.utilities.BasePage;
import com.ActiTime.utilities.ExcelLibrary;



public class NewCustomerPage extends BasePage implements AutoConstant
{	
	@FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
	private WebElement entercustomernameTextbox;

	@FindBy(xpath = "//div[text()='Create Customer']")
	private WebElement createcustomerButton;
	
	public NewCustomerPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void createCustomer() throws IOException 
	{
		Random random=new Random();
		int num = random.nextInt(1000);
		sendKeys(entercustomernameTextbox, ExcelLibrary.getStringValueFromCell(sheet_name_customer, 1, 0)+num);
		
		click(createcustomerButton);
	}
}
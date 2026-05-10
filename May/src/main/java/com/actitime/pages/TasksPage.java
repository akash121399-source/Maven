package com.actitime.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.actitime.utilities.BasePage;

public class TasksPage extends BasePage{
	@FindBy(xpath = "//div[@class='addNewButton']")
	private WebElement addButton;
	
	@FindBy(xpath = "//div[text()='New Customer']")
	private WebElement newcustomerLink;
	
	@FindBy(xpath = "//div[contains(@class,'node customerNode')]")
	private List<WebElement> allcustomerList;
	
	@FindBy(xpath = "//div[text()='qspiders']/../..//div[@class='editButton']")
	private WebElement customersettingButton;
	
	@FindBy(xpath = "(//div[@class='nameLabel'])[1]")
	private WebElement customereditField;
	
	@FindBy(xpath = "//input[@placeholder='Enter Customer Name']")
	private WebElement entercustomernameTextbox;
	
	public TasksPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void clickonAdd()
	{
		click(addButton);
	}
	
	public void clickonNewCustomer()
	{
		click(newcustomerLink);
	}
	
	public void createcustomerValidate() throws InterruptedException
	{
		List<String> al=new ArrayList<String>();
		for(WebElement ele : allcustomerList)
		{
			al.add(ele.getText());
		}
		if(al.contains("qspiders"))
			System.out.println("customer is created");
		else
			System.out.println("customer is not created");
	}

}

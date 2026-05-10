package com.ActiTime.tests;

import java.io.IOException;
import org.testng.annotations.Test;

import com.ActiTime.pages.HomePage;
import com.ActiTime.pages.NewCustomerPage;
import com.ActiTime.pages.TasksPage;
import com.ActiTime.utilities.BaseTest;


public class TC1_CreateCustomer extends BaseTest
{
	@Test
	public void createCustomer() throws IOException
	{
		HomePage homePage=new HomePage(driver);
		homePage.clickOnTasks();
		
		TasksPage tasksPage=new TasksPage(driver);
		tasksPage.clickonAdd();
		tasksPage.clickonNewCustomer();
		
		NewCustomerPage customerPage=new NewCustomerPage(driver);
		customerPage.createCustomer();
	}
}
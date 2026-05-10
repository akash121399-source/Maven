package com.actitime.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.actitime.pages.HomePage;
import com.actitime.pages.NewCustomerPage;
import com.actitime.pages.TasksPage;
import com.actitime.utilities.BaseTest;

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

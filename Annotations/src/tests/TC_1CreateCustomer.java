package tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseTest;

public class TC_1CreateCustomer extends BaseTest{
	@Test
	public void createCustomer() {
		Reporter.log("customer", true);
	}
	@Test
	public void deleteCustomer() {
		Reporter.log("customer", true);
	}

}

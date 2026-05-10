package pages;

import org.testng.annotations.Test;

public class MultipleGroups {
	@Test(groups="Smoke")
	public void login() {
		System.out.println("login");
	}
	
	@Test(groups= {"Smoke","Regression"})
	public void createCustomer() {
		System.out.println("customer created");
	}
	
	@Test(groups="Regression")
	public void deleteCustomer() {
		System.out.println("customer deleted");
	}
	
	@Test(groups="Functional")
	public void logout() {
		System.out.println("logout");
	}
}

package pages;

import org.testng.annotations.Test;

public class TC_001 {
	@Test(groups="Smoke")
	public void login() {
		System.out.println("login-customer");
	}
	
	@Test(groups="Regression",dependsOnGroups = "Smoke")
	public void createCustomer() {
		System.out.println("customer created");
	}
	
	@Test(groups="Regression",dependsOnGroups = "createCustome")
	public void deleteCustomer() {
		System.out.println("customer deleted");
	}
	
	@Test(groups="Functional",dependsOnGroups = "Regression")
	public void logout() {
		System.out.println("logout-customer");
	}

}

package pages;

import org.testng.annotations.Test;

public class TC_004 {
	@Test(groups="Smoke")
	public void login() {
		System.out.println("login-edit");
	}
	
	@Test(groups="Regression",dependsOnGroups = "Smoke")
	public void createEdit() {
		System.out.println("edit created");
	}
	
	@Test(groups="Regression",dependsOnGroups = "createCustome")
	public void deleteEdit() {
		System.out.println("edit deleted");
	}
	
	@Test(groups="Functional",dependsOnGroups = "Regression")
	public void logout() {
		System.out.println("logout-customer");
	}

}

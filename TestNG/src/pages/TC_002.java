package pages;

import org.testng.annotations.Test;

public class TC_002 {
	@Test(groups="Smoke")
	public void login() {
		System.out.println("login-work");
	}
	
	@Test(groups="Regression",dependsOnGroups = "Smoke")
	public void createWork() {
		System.out.println("work created");
	}
	
	@Test(groups="Regression",dependsOnGroups = "createCustome")
	public void deleteWork() {
		System.out.println("work deleted");
	}
	
	@Test(groups="Functional",dependsOnGroups = "Regression")
	public void logout() {
		System.out.println("logout-customer");
	}

}

package pages;

import org.testng.annotations.Test;

public class TC_003 {
	@Test(groups="Smoke")
	public void login() {
		System.out.println("login-User");
	}
	
	@Test(groups="Regression",dependsOnGroups = "Smoke")
	public void createUser() {
		System.out.println("user created");
	}
	
	@Test(groups="Regression",dependsOnGroups = "createCustome")
	public void deleteUser() {
		System.out.println("user deleted");
	}
	
	@Test(groups="Functional",dependsOnGroups = "Regression")
	public void logout() {
		System.out.println("logout-customer");
	}

}

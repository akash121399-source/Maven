package invocationcount;

import org.testng.annotations.Test;

public class skip {
	@Test(priority=1)
	public void login() {
		System.out.println("login");
	}
	@Test(priority=2, invocationCount=0)
	public void createUser() {
		System.out.println("user created");
	}
	@Test(priority=3)
	public void logout() {
		System.out.println("logout");
	}

}

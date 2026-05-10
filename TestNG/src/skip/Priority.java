package skip;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority=1)
	public void login() {
		System.out.println("login");
	}
	@Test(priority=2)
	public void createCustomer() {
		System.out.println("customer created");
	}
	@Test(priority=3)
	public void logout() {
		System.out.println("logout");
	}

}

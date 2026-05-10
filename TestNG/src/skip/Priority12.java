package skip;

import org.testng.annotations.Test;

public class Priority12 {
	@Test(priority=-1)
	public void login() {
		System.out.println("login");
	}
	@Test
	public void createCustomer() {
		System.out.println("customer created");
	}
	@Test
	public void deletCustomer() {
		System.out.println("customer deleted");
	}
	@Test(priority=1)
	public void logout() {
		System.out.println("logout");
	}

}



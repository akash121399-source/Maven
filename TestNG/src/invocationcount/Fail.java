package invocationcount;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Fail {
	@Test(priority=1)
	public void login() {
		System.out.println("login");
	}
	@Test(priority=2)
	public void createCustomer() {
		Assert.fail();
		System.out.println("customer created");
	}
	@Test(priority=3)
	public void logout() {
		Assert.fail("----deliberate fail----");
		System.out.println("logout");
	}

}

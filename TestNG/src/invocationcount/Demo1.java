package invocationcount;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void login() {
		System.out.println("login");
	}
	@Test(dependsOnMethods="login")
	public void createCustomer() {
		Assert.fail();
		System.out.println("customer created");
	}
	@Test(dependsOnMethods="createCustomer")
	public void deleteCustomer() {
		System.out.println("customer created");
	}
	@Test(dependsOnMethods="deleteCustomer")
	public void logout() {
		System.out.println("logout");
	}

}

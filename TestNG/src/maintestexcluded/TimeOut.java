package maintestexcluded;

import org.testng.annotations.Test;

public class TimeOut {
	@Test
	public void login() {
		System.out.println("login");
	}
	
	@Test(dependsOnMethods="login", timeOut=200)
	public void createCustomer() {
		System.out.println("customer created");
	}
	
	@Test(dependsOnMethods="createCustomer")
	public void deleteCustomer() {
		System.out.println("customer deleted");
	}
	
	@Test(dependsOnMethods= {"login","deleteCustomer"})
	public void logout() {
		System.out.println("logout");
	}

}

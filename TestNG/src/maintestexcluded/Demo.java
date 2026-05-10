package maintestexcluded;

import org.testng.annotations.Test;

public class Demo {
	@Test
	public void login() {
		System.out.println("login");
	}
	
	@Test(dependsOnMethods="login")
	public void createCustomer() {
		System.out.println("customer created");
	}
	
	@Test(dependsOnMethods= {"login","deleteCustomer"}, ignoreMissingDependencies=true)
	public void logout() {
		System.out.println("logout");
	}

}

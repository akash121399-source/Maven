package invocationcount;

import org.testng.annotations.Test;

public class InvocationTimeout {
	@Test
	public void login() {
		System.out.println("login");
	}
	
	@Test(dependsOnMethods="login",invocationCount=5,invocationTimeOut=2000)
	public void CreateUser() {
		System.out.println("user created");
	}
	
	@Test(dependsOnMethods={"login","createUser"})
	public void logout() {
		System.out.println("logout");
	}

}

package assertion;

import org.testng.Reporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotations2 {
	@Test(dependsOnMethods="surya")
	public void sanju() {
		Reporter.log("sanju", true);
	}
	@Test
	public void surya() {
		Reporter.log("surya", true);
	}
	@BeforeSuite
	public void virat() {
		Reporter.log("virat", true);
	}
	@BeforeSuite
	public void dhoni() {
		Reporter.log("dhoni", true);
	}
	
	@AfterSuite
	public void rohit() {
		Reporter.log("rohit", true);
	}
	@AfterSuite
	public void sachin() {
		Reporter.log("sachin", true);
	}

}

package assertion;

import org.testng.Reporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotations4 {
	@Test()
	public void sanju() {
		Reporter.log("sanju", true);
	}
	@Test
	public void dhoni() {
		Reporter.log("dhoni", true);
	}
	@Test
	public void surya() {
		Reporter.log("surya", true);
	}
	@BeforeSuite
	public void virat() {
		Reporter.log("virat", true);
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

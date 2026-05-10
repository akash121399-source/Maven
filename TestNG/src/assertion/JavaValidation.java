package assertion;

import java.util.ArrayList;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class JavaValidation {
	@Test
	public void demo() {
		ArrayList<String> al = new ArrayList<String>();
		al.add("akash");
		al.add("anmol");
		
		Assert.assertEquals(al.contains("kuki"),true,"element is not present");
		Assert.assertTrue(al.contains("kuki"),"element is not present");
		Reporter.log("element is present", true);
	}

}

package skip;

import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void a() {
		System.out.println("a");
	}
	@Test(enabled=false)
	public void b() {
		System.out.println("b");
	}
	@Test
	public void c() {
		System.out.println("c");
	}

}

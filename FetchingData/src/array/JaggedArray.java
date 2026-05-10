package array;

import org.testng.annotations.DataProvider;

public class JaggedArray {
	@DataProvider(name = "studentdetails")
	public Object[][]data(){
		Object[][]data= {
				{"arpita","arpita123"},
				{"akash","akash123"},
				{"priya","priya123"}
		};
		return data;
	}
	@DataProvider(name = "studentdetails")
	public void demo(Object[]obj) {
		for(int i=0;i<obj.length;i++) {
			System.out.println(obj[i] +"");
		}
		System.out.println();
		System.out.println("******");
			
	}

}

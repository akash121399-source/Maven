package pages;

import org.openqa.selenium.WebDriver;

public class DeleteCustomer {
	 WebDriver driver;

	    public DeleteCustomer(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void deleteCustomer() {
	        System.out.println("Customer Deleted");
	    }

}

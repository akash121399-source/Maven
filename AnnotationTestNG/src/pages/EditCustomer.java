package pages;

import org.openqa.selenium.WebDriver;

public class EditCustomer {
	WebDriver driver;

    public EditCustomer(WebDriver driver) {
        this.driver = driver;
    }

    public void editCustomer() {
        System.out.println("Customer Edited");
    }

}

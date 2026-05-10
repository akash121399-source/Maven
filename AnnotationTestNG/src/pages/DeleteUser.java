package pages;

import org.openqa.selenium.WebDriver;

public class DeleteUser {
	 WebDriver driver;

	    public DeleteUser(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void deleteUser() {
	        System.out.println("User Deleted");
	    }

}

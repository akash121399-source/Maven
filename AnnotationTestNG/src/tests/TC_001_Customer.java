package tests;

import org.testng.annotations.Test;

import pages.DeleteCustomer;
import pages.EditCustomer;
import pages.Home;
import pages.NewCustomerAdd;
import pages.Tasks;

public class TC_001_Customer extends BaseTest {
	 @Test
	    public void customerTest() {
	        Home home = new Home(driver);
	        home.taskClick();

	        Tasks task = new Tasks(driver);
	        task.addButton();
	        task.addNewCustomer();

	        NewCustomerAdd add = new NewCustomerAdd(driver);
	        add.createNewCustomer();

	        EditCustomer edit = new EditCustomer(driver);
	        edit.editCustomer();

	        DeleteCustomer delete = new DeleteCustomer(driver);
	        delete.deleteCustomer();
	    }

}

package testcases;

import org.testng.annotations.Test;

import pages.AddUsers;
import pages.Home;
import pages.LogOut;
import pages.Login;
import pages.NewCustomerAdd;
import pages.Tasks;
import utility.BaseTest;

public class ActitimeTest extends BaseTest{
	@Test(priority = 1)
    public void loginTest() {
        Login login = new Login(driver);
        login.login();
    }

    @Test(priority = 2)
    public void createCustomerTest() {
        Home home = new Home(driver);
        home.clickTask();

        Tasks task = new Tasks(driver);
        task.addCustomer();

        NewCustomerAdd customer = new NewCustomerAdd(driver);
        customer.createCustomer();
    }

    @Test(priority = 3)
    public void createUserTest() {
        Home home = new Home(driver);
        home.clickUsers();

        AddUsers user = new AddUsers(driver);
        user.addUser();
    }

    @Test(priority = 4)
    public void logoutTest() {
        LogOut logout = new LogOut(driver);
        logout.logout();
    }

}

package tests;

import org.testng.annotations.Test;

import pages.DeleteUser;
import pages.EditUser;
import pages.Home;

public class TC_003_User extends BaseTest {
	@Test
    public void userTest() {
        Home home = new Home(driver);
        home.usersCreate();

        ListOfUsers list = new ListOfUsers(driver);
        list.newUsers();

        AddUsers add = new AddUsers(driver);
        add.sendInvitationToUsers();

        EditUser edit = new EditUser(driver);
        edit.editUser();

        DeleteUser delete = new DeleteUser(driver);
        delete.deleteUser();
    }

}

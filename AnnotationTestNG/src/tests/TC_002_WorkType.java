package tests;

import org.testng.annotations.Test;

import pages.Home;

public class TC_002_WorkType extends BaseTest {
    @Test
    public void workTypeTest() {
        Home home = new Home(driver);
        home.listManagement();

        ListManagement list = new ListManagement(driver);
        list.typesOfWork();

        CreatetypeOfWork create = new CreatetypeOfWork(driver);
        create.typesOfWork();

        EditTypeOfWork edit = new EditTypeOfWork(driver);
        edit.editType();

        DeleteTypeOfWork delete = new DeleteTypeOfWork(driver);
        delete.deleteType();
    }

}

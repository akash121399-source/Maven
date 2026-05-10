package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.AddUsers;
import pages.CreatetypeOfWork;
import pages.Home;
import pages.ListManagement;
import pages.ListOfUsers;
import pages.LogOut;
import pages.Login;
import pages.NewCustomerAdd;
import pages.Tasks;

public class TestCases {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/qman/login.do");
		
		Login login = new Login(driver);
		login.logoDisplay();
		login.login();
		
		Home home = new Home(driver);
		home.taskClick();
		
		Tasks task = new Tasks(driver);
		task.addButton();
		task.addNewCustomer();
		
		NewCustomerAdd add = new NewCustomerAdd(driver);
		add.createNewCustomer();
		
		home.usersCreate();
		
		ListOfUsers listUsers = new ListOfUsers(driver);
		listUsers.newUsers();
		
		 AddUsers addUser = new  AddUsers(driver);
		 addUser.sendInvitationToUsers();
		 
		 home.listManagement();
		 
		 ListManagement listMng = new ListManagement(driver);
		 listMng.typesOfWork();
		 
		 CreatetypeOfWork createWork = new CreatetypeOfWork(driver);
		 createWork.typesOfWork();
		 
		 LogOut logout = new LogOut(driver);
		 logout.logoutPage();
		 

	}

}

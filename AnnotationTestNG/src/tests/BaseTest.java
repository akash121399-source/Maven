package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	public WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://online.actitime.com/qman/login.do");

        Login login = new Login(driver);
        login.login();
    }

    @AfterMethod
    public void tearDown() {
        try {
            LogOut logout = new LogOut(driver);
            logout.logoutPage();
        } catch(Exception e) {
            System.out.println("Logout failed");
        }

        driver.quit();
    }

}

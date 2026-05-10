package com.actitime.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.actitime.pages.HomePage;
import com.actitime.pages.LoginPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest implements AutoConstant{
	public static WebDriver driver;
	public Properties p;
	public BasePage basePage;

	@Parameters("browser")
	@BeforeClass
	public void setup(String browser) throws IOException {
		FileInputStream fis = new FileInputStream(properties_path);
		p = new Properties();
		p.load(fis);

		Reporter.log("execution happening in : " + p.getProperty("environment"), true);

		if (browser.equals("chrome")) {
			Reporter.log("browser opened : " + p.getProperty("browser1"), true);
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			Reporter.log("browser opened : " + p.getProperty("browser2"), true);
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();

		basePage = new BasePage(driver);
		basePage.openApplication(p.getProperty("url"));
		basePage.maximizeWindow();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login();
	}

	@AfterClass
	public void teardown() {
		HomePage homePage = new HomePage(driver);
		homePage.logout();

		basePage = new BasePage(driver);
		basePage.quitBrowser();
	}

}

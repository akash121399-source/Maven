package ninjatestcase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import ninjapage.CampaignPage;
import ninjapage.HomePage;
import ninjapage.LoginPage;

public class CampaignTest {
	 @Test
	    public void createCampaignTest() {
		WebDriver driver = null;
			// Login
	        LoginPage login = new LoginPage(driver);
	        login.login("admin", "admin");
	        
	     // Navigate to Campaigns
	        HomePage home = new HomePage(driver);
	        home.clickCampaigns();
	        
	     // Create Campaign
	        CampaignPage campaign = new CampaignPage(driver);
	        campaign.createCampaign("AutomationCampaign", "QA Team", "100");
	        
	     // Logout
	        home.logout();
	 }

}

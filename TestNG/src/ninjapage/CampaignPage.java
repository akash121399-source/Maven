package ninjapage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CampaignPage {
	 WebDriver driver;

	    By createCampaignBtn = By.xpath("//button[contains(text(),'Create Campaign')]");
	    By campaignName = By.name("campaignName");
	    By targetAudience = By.name("targetAudience");
	    By targetSize = By.name("targetSize");
	    By saveBtn = By.xpath("//button[text()='Save']");

	    public CampaignPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void createCampaign(String name, String audience, String size) {
	        driver.findElement(createCampaignBtn).click();
	        driver.findElement(campaignName).sendKeys(name);
	        driver.findElement(targetAudience).sendKeys(audience);
	        driver.findElement(targetSize).sendKeys(size);
	        driver.findElement(saveBtn).click();
	    }

}

package ninjapage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;

    By campaignTab = By.linkText("Campaigns");
    By profileIcon = By.xpath("//div[@class='user-icon']");
    By logoutBtn = By.xpath("//button[text()='Logout']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCampaigns() {
        driver.findElement(campaignTab).click();
    }

    public void logout() {
        driver.findElement(profileIcon).click();
        driver.findElement(logoutBtn).click();
    }

}

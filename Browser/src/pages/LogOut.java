package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogOut {
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//div[@class='pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx']")
    private WebElement profileBtn;

    @FindBy(xpath = "//div[text()='Logout']")
    private WebElement logoutBtn;

    public LogOut(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(profileBtn));
        profileBtn.click();

        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        logoutBtn.click();
    }

}

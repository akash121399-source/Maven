package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUsers {
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "createUserPanel_firstNameField")
    private WebElement firstName;

    @FindBy(id = "createUserPanel_lastNameField")
    private WebElement lastName;

    @FindBy(id = "createUserPanel_emailField")
    private WebElement email;

    @FindBy(xpath = "//div[text()='Save & Send Invitation']")
    private WebElement saveBtn;

    public AddUsers(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void addUser() {
        wait.until(ExpectedConditions.visibilityOf(firstName));
        firstName.sendKeys("Akash");

        lastName.sendKeys("Sabar");

        email.sendKeys("akash@gmail.com");

        saveBtn.click();
    }

}

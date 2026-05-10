package pages;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewCustomerAdd {
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
    private WebElement customerName;

    @FindBy(xpath = "//textarea[@placeholder='Enter Customer Description']")
    private WebElement customerDescription;

    @FindBy(xpath = "//div[text()='Create Customer']")
    private WebElement createCustomerButton;

    public NewCustomerAdd(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void createCustomer() {
        Random r = new Random();
        int num = r.nextInt(1000);

        wait.until(ExpectedConditions.visibilityOf(customerName));
        customerName.sendKeys("Akash" + num);

        customerDescription.sendKeys("QA Tester");

        createCustomerButton.click();
    }

}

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

    @FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
    private WebElement customerName;

    @FindBy(xpath = "//textarea[@placeholder='Enter Customer Description']")
    private WebElement customerDesc;

    @FindBy(xpath = "//div[text()='Create Customer']")
    private WebElement createBtn;

    public NewCustomerAdd(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void createCustomer() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Random r = new Random();

        wait.until(ExpectedConditions.visibilityOf(customerName));
        customerName.sendKeys("Akash" + r.nextInt(1000));

        customerDesc.sendKeys("QA Tester");

        createBtn.click();
    }

}

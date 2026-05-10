package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Tasks {
	  WebDriver driver;

	    @FindBy(xpath = "//div[@class='addNewButton']")
	    private WebElement addButton;

	    @FindBy(xpath = "//div[text()='New Customer']")
	    private WebElement addNewCustomer;

	    public Tasks(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void addButtonClick() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        wait.until(ExpectedConditions.elementToBeClickable(addButton));
	        addButton.click();
	    }

	    public void addNewCustomerClick() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        wait.until(ExpectedConditions.elementToBeClickable(addNewCustomer));
	        addNewCustomer.click();
	    }

}

package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomerPage {
    @FindBy(xpath="//div[text()='Add New']")
    private WebElement addNewBtn;

    @FindBy(xpath="//div[text()='+ New Customer']")
    private WebElement newCustomerBtn;

    @FindBy(xpath="//input[@placeholder='Enter Customer Name']")
    private WebElement customerNameField;

    @FindBy(xpath="//div[text()='Create Customer']")
    private WebElement createCustomerBtn;

    public CustomerPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    public void clickNewCustomer() {
    	newCustomerBtn.click();
    }
    public void enterCustomerName(String name) {
    	customerNameField.sendKeys(name);
    }
    
    public void clickCreateCustomer() {
    	createCustomerBtn.click();
    }

    public void createCustomer(String name) {
        addNewBtn.click();
        newCustomerBtn.click();
        customerNameField.sendKeys(name);
        createCustomerBtn.click();
    }

}

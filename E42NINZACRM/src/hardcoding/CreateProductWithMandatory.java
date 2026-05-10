package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatory {
	public static void main(String[] args) {
		 // Disable password manager popup
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Ninja CRM
        driver.get("http://49.249.28.218:8098/");

        // Login
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        // Navigate to Product module
        driver.findElement(By.xpath("//span[text()='Product']")).click();

        // Click Create Product
        driver.findElement(By.xpath("//span[text()='Create Product']")).click();

        // Enter Product Name (mandatory field)
        driver.findElement(By.name("productName")).sendKeys("Laptop");

        // Enter Quantity
        WebElement qty = driver.findElement(By.name("quantity"));
        qty.clear();
        qty.sendKeys("10");

        // Enter Price
        WebElement price = driver.findElement(By.name("price"));
        price.clear();
        price.sendKeys("50000");

        // Submit
        driver.findElement(By.xpath("//button[text()='Add']")).click();

        // Wait for Toast Message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toast = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        String message = toast.getText();

        // Validation
        if (message.contains("Laptop")) {
            System.out.println("Product created successfully");
        } else {
            System.out.println("Product not created");
        }

        // Logout
        WebElement profile = driver.findElement(By.xpath("//div[@class='user-icon']"));
        Actions act = new Actions(driver);
        act.moveToElement(profile).click().perform();

        driver.findElement(By.xpath("//div[text()='Logout']")).click();

        driver.quit();
	}

}

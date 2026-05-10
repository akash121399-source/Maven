package assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.Reporter;

public class StringValidation {
    public WebDriver driver;

    @Test
    public void demo() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        WebElement forgotpasswordLink = driver.findElement(By.xpath("//a[text()='Forgotten password?']"));

        Assert.assertEquals(forgotpasswordLink.getText(), "Forgotten password?", "Text not matching");

        Reporter.log("Text matching", true);

        driver.quit();
    }

}

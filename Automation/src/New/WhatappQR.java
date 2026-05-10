package New;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WhatappQR {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("file:///C:/Users/Akash/Desktop/SELENIUM/HTMLProject/WhatappQR.html");
	        // Verify QR Code is displayed
	        WebElement qr = driver.findElement(By.id("qrCode"));
	        if(qr.isDisplayed()) {
	            System.out.println("QR Code displayed successfully");
	        }

	        // Click on Simulate Scan button
	        driver.findElement(By.xpath("//button[text()='Simulate Scan']")).click();

	        // Validate login success
	        String text = driver.findElement(By.tagName("h2")).getText();

	        if(text.contains("Login Successful")) {
	            System.out.println("Login test passed ✅");
	        } else {
	            System.out.println("Login test failed ❌");
	        }

	        driver.quit();
	}

}

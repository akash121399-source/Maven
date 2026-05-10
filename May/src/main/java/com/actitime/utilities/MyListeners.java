package com.actitime.utilities;

import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class MyListeners implements ITestListener{
	public void onTestFailure(ITestResult result) {
		if (result.getStatus() == 2) {
			Reporter.log("Test Case has failded..", true);
		}
		TakesScreenshot ts = (TakesScreenshot) BaseTest.driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		String methodname = result.getName();
		Date date = Calendar.getInstance().getTime();
		String today = date.toString().replaceAll(":", "_");
		try {
			FileHandler.copy(srcFile, new File("./failedscreenshot/" + methodname + today + ".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}

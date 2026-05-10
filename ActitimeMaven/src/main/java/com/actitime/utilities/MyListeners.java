package com.actitime.utilities;

import java.io.IOException;
import java.util.Calendar;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class MyListeners implements ITestListener
{
	public void onTestFailure(ITestResult result) 
	{
		if(result.getStatus()==2)
		{
			Reporter.log("test case is failed",true);
		}
		TakesScreenshot ts = (TakesScreenshot)BaseTest.driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		String methodname=result.getName();
		Date date = Calendar.getInstance().getTime();
		String today=date.toString().replaceAll(":", "_");
		try 
		{
			FileHandler.copy(srcFile, new File("./failedscreenshot/" +methodname+today+".png"));
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

}

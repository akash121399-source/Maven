package newSelenium;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownload {
	public static void main(String[] args) throws InterruptedException {
		//defined the download location of the file to current file location.
		String downloadPath=System.getProperty("user.dir");
		
		//change the default download location to the to user defined project location.
		HashMap<String,Object> chromeprefs = new HashMap<String,Object>();
		chromeprefs.put("download.default_directory",downloadPath);
		
		//Perform manipulation operation in chrome browser to download the file in user defined project location.
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", chromeprefs);
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/p/page7.html");
		driver.findElement(By.xpath("//a[text()='ZIP file']")).click();
		Thread.sleep(3000);
		File downloadedFile = new File(downloadPath + "\\DownloadDemo-master.zip");
		if(downloadedFile.exists())
			System.out.println("File is Downloaded");
		else
			System.out.println("File is Not Downloaded");
	}

}

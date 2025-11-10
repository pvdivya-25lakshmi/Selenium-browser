package com.det;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class YoutubeLaunch {
	
	public static void main (String [] args) throws IOException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		//WebElement cont =driver.findElement(By.xpath("//button[text()=\"Continue shopping\"]"));
		//cont.click();
		
		WebElement search =driver.findElement(By.xpath("//input[contains(@placeholder,\"Products, Brands and More\")]"));
				
		search.sendKeys("Iphone 16");
		search.sendKeys(Keys.ENTER);
		
		driver.findElement(By.xpath("//div[contains(text(),'16 (White, 128 GB)')]")).click();
		driver.findElement(By.xpath("//div[contains(text(),'16 (White, 128 GB)')]")).click();
		driver.findElement(By.xpath("//div[contains(text(),'16 (White, 128 GB)')]")).click();
		
		String Parwin = driver.getWindowHandle();
		Set<String> Allwin = driver.getWindowHandles();
			
		List <String> l = new ArrayList(Allwin);
			for (int i=0; i<l.size();i++) {
				driver.switchTo().window(l.get(2));
			}
		
		
		
		WebElement buy= driver.findElement(By.xpath("//button[text()='Buy Now']"));
		buy.click();
		
	
		TakesScreenshot ss = (TakesScreenshot)driver;
		File sr = ss.getScreenshotAs(OutputType.FILE);
		File dest = new File ("C:\\Users\\Divyalakshmi\\eclipse-workspace\\BrowserLaunchDependencies\\target\\dv.png");
		FileUtils.copyFile (sr, dest);
	}	

}

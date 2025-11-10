package com.det;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class InstagramActions {
	
	public static void main (String [] args) throws AWTException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.instagram.com/");
		
		WebElement username = driver.findElement(By.xpath("//input[@type=\"text\"]"));
		Actions a =new Actions(driver);
		
		a.sendKeys(username, "Selenium").perform();
		
		a.doubleClick(username).contextClick(username).build().perform();
		
		Robot r = new Robot();
		for (int i=0; i<=2;i++) {
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		}
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		
		
		
	}

}

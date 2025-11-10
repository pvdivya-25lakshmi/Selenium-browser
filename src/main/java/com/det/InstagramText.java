package com.det;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class InstagramText {

	public static void main (String [] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		
		WebDriver drive = new EdgeDriver();
		
		drive.get("https://www.instagram.com/");
		
		List <WebElement> tags = drive.findElements(By.tagName("a"));
		for(WebElement x:tags) {
			String txt = x.getText();
			System.out.println(txt);
		}
		
	}
		
}

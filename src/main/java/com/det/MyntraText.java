package com.det;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class MyntraText {

		public static void main (String [] args) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
			
			WebDriver drive = new EdgeDriver();
			
			drive.get("https://www.myntra.com/");
			
			List <WebElement> tags = drive.findElements(By.tagName("a"));
			for(int i=0; i<tags.size(); i++) {
				String txt = tags.get(i).getText();
				System.out.println (txt);
			}
			
		}
			
	}



package com.det;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class InstagramUrl {
	

	public static void main (String [] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		WebDriver abc = new EdgeDriver();
		
		abc.get("https://www.amazon.in/");
		
		WebElement search =abc.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("Boat Wired Headphone");
		
		WebElement searchbutton =abc.findElement(By.id("nav-search-submit-button"));
		searchbutton.click();
		
		WebElement headphone = abc.findElement(By.name("submit.addToCart"));
		headphone.click();
	}

}




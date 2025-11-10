package com.det;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipkartActions {
	
	public static void main (String [] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		WebElement Home = driver.findElement(By.xpath("//span[text()=\"Home & Furniture\"]"));
		Actions a = new Actions (driver);
		a.moveToElement(Home).perform();
		
		WebElement Decor = driver.findElement(By.xpath("//a[text()=\"Home Decor\"]"));
		a.moveToElement(Decor).perform();
		
		WebElement Clock = driver.findElement(By.xpath("//a[text()=\"Clocks\"]"));
		a.moveToElement(Clock).doubleClick(Clock).build().perform();
		
		WebElement wallclk = driver.findElement(By.xpath("//img[@src=\"https://rukminim2.flixcart.com/image/612/612/xif0q/wall-clock/i/g/p/acryliccl-4-29-8-clear-transparent-acrylic-clock-analog-phonedda-original-imahha4y53pwsf2h.jpeg?q=70\"]"));
		wallclk.click();
		
		String Pwin = driver.getWindowHandle();
		Set<String> Allwin = driver.getWindowHandles();
			for (String x: Allwin) {
				if (!x.equals(Pwin)) {
					driver.switchTo().window(x);
				}
			}
		
		WebElement buy = driver.findElement(By.xpath("//button[text()=\"Buy Now\"]"));
		buy.click();
		
		
		
	}

}

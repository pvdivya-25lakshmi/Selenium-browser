package com.det;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FlipkartJavaScript {
	public static void main (String [] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
	
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		WebElement search =driver.findElement(By.name("q"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value', 'Apple iphone 16')", search);
		Object text = js.executeScript("return arguments[0].getAttribute('value')", search);
		System.out.println(text);
		
//		WebElement click = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
//		js.executeScript("arguments[0].click()", click);
		
		WebElement scrolldown =driver.findElement(By.xpath("//a[text()=\"Brand Directory\"]"));
		js.executeScript("arguments[0].scrollIntoView(true)", scrolldown);
		
		WebElement scrollup = driver.findElement(By.xpath("//div[text()=\"Top Offers\"]"));
		js.executeScript("arguments[0].scrollIntoView(false)", scrollup);
		
		js.executeScript("arguments[0].setAttribute('style','Background:blue;border:3px solid red')", scrollup);
		
		}
}

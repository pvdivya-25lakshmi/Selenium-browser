package com.det;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropActions {
	
	public static void main (String [] args) throws IOException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		WebElement drag1 =driver.findElement(By.xpath("//a[text()=\" BANK \"]"));
		WebElement drop1 =driver.findElement(By.xpath("//li[@class=\"placeholder\"][1]"));
		
		Actions a = new Actions (driver);
		a.dragAndDrop(drag1, drop1).perform();
		
		WebElement drag2 = driver.findElement(By.xpath("//a[text()=\" 5000\"]"));
		WebElement drop2 = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[1]"));
		
		a.dragAndDrop(drag2, drop2).perform();
		
		WebElement drag3 = driver.findElement(By.xpath("//a[text()=\" SALES \"]"));
		WebElement drop3 = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[1]"));
		
		a.dragAndDrop(drag3, drop3).perform();
		
		WebElement drag4 = driver.findElement(By.xpath("//a[text()=\" 5000 \"]"));
		WebElement drop4 = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[1]"));
		
		a.dragAndDrop(drag4, drop4).perform();
		
		String Expectedresult ="Perfect!";
		
		WebElement text = driver.findElement(By.xpath("//a[text()=\"Perfect!\"]"));
		
		String Actualresult = text.getText();
		
		if (Expectedresult.equals(Actualresult)) {
			System.out.println("Task Completed");
		}
		else {
			System.out.println("Task not completed");
		}
		
		
	}
}

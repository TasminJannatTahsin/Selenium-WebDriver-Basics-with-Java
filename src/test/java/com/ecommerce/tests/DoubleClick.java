package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DoubleClick {

	@Test
	public void Doubleclick() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://demoqa.com/buttons");
		Thread.sleep(3000);
		
		Actions action = new Actions(driver);
		action.doubleClick(driver.findElement(By.xpath("//button[@id='doubleClickBtn']"))).perform();
		
		Thread.sleep(3000);
		action.contextClick(driver.findElement(By.xpath("//button[@id='rightClickBtn']"))).perform();
		
		Thread.sleep(3000);
		//action.click(driver.findElement(By.xpath("//button[@id='KlkJ6']"))).perform();
		action.click(driver.findElement(By.xpath("//button[normalize-space()='Click Me']"))).perform();
		
		Thread.sleep(3000);
		driver.quit();
	}
}

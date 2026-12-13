package com.ecommerce.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHoverTest {
	
	@Test
	public void MousehoverTest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.expandtesting.com/Hovers");
		Thread.sleep(3000);	
		
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[@class='container']//div[1]//img[1]"))).perform();
		
		Thread.sleep(3000);	
		action.moveToElement(driver.findElement(By.xpath("//div[@id='core']//div[2]//img[1]"))).perform();
		
		Thread.sleep(3000);	
	    action.moveToElement(driver.findElement(By.xpath("//div[@id='contentbody']//div[3]//img[1]"))).perform();
	    
	    Thread.sleep(3000);	
	    driver.quit();
	}

}

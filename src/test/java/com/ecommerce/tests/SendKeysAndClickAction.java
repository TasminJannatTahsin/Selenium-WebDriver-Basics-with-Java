package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SendKeysAndClickAction {
	@Test
	public void sendKeysAndClickAction() throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 driver.navigate().to("https://practice.qabrains.com/");
		 Thread.sleep(3000); //3 seconds wait
		 driver.findElement(By. xpath("//textarea[@placeholder='Write Comment...']")).sendKeys("Selenium Learning");
	     Thread.sleep(2000); //2 seconds wait
	     driver.findElement(By. xpath("//button[normalize-space()='Submit']")).click();
	     
	     /*   driver.findElement(By. xpath("//textarea[@placeholder='Write Comment...']")).sendKeys("Selenium Learning");
	     Thread.sleep(2000);

				if (!driver.findElements( By.xpath("//button[normalize-space()='Submit']") ).isEmpty()) {

				    driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();

				} else {

				    driver.findElement(By.xpath("//button[normalize-space()='Cancel']")).click();
				}*/
		 
	     Thread.sleep(2000); //2 seconds wait
	     driver.findElement(By. xpath("//button[normalize-space()='Sign In']")).click();
		 Thread.sleep(6000); 
	     driver.quit();  // Close browser
	}

}

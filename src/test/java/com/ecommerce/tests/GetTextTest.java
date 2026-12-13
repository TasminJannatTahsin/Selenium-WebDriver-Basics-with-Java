package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetTextTest {
	
	@Test
	public void getTextTest() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.qabrains.com/");
		String text = driver.findElement(By.xpath("//h2[contains(@class,'font-bold mb-4')]")).getText();
		System.out.println("Text:" + text);
		
		Thread.sleep(3000); //3 seconds wait
		driver.findElement(By. xpath("//textarea[@placeholder='Write Comment...']")).sendKeys("Selenium Learning");
	    Thread.sleep(2000); //2 seconds wait
	    
	    driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
	    Thread.sleep(3000);
		String buttonText = driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).getText();
        System.out.println("Button Text: " + buttonText);
		
		driver.quit();  // Close browser
	}

}

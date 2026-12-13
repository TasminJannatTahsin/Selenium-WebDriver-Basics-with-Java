package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SelectByVisibleTextTest {
	
	@Test
	public void SelectbyVisibleTextTest() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://automationtesting.co.uk/dropdown.html");
		Thread.sleep(3000);
		
		Select dropdown = new Select(driver.findElement(By.id("cars")));
		
		dropdown.selectByVisibleText("Honda");
		System.out.println("Selected Option: "+ dropdown.getFirstSelectedOption().getText());
		
		dropdown.selectByValue("honda");
        System.out.println("Value: "+ dropdown.getFirstSelectedOption().getText());
        
       /* dropdown.selectByIndex(4);
        System.out.println("Index: " + dropdown.getFirstSelectedOption().getText());
        */
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}

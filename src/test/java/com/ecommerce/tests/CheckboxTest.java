package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CheckboxTest {
	
	@Test
	public void Checkboxtest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.expandtesting.com/checkboxes");
		Thread.sleep(3000); //3 seconds wait
		driver.findElement(By.xpath("//label[normalize-space()='Checkbox 1']")).click();
		Thread.sleep(3000); 
		//WebElement checkbox = driver.findElement( By.xpath("//label[normalize-space()='Checkbox 1']"));
        WebElement checkbox = driver.findElement(By.xpath("//label[normalize-space()='Checkbox 2']"));
			// Select checkbox
			if (!checkbox.isSelected()) {
			    checkbox.click();
			    System.out.println("Checkbox Selected");
			}

			// Deselect checkbox
			if (checkbox.isSelected()) {
			    checkbox.click();
			    System.out.println("Checkbox Deselected");
			}
		
		Thread.sleep(3000);
		driver.quit();
	}

}

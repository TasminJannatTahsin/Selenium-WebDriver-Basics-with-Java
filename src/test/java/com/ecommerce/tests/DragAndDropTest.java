package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DragAndDropTest {
	
	@Test
	public void DragAnddropTest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.expandtesting.com/drag-and-drop");
		Thread.sleep(3000);	
		
		Actions action = new Actions(driver);
		action.dragAndDrop(driver.findElement(By.xpath("//div[@id='column-a']")), driver.findElement(By.xpath("//div[@id='column-b']"))).perform();
		
		Thread.sleep(3000);
        driver.quit();
   }

}

package com.ecommerce.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EnterKeyTest {
	
	@Test
	public void EnterkeyTest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.expandtesting.com/key-presses?");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='target']")).sendKeys( "cars",Keys.ENTER);
		
		Thread.sleep(3000);
		driver.quit();
	}

}

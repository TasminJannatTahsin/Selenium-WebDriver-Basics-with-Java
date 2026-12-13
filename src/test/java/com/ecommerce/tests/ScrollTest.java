package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollTest {
	
	@Test
	public void  Scrolltest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 
		driver.navigate().to("https://practice.expandtesting.com/scrollbars");
		Thread.sleep(3000);	
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(
				By.xpath("//body/main[@class='flex-shrink-0 py-3']/div[@id='contentbody']/div[@id='core']/div[@class='page-layout']/div[@class='container']/div[@class='row']/div[@class='col-md-9']/div[1]")));
		
		Thread.sleep(3000);
        driver.quit();
   }


}

package com.ecommerce.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormSubmission {

	@Test
	public void FormsubmissionTest() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		try {

			driver.get("https://practice.qabrains.com/");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			JavascriptExecutor js = (JavascriptExecutor) driver;

			// 1. Click Form Submission

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Form Submission']")))
					.click();

			// 2. Enter Name

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='name']")))
					.sendKeys("Tahsin");

			// 3. Enter Email

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email']")))
					.sendKeys("test23@gmail.com");

			// 4. Enter Contact Number

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='contact']")))
					.sendKeys("01645966568");

			// 5. Enter Date

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='date']")))
					.sendKeys("2026-12-09");

			// 6. Upload File

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='file']")))
					.sendKeys("C:\\Users\\user\\OneDrive\\Pictures\\Screenshots\\test.png");

			// 7. Select Color - Green

			WebElement selectColor = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@for='Green']")));

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", selectColor);

			wait.until(ExpectedConditions.elementToBeClickable(selectColor)).click();

			// 8. Select Food - Pasta

			WebElement selectFood = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@for='Pasta']")));

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", selectFood);

			wait.until(ExpectedConditions.elementToBeClickable(selectFood)).click();

			// 9. Select Country

			WebElement countryElement = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='country']")));

			Select country = new Select(countryElement);

			country.selectByVisibleText("Bangladesh");

			// 10. Scroll Submit Button to Center

			WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']"));

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", submitButton);

			Thread.sleep(1000);

			// 11. Wait Until Clickable

			wait.until(ExpectedConditions.elementToBeClickable(submitButton));

			// 12. Click Submit Button

			submitButton.click();

			// 13. Verify Success Message

			String actualMessage = wait
					.until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("//span[@class='title text-black text-md']")))
					.getText();

			String expectedMessage = "Form submit successfully.";

			Assert.assertEquals(actualMessage, expectedMessage,
					"Form Submission failed! Success message does not match.");

			System.out.println("Form submit successfully. Assertion passed.");

		} finally {

			Thread.sleep(2000);
			driver.quit();

		}
	}
}
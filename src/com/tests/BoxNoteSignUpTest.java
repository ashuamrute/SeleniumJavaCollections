package com.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import graphql.Assert;

public class BoxNoteSignUpTest extends BoxNoteCreateAndDeleteFolder {

	public static void main(String[] args) throws InterruptedException {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			launchUrl("https://app.box.com/login");
			ClickedToSignUp();
			ContactClick();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			driver.quit();
		}
	}

	public static void ClickedToSignUp() {
		wait.until(ExpectedConditions.elementToBeClickable(By.id("webapp-signup-button"))).click();
		
	}
	public static void ContactClick() {
		WebElement TextLogo = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//a[@href='/home'][@id='block-box-shiny-logo']")));
		Assert.assertTrue(TextLogo.isDisplayed());
		driver.findElement(By.xpath("//div[@id='block-box-shiny-mainnavigationblock-v2']/ul/li[7]/a")).click();
		driver.findElement(By.cssSelector("a.main-nav--primary-item.show-dropdown")).click();
	driver.findElement(By.xpath("//a[text()='Log in']")).click();
	driver.navigate().back();
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
		driver.findElement(By.cssSelector("a[aria-label='Contact']")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Ashish");
		driver.findElement(By.id("LastName")).sendKeys("Amrute");
		driver.findElement(By.id("Email")).sendKeys("ashuamrute28@gmail.com");
		driver.findElement(By.id("Phone")).sendKeys("9922729739");
		driver.findElement(By.id("Title")).sendKeys("Test Lead");
		driver.findElement(By.id("Company")).sendKeys("Yash");
		driver.findElement(By.id("inputCompanySize")).click();
		driver.findElement(By.cssSelector("Select[id='inputCompanySize']>option[value='2001']")).click();
		
	}

}

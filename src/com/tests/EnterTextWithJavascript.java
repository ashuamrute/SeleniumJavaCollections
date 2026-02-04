package com.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterTextWithJavascript {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String urlText ="https://app.box.com";
		JavascriptExecutor executor =((JavascriptExecutor)driver);
//		((JavascriptExecutor)driver).executeScript("window.location.href = 'https://app.box.com';");
		((JavascriptExecutor)driver).executeScript("window.location.href = arguments[1];", "kk",urlText,null, "pp");
//		driver.get("https://app.box.com");          // to navigate to an URL
		
		String title = driver.getTitle();
		if(title.equals("Box | Login")) 
			System.out.println("Page title is correct");
			
			WebElement emailTextField = new  WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.presenceOfElementLocated(By.name("login")));
//			document.getElementById("login-email").click(); 
//			executor.executeScript("document.getElementById('login-email').click();");
//			executor.executeScript("arguments[1].click();","mm", emailTextField,"gg");
			
//			executor.executeScript("document.getElementById('login-email').value='karan';");
			executor.executeScript("arguments[0].value=arguments[1]",emailTextField,"qacult",21.21f);
			String value = emailTextField.getAttribute("pattern");
			System.out.println("printing value "+value);
			
			String value1 = emailTextField.getCssValue("font-family");
			System.out.println("printing css value "+value1);
			
			System.out.println("returning path is "+System.getProperty("user.dir"));

			String screenshotPath = System.getProperty("user.dir")+"/screenshots/screenshot_"+System.currentTimeMillis() + ".png";
			String screenshotPath1 = System.getProperty("user.dir")+"/screenshots/element_"+System.currentTimeMillis() + ".png";
			File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File srcFile1 = ((TakesScreenshot) emailTextField).getScreenshotAs(OutputType.FILE);
//			byte[] byteArrauy = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//			String srcString = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
			System.out.println("Failed and Screen capture saved at location "+ screenshotPath);
			
				try {
					FileHandler.copy(srcFile, new File(screenshotPath));
					FileHandler.copy(srcFile1, new File(screenshotPath1));
//					FileUtils.copyFile(srcFile, new File("BoxNote_homepage.png"));
				} catch (IOException e) {
				
					System.out.println(e.getMessage());
				}

			
	}
}
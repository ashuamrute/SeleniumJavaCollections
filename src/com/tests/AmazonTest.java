package com.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonTest {
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;

	public static void main(String[] args) {
		BrowserInitialization();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			launchAmazon("https://www.amazon.com/");
			ScrollToBottomPage();
			ScrollToTopPage();
			ScrollToElement();
			Screenshot();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}

	}

	public static void BrowserInitialization() {
		String browser = "chrome"; // change to "firefox" or "edge"
		switch (browser.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}
		Dimension dim = new Dimension(500, 768);
		driver.manage().window().setSize(dim);
		driver.manage().window().maximize();
	}

	public static void launchAmazon(String url) {
		driver.navigate().to(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		VerifyAmazonTitile();
	}

	public static void VerifyAmazonTitile() {
		wait.until(ExpectedConditions.titleContains("Amazon.com"));

	}

	public static void ScrollToBottomPage() {
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		System.out.println("Scroll to bottom sucessfully..........");

	}

	public static void ScrollToTopPage() {
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0);");
//		js.executeScript("document.documentElement.scrollTop = 0;");
		System.out.println("Scroll to top sucessfully..........");

	}

	public static void ScrollToElement() {
		WebElement ele = driver.findElement(By.xpath("//a[text()='Conditions of Use']"));
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		System.out.println("Scroll to element sucessfully..........");

	}

	public static void Screenshot() {
		String screenshotPath = System.getProperty("user.dir") + "/screenshots/ElementScreenshot_"
				+ System.currentTimeMillis() + ".png";
		String PagescreenshotPath = System.getProperty("user.dir") + "/screenshots/screenshot_"
				+ System.currentTimeMillis() + ".png";
		File Pagescreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		WebElement ele = driver.findElement(By.xpath("//a[text()='Conditions of Use']"));
		File elementScreenshot = ele.getScreenshotAs(OutputType.FILE);
		try {
			FileHandler.copy(elementScreenshot, new File(screenshotPath));
			FileHandler.copy(Pagescreenshot, new File(PagescreenshotPath));

		} catch (IOException e) {
			System.out.println(e.getMessage());

		}

		System.out.println("Capture screenshot and saved sucessfully..........");

	}
}

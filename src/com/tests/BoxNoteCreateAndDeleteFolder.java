package com.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import graphql.Assert;

public class BoxNoteCreateAndDeleteFolder extends BrowserInitialization{

	public static WebDriverWait wait;
	static String folderName = generaterandomFolder();

	public static void main(String[] args) throws InterruptedException {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
						
		try {
			launchUrl("https://app.box.com");
			loginApp("ashishamrute28@gmail.com", "Ashish@1986");
			createFolder(folderName);
			deleteFolder(folderName);
			logout();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			driver.quit();
		}


	}

	public static void launchUrl(String url) {
		driver.navigate().to(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		VerifyAppTitle();
	}

	public static void loginApp(String username, String password) {
		driver.findElement(By.id("login-email")).sendKeys(username);
		driver.findElement(By.id("login-submit")).click();
		driver.findElement(By.id("password-login")).sendKeys(password);
		driver.findElement(By.id("login-submit-password")).click();
		VerifyHomePageTitle();

	}

	public static void VerifyAppTitle() {
		wait.until(ExpectedConditions.titleContains("Box | Login"));

	}

	public static void VerifyHomePageTitle() {
		String AppTitle = driver.getTitle();
		Assert.assertTrue(AppTitle.equals("Box"), "Title Mismatch");

	}

	public static void createFolder(String foldername) {
		WebElement NewButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='New']")));
//		driver.findElement(By.cssSelector("button[aria-label='New']:not([aria-disabled='true'])")).click();
		Assert.assertTrue(NewButton.isEnabled(), "New button is not enabled!");
		try {
			WebElement dialog = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[role='dialog']")));
			if (dialog.isDisplayed()) {
				driver.findElement(By.cssSelector("button[aria-label='Close']")).click();
				NewButton.click();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-target-id='MenuItem-newfolder']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='folder-name']")));
		driver.findElement(By.xpath("//input[@name='folder-name']")).sendKeys(foldername);
		selectOption();
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		verifyNotification();
	}


	public static void verifyNotification() {
		WebElement success = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.notification")));
		Assert.assertTrue(success.isDisplayed(), "Notification display...");
		driver.findElement(By.cssSelector("button[aria-label='Clear Notification']")).click();

	}

	public static void deleteFolder(String foldername) {
		WebElement folder = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("//div[@role='rowgroup']//div[@data-testid='" + foldername + "']")));
		Actions act = new Actions(driver);
		act.moveToElement(folder).build().perform();
		driver.findElement(By.xpath("//input[@class='mousetrap']")).click();
		driver.findElement(By.cssSelector("button[aria-label='Trash']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[role='alertdialog']")));
		driver.findElement(By.xpath("//button/span[text()='Okay']")).click();

		verifyNotification();

	}
	
	public static void logout() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[aria-label='Toggle account menu']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/logout']"))).click();
		System.out.println("Logout sucessfully.....");
	}
	public static void selectOption() {
		WebElement opt = driver.findElement(By.cssSelector("select[name='invite-permission']"));
		Select sel = new Select(opt);
		sel.selectByValue("Viewer");
		sel.selectByVisibleText("Editor");
//		sel.selectByIndex(0);
			
	}
	 public static String generaterandomFolder() {
		 String Folder = "Test" + (int) (Math.random() * 1000);
		 return Folder;
		
	}

}

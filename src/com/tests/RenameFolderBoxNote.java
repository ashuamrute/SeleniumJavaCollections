package com.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import graphql.Assert;

public class RenameFolderBoxNote extends BoxNoteCreateAndDeleteFolder {
//	static String folderName = generaterandomFolder();

	public static void main(String[] args) {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		System.out.println(driver.manage().window().getSize());
		try {
			launchUrl("https://app.box.com/login");
			loginApp("ashishamrute28@gmail.com", "Ashish@1986");

			createFolder(folderName);
			renameFolder(folderName, "RenameByMoreOption", folderName);
			deleteFolder();
			logout();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}

	public static void renameFolder(String folderName, String RenameByMore, String RenameByPencilIcon) {
		WebElement folderLink = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[text()='" + folderName + "']")));
		new Actions(driver).moveToElement(folderLink).perform();
		WebElement checkboxcreatedfolder = driver.findElement(By.xpath("(//input[@class='mousetrap'])[1]"));
		checkboxcreatedfolder.click();
		driver.findElement(By.xpath("(//div[@class='actions item-list-actions']/span[1]/button)[1]")).click();
		driver.findElement(By.xpath("//span[text()='More Actions']")).click();
		driver.findElement(By.xpath("//span[text()='Rename']")).click();
		driver.findElement(By.xpath("//input[@name='itemName']")).sendKeys(RenameByMore);
		driver.findElement(By.xpath("//span[text()='Save']")).click();
		driver.findElement(By.cssSelector("button[aria-label='Clear Notification']")).click();
		folderLink = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[text()='" + RenameByMore + "']")));
		new Actions(driver).moveToElement(folderLink).perform();
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//button[@data-target-id='IconButton-renameButtonText'])[1]")))
				.click();
		driver.findElement(By.xpath("//input[@name='itemName']")).sendKeys(RenameByPencilIcon);
		driver.findElement(By.xpath("//span[text()='Save']")).click();

	}

	public static void deleteFolder() {
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();

		}
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("button.btn[aria-label='Trash']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Okay']"))).click();

		WebElement deleteToast = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.notification.info span")));
		Assert.assertTrue(deleteToast.isDisplayed(),"Folder moved to trash.");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.notification")));

	}

//	public static String generateRandomAlphanumeric(int length) {
//		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
//		StringBuilder sb = new StringBuilder(length);
//		for (int i = 0; i < length; i++) {
//			sb.append(characters.charAt(ThreadLocalRandom.current().nextInt(characters.length())));
//		}
//		return sb.toString();
//	}

}

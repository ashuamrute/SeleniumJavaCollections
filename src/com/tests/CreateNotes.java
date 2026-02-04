package com.tests;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateNotes extends BoxNoteCreateAndDeleteFolder {
	public static String name = Notename();
	public static String Parentwindow;

	public static void main(String[] args) {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			launchUrl("https://app.box.com");
			loginApp("ashishamrute28@gmail.com", "Ashish@1986");
			ClickedToNotes();
			switchToWindow();
			AddTitle(name);
			DeleteNote();
			BackToMainWindow();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}

	}

	public static void ClickedToNotes() {
		WebElement notesBtn = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@data-resin-target='boxnotes']")));
		try {
			WebElement dialog = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[role='dialog']")));
			if (dialog.isDisplayed()) {
				driver.findElement(By.cssSelector("button[aria-label='Close']")).click();
				notesBtn.click();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void switchToWindow() {
		Parentwindow = driver.getWindowHandle();
		System.out.println("Parentwindow====" + Parentwindow);

		Set<String> Windowlist = driver.getWindowHandles();
		for (String list : Windowlist) {
			if (!list.equals(Parentwindow)) {
				driver.switchTo().window(list);
				break;
			}
		}

	}

	public static void AddTitle(String NoteName) {
		driver.switchTo().frame("service_iframe");
		wait.until(
				ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[data-testid='create-note-button']")))
				.click();
		List<WebElement> addTitle = driver.findElements(By.cssSelector("input.title-editor"));
		addTitle.get(0).sendKeys(NoteName);
		driver.findElements(By.cssSelector("p[data-testid='text-placeholder']")).get(0).sendKeys(NoteName);

	}

	public static void DeleteNote() {
		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='options-menu-editbar']")))
					.click();
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Delete this note']")))
					.click();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		VerifyNotification();
		driver.close();
	}

	public static void VerifyNotification() {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-testid='notification']")));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//div[@data-testid='notification']"),
				"Item successfully moved to trash"));

	}

	public static String Notename() {
		String name = "Automation" + (int) (Math.random() * 100);
		return name;
	}

	public static void BackToMainWindow() {
		driver.switchTo().window(Parentwindow);
	}

}

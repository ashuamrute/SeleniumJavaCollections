package com.tests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BoxNoteIndividualTab extends BoxNoteCreateAndDeleteFolder {

	public static void main(String[] args) {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			launchUrl("https://app.box.com");
			TextPresesnt();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			driver.quit();
		}

	}

	public static void TextPresesnt() {
		driver.findElement(By.id("webapp-signup-button")).click();
		WebElement IndividualTab = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Individuals and Teams']")));
		IndividualTab.click();
		List<WebElement> text = driver.findElements(By.cssSelector("div.pricing-package--price>b"));
		for (int i = 0; i <= text.size(); i++) {
			String Text = driver.findElement(By.cssSelector("div.pricing-package--price>b")).getText();
			if (Text.equals("Free")) {
				System.out.println("Text present....." + Text);
				break;
			} else {
				System.out.println("Text not present.....");
			}
		}

	}

}

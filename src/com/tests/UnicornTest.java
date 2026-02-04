package com.tests;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import graphql.Assert;

public class UnicornTest extends BrowserInitialization {
	static String DownloadfolderPath = "C:\\Users\\ashish.amrute\\Downloads";
	public static WebDriverWait wait;
	public static String Address = "Nagpur";
	public static String FileNumber = "12345";
	public static String agent = "John";

	public static void main(String[] args) {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			LaunchUrl("https://trainee-web-app.azurewebsites.net/");
			VerifyAppTitle();
			LoginApp("test@test.com", "test");
			CreateNewDeal(Address, FileNumber);
			EnterDates(agent);
			uploadFile();
			VerifyConfirmation();
			VerifyDetails();
			deleteFilefromSystem(DownloadfolderPath);

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			driver.quit();
		}

	}

	public static void LaunchUrl(String url) {
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	public static void VerifyAppTitle() {
		wait.until(ExpectedConditions.titleContains("UNICORN"));
	}

	public static void LoginApp(String username, String password) {
		driver.findElement(By.id("inputUserName")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()=' SIGN IN']")).click();

	}

	public static void CreateNewDeal(String address, String fileNumber) {
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys(address);
		driver.findElement(By.id("fileNumber")).sendKeys(fileNumber);
		driver.findElement(By.cssSelector(".br-btn-group")).click();
		driver.findElement(By.xpath("//button[text()='CREATE NEW']")).click();
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//h5[text()='Remax Properties']"),
				"Remax Properties"));
	}

	public static void EnterDates(String agentName) {
		driver.findElement(By.xpath("//input[@id='financeClosing']/parent::div/label")).click();
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.id("closingDate"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.bs-datepicker")));
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table[@role='grid']/tbody/tr[1]/td[6]")))
					.click();
			wait.until(ExpectedConditions.elementToBeClickable(By.id("disbursementDate"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.bs-datepicker")));
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table/tbody/tr[1]/td[8]"))).click();
		} catch (TimeoutException te) {
			System.out.println("Element not found within timeout: " + te.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("dealAgentName")).clear();
		driver.findElement(By.id("dealAgentName")).sendKeys(agentName);

	}

	public static void uploadFile() {
		driver.findElement(By.xpath("//input[@id='file-input']"))
				.sendKeys(System.getProperty("user.dir") + "/screenshots/ElementScreenshot_1768557803172.png");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

	}

	public static void VerifyConfirmation() {
		WebElement confim = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.modal-dialog")));
		Assert.assertTrue(confim.isDisplayed());
		driver.findElement(By.xpath("//button[text()=' Preview']")).click();

	}

	public static void VerifyDetails() {
		WebElement downloadBtn = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Download']")));
		String dealNumber = driver.findElement(By.xpath("//div[@id='capture']//table/tbody/tr[2]/td")).getText();
		Assert.assertTrue(dealNumber.equals(FileNumber));
		String AgentName = driver.findElement(By.xpath("//th[text()='Deal Agent Name']/parent::tr/td")).getText();
		Assert.assertTrue(AgentName.equals(agent));
		String file = driver.findElement(By.xpath("//th[text()='Upload Image']/parent::tr/td/img")).getAttribute("src");
		Assert.assertTrue(file.contains("image"));
		downloadBtn.click();
		System.out.println("Downloaded Successfully.......................");
	}

	public static void deleteFilefromSystem(String folderPath) {

		try {
			Thread.sleep(5000);
			File folder = new File(folderPath);
			if (folder.exists() && folder.isDirectory()) {
				File[] files = folder.listFiles();
				if (files != null && files.length > 0) {
					for (File file : files) {
						if (file.getName().startsWith("1") && file.getName().endsWith(".pdf")) {
							boolean deleted = file.delete();
							if (deleted) {
								System.out.println("Deleted: " + file.getName());
							} else {
								System.out.println("Failed to delete: " + file.getName());
							}
						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}

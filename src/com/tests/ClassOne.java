package com.tests;

import java.util.Arrays;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.manager.SeleniumManager;

public class ClassOne {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("http://google.com");
		String Driverpath = SeleniumManager.getInstance().getBinaryPaths(Arrays.asList("--browser", "firefox"))
				.getDriverPath();
		System.out.println(Driverpath);
		driver.findElement(By.id("APjFqb")).sendKeys("Happy New Year" + Keys.ENTER);
		driver.close();

	}

}

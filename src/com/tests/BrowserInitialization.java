package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserInitialization {
	public static WebDriver driver;
	static ChromeOptions options;
	public static void BrowserSetting() {
			String browser = "chrome";    // change to "firefox" or "edge"
			switch (browser.toLowerCase()) {
			case "chrome":
				options = new ChromeOptions(); 
				Map<String, Object> prefs = new HashMap<>(); 
				prefs.put("credentials_enable_service", false); 
				prefs.put("profile.password_manager_enabled", false); 
				prefs.put("profile.password_manager_leak_detection", false); 
//				prefs.put("download.default_directory", "C:\\Users\\ashish.amrute\\Downloads"); 
				options.setExperimentalOption("prefs", prefs);
				options.addArguments("--start-maximized");
				options.addArguments("--disable-notifications");
				options.addArguments("--disable-infobars");
				driver = new ChromeDriver(options); 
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
	}

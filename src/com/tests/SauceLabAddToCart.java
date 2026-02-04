package com.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import graphql.Assert;

public class SauceLabAddToCart extends BrowserInitialization {

	public static WebDriverWait wait;
	static ArrayList<Double> OriginalPrice = new ArrayList<>();
	static ArrayList<Double> LowToHighPrice = new ArrayList<>();
	static ArrayList<Double> HighToLowPrice = new ArrayList<>();
	static ArrayList<Double> sortedAsc = new ArrayList<>(OriginalPrice);
	static ArrayList<Double> sortedDesc = new ArrayList<>(OriginalPrice);
	static String backpack;

	public static void main(String[] args) {
		BrowserSetting();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			LaunchApp("https://www.saucedemo.com/");
			Login("standard_user", "secret_sauce");
			CountAddToCartBtn();
			GetPrices();
//			VerifyPriceAscendingDescendingOrder();
			AddProductToCart();
			AddDetails("Ashish", "Amrute", "441111");
			verifyDetails();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
//			driver.quit();
		}

	}

	public static void LaunchApp(String url) {
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	public static void Login(String username, String password) {
		driver.findElement(By.id("user-name")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("login-button")).click();
		wait.until(ExpectedConditions.titleContains("Swag Labs"));
	}

	public static void CountAddToCartBtn() {
		List<WebElement> addTocartBtn = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("button.btn")));
		int count = addTocartBtn.size();
		System.out.println("count...." + count);
		Assert.assertTrue(count == 6);
	}

	public static void GetPrices() throws InterruptedException {
		List<WebElement> pricelist = driver.findElements(By.cssSelector(".inventory_item_price"));
		for (WebElement price : pricelist) {
			Double p = Double.parseDouble(price.getText().replace("$", ""));
			try {
				OriginalPrice.add(p);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		Collections.sort(sortedAsc);
		SortOption("lohi");
		List<WebElement> pricelist1 = driver.findElements(By.cssSelector(".inventory_item_price"));
		for (WebElement price : pricelist1) {
			Double p = Double.parseDouble(price.getText().replace("$", ""));
			try {
				LowToHighPrice.add(p);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		Collections.sort(sortedDesc, Collections.reverseOrder());
		SortOption("hilo");
		List<WebElement> pricelist2 = driver.findElements(By.cssSelector(".inventory_item_price"));
		for (WebElement price : pricelist2) {
			Double p = Double.parseDouble(price.getText().replace("$", ""));
			try {
				HighToLowPrice.add(p);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	public static void SortOption(String option) {
		Select select = new Select(driver.findElement(By.cssSelector(".product_sort_container")));
		select.selectByValue(option);
	}

	public static void VerifyPriceAscendingDescendingOrder() {
		Assert.assertTrue(sortedAsc.equals(LowToHighPrice));
		Assert.assertTrue(sortedDesc.equals(HighToLowPrice));
	}

	public static void AddProductToCart() {
		backpack = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).getText();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("add-to-cart-sauce-labs-backpack"))).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("shopping_cart_container"))).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("checkout"))).click();
	}
	public static void AddDetails(String fname,String lname,String zip) {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".header_secondary_container")));
		driver.findElement(By.id("first-name")).sendKeys(fname);
		driver.findElement(By.id("last-name")).sendKeys(lname);
		driver.findElement(By.id("postal-code")).sendKeys(zip);
		driver.findElement(By.id("continue")).click();
	}
	public static void verifyDetails() {
		String product = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("item_4_title_link"))).getText();
		Assert.assertTrue(backpack.equals(product));
		String price =driver.findElement(By.cssSelector(".inventory_item_price")).getText().replace("$", "");
		Double finalPrice = Double.parseDouble(price);
		Assert.assertTrue(OriginalPrice.getFirst().equals(finalPrice));
		driver.findElement(By.id("finish")).click();
		String Success=wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".complete-header"))).getText();
		Assert.assertTrue(Success.equals("Thank you for your order!"));
		driver.findElement(By.id("back-to-products")).click();
	}
}

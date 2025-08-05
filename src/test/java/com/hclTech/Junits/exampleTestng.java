package com.hclTech.Junits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class exampleTestng {
	static WebDriver driver;
	@BeforeMethod
	public void launchBrowser() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\mchandrakala.m\\eclipse-workspace\\Selenium\\src\\seleniums\\Drivers\\chromedriver.exe");
		driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/");
		Thread.sleep(2000);
		
	}
//	@Test
//	public void url() throws InterruptedException {
//		driver.findElement(By.id("//*[@id=\"user-name\"]")).sendKeys("standard_user");
//		Thread.sleep(2000);
//	}
//	
//	@Test
//	public void url1() throws InterruptedException {
//		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
//		Thread.sleep(2000);
//	}
//	
//	@Test
//	public void url2() throws InterruptedException {
//		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
//		Thread.sleep(2000);
//
//	}
//
//	@AfterMethod
//	public void exit() {
//	
//		
//	}
	
	@Test
	public void test() throws InterruptedException {
		driver.get("https://www.guvi.in/");
		Thread.sleep(2000);

		System.out.println("this will not be skipped");
	}
	
	
	@Ignore
	public void testToSkip() throws InterruptedException {
		driver.get("https://www.guvi.in/sqlkata/");
		Thread.sleep(2000);

		System.out.println("this test skipped");
	}
	
	@Test
	public void test1() throws InterruptedException {
		driver.get("https://www.guvi.in/code-kata/");
		Thread.sleep(2000);
		System.out.println("this will not be skipped");
	}
	
	@Test
	public void test2() throws InterruptedException {
		driver.get("https://www.guvi.in/sqlkata/");
		Thread.sleep(2000);

		System.out.println("this test skipped");
	}

}

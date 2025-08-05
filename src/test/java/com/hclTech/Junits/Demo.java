package com.hclTech.Junits;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Demo 
{
	static WebDriver d;
	@BeforeSuite
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\mchandrakala.m\\eclipse-workspace\\Junits\\Drivers\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		System.out.println("abc");
		
	} 
	@Test
	public void testcase() {
		d.get("https://www.saucedemo.com/");
//		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
	}
//	@Test
//	public void testcase2() {
//		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
//	}
//	@Test
//	public void testcase3() {
//		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
//	}
	@AfterSuite
	public void driveClosure() {
		d.close();
	}
}
package com.hclTech.Junits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersinTesntng
{
	static WebDriver driver;
	@BeforeSuite
	public void launchBrowser() {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\mchandrakala.m\\eclipse-workspace\\Selenium\\src\\seleniums\\Drivers\\chromedriver.exe");
	driver=new ChromeDriver();
	}

//	@Test
//	@Parameters({"username","password"})
//	public void loginTest(String username, String password) {
//		System.out.println(username);
//		System.out.println(password);
//		
//	}
	
	@Test
	@Parameters({"name","psword"})
	public void loginTest1(String name, String psword) {
		
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(name);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(psword);

		
	}
}

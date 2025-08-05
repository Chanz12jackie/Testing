package com.hclTech.Junits;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class BeforeSuites 
{
	static WebDriver driver;
	
	@BeforeSuite
	public void beforeSuite() {
	      System.out.println("TestNG runs the test cases in alphabetical order");
	  }
	  @Test
	  public void signup() {
	      System.out.println("test for sign up");
	  }
	  @Test
	  public void login() {
		  
		  
	      System.out.println("Test for login");
	  }
}

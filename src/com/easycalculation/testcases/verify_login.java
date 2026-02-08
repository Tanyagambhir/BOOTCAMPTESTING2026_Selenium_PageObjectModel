package com.easycalculation.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.easycalculation.LoginEasyCal;

import liabrary.Reuseability;
import utility.helper;

public class verify_login {
	public WebDriver driver;
	
	@Test
	public void checkvaliduser() {
		WebDriver driver = helper.startBrowser("chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reuseability.capturedScreenShot(driver, "1. login to easy calculation appplication");
		
		LoginEasyCal loginpageEasyCal = PageFactory.initElements(driver, LoginEasyCal.class);
		loginpageEasyCal.login_easyCal("9090909090", "tanya@70111");
		
		Reuseability.capturedScreenShot(driver, "2. logout to easy calculation appplication");
	}

}

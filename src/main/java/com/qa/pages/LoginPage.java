package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	// 1. By locators
	private By userName = By.id("username");
	private By passWord = By.id("password");
	private By loginBtn = By.cssSelector(".decorativeSubmit");
	private By crmsfaBtn = By.xpath("//*[@id='button']/a/img");

	// 2.Constructor for the page class
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// 3. Page actions
	public String getPageTitle() {
		return driver.getTitle();
	}

	public void enterUserName(String username) {
		driver.findElement(userName).sendKeys(username);
	}

	public void enterPassword(String password) {
		driver.findElement(passWord).sendKeys(password);
	}

	public void clickOnLogin() {
		driver.findElement(loginBtn).click();
	}

	public void clickCrmSfaButton() {
		driver.findElement(crmsfaBtn).click();
	}

	public HomePage doLogin(String username, String password) {
		System.out.println("Login with "+username +password);
		driver.findElement(userName).sendKeys(username);
		driver.findElement(passWord).sendKeys(password);
		driver.findElement(loginBtn).click();
		driver.findElement(crmsfaBtn).click();
		return new HomePage(driver);
	}
}

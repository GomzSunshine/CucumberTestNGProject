package com.qa.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

	private WebDriver driver;

	// 1. By Locators

	By topMenulists = By.cssSelector(".sectionTabBar>li");

	/*
	 * By myHomeMenu = By.xpath("//a[contains(text(),'My Home')]"); By leadsMenu =
	 * By.xpath("//a[contains(text(),'Leads')]"); By contactsMenu =
	 * By.xpath("//a[contains(text(),'Contacts')]"); By accountsMenu =
	 * By.xpath("//a[contains(text(),'Accounts')]"); By casesMenu =
	 * By.xpath("//a[contains(text(),'Cases')]");
	 */

	// 2. Constructor
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	// 3. Page actions
	public String getHomePageTitle() {
		return driver.getTitle();
	}

	public int getTopMenuListCount() {
		return driver.findElements(topMenulists).size();
	}

	public List<String> getTopMenuLists() {
		List<String> menuList = new ArrayList<String>();
		List<WebElement> topMenuItems = driver.findElements(topMenulists);

		for (WebElement e : topMenuItems) {
			String item = e.getText();
			System.out.println(item);
			menuList.add(item);
		}

		return menuList;
	}
}

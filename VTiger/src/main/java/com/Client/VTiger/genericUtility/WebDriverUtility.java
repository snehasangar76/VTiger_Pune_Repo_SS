package com.Client.VTiger.genericUtility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {

	public void maximizeWindow(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	public void handleSimpleAlert(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	
	public void switchToChildWindow(WebDriver driver)
	{
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		for (String id : allIds) {
			driver.switchTo().window(id);
			break;
		}
	}
	
	public void switchToTabWithPartialUrl(WebDriver driver, String partialUrl) {
		Set<String> allIds = driver.getWindowHandles();
		for (String id : allIds) {
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.toLowerCase().contains(partialUrl)) {
				break;
			}
		}
	}
}

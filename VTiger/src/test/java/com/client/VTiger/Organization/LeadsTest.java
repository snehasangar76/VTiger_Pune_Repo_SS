package com.client.VTiger.Organization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.BaseClass;
import com.Client.VTiger.genericUtility.FileUtility;
import com.clientName.VTiger.ObjectRepository.LeadsPage;
import com.clientName.VTiger.ObjectRepository.LoginPage;

public class LeadsTest extends BaseClass{
	
	@Test
	public void Leads() {
		WebDriver driver = new ChromeDriver();
		FileUtility ft = new FileUtility();
		driver.get(ft.getDataFromProperty("url"));
	
		LeadsPage leadsPage = new LeadsPage(driver);
		
		leadsPage.getcreateLeadButton().click();
	}


}

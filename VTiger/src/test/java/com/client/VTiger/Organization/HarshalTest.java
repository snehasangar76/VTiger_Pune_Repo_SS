package com.client.VTiger.Organization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.FileUtility;
<<<<<<< HEAD
import com.clientName.VTiger.ObjectRepository.LeadsPage;
=======
import com.clientName.VTiger.ObjectRepository.Homepage;
>>>>>>> branch 'master' of https://github.com/gitHaq2531/VTiger_Pune_Repo.git
import com.clientName.VTiger.ObjectRepository.LoginPage;

public class HarshalTest 
{
	@Test
	public void EveningBreak() throws InterruptedException
	{
		System.out.println("I want Tea Break at 5:15 pm");
		FileUtility fu=new FileUtility();
		String browser = fu.getDataFromProperty("browser");
		System.out.println(browser);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(fu.getDataFromProperty("url"));
		
		LoginPage lp=new LoginPage(driver);
		WebElement un = lp.getUsernameTF();
		un.sendKeys("admin");		
		lp.getPasswordTF().sendKeys("admin");
		lp.getLoginBtn().click();
		
		
		

		
		
		
		Homepage hm=new Homepage(driver);
		hm.getOrgBtn().click();
		hm.getContactsBtn().click();
		hm.getusermenu().click();
		hm.getLogoutBtn().click();
		
		
	}
	
	
}

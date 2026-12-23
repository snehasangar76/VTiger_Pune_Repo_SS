package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	public Homepage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[src='themes/softed/images/user.PNG']")
	private WebElement usermenu;
	public WebElement getusermenu()
	{
		return usermenu;
	}
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement LogoutBtn;
	public WebElement getLogoutBtn()
	{
		return LogoutBtn;
	}
	
	@FindBy(xpath = "//a[text()='Contacts']")
	private WebElement ContactsBtn;
	public WebElement getContactsBtn()
	{
		return ContactsBtn;
	}
	
	@FindBy(xpath = "//a[text()='Organizations']")
	private WebElement OrgBtn;
	public WebElement getOrgBtn()
	{
		return OrgBtn;
	}
	
	

}

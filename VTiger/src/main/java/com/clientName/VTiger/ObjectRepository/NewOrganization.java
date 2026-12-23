package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewOrganization {
	
	public NewOrganization(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(name="accountname")
	private WebElement OrganizationName;
	//@FindBy(name="button")
	//private WebElement save;
	
	public WebElement getOrganizationName() {
		return OrganizationName;
	}
	
	
	

}

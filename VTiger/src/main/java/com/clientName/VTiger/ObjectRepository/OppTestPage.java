package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OppTestPage {
	public OppTestPage (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "potentialname")
	private WebElement OpportunitiesTF;
	public WebElement getOpportunitiesTF()
	{
		return OpportunitiesTF;
	}
	@FindBy(name = "related_to_display")
	private WebElement OpprelatedTF;
	public WebElement geOpprelatedTF()
	{
		return OpprelatedTF;
	}
	
}

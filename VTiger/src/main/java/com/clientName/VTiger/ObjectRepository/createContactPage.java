package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createContactPage {
    public createContactPage(WebDriver driver) {
    	PageFactory.initElements(driver,this);
     }
    
    
    
    @FindBy(name="lastname")
       private WebElement lastnameTF;
       public WebElement getlastnameTF() {
		return lastnameTF;
    	 
     }
       
       @FindBy(css="[accesskey='S']")
       private WebElement saveBtn;
       public WebElement getsaveBtn() {
		return saveBtn;
    	   
       }
       
       
    
}

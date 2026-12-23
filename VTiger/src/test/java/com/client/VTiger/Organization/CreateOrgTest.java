package com.client.VTiger.Organization;

import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.BaseClass;
import com.clientName.VTiger.ObjectRepository.NewOrganization;
import com.clientName.VTiger.ObjectRepository.OrganizationPage;

public class CreateOrgTest extends BaseClass
{
	@Test
	public void createOrgTest() throws InterruptedException
	{
		System.out.println("create org test method");
		hp.getOrgBtn().click();
		OrganizationPage orgObj=new OrganizationPage(driver);
		orgObj.getCreateOrgBtn().click();
		NewOrganization newOrg=new NewOrganization(driver);
		newOrg.getOrganizationName().sendKeys("Tek Pyramid");
		Thread.sleep(1000);
		
	}
	
}

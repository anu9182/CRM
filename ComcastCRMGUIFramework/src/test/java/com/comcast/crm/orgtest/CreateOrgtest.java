package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.webdriverutility.UtilityClassOjbect;
import com.comcast.crm.generic.webdriverutility.javaUtility;
import com.comcast.crm.genericfileutility.ExcelUtility;
import com.comcast.crm.genericfileutility.FileUtility;

import comcomcast.crm.baseclassutility.BaseClass;
import comcomcast.crm.objectrepositoryutility.CreatingNewContactPage;
import comcomcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import comcomcast.crm.objectrepositoryutility.HomePage;
import comcomcast.crm.objectrepositoryutility.LoginPage;
import comcomcast.crm.objectrepositoryutility.OrganizationInfoPage;
import comcomcast.crm.objectrepositoryutility.OrganizationPage;
@Listeners(com.comcast.crm.listenerutility.ListenerImplemetation.class)
public class CreateOrgtest extends BaseClass {
	@Test(groups = "smoke",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class)
	public void CreateOrgtest() throws EncryptedDocumentException, IOException {

		// read test Script data from excel file
		String orgname = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();
       
		// step 2: navigate to organization module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getOrgLink().click();

		// step 3: click on create org btn
		OrganizationPage op = new OrganizationPage(UtilityClassOjbect.getDriver());
		op.getCreateNewOrgBtn().click();

		// step 4: click all the details & create new organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(UtilityClassOjbect.getDriver());
		cnop.createOrg(orgname);
		// verify header msg Expected result
		OrganizationInfoPage oip = new OrganizationInfoPage(UtilityClassOjbect.getDriver());
		String actorgnames = oip.getHeaderMsg().getText();
		boolean status = actorgnames.contains(orgname);
		Assert.assertEquals(status, true);
		
		System.out.println(orgname);
	}

	@Test(groups="reg",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class)
	public void CreateOrganizationWithIndustriesTest() throws EncryptedDocumentException, IOException {
		// read test Script data from excel file
		String orgname = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

		// step 2: navigate to organization module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getOrgLink().click();

		// step 3: click on create org btn
		OrganizationPage op = new OrganizationPage(UtilityClassOjbect.getDriver());
		op.getCreateNewOrgBtn().click();

		// step 4: click all the details & create new organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(UtilityClassOjbect.getDriver());
		cnop.createOrg(orgname, industry, type);

		// verify the industry and type info
		String actindustry = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Industry")).getText();
		Assert.assertEquals(actindustry, industry);
		System.out.println(industry);
		
		String acttype = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Type")).getText();
		Assert.assertEquals(acttype, type);
		System.out.println(type);
		
	}

	@Test(groups="reg",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class)
	public void CreateOrgWithPhno() throws EncryptedDocumentException, IOException {

		// read test Script data from excel file
		String orgname = eLib.getDataFromExcel("org", 7, 2) + jLib.getRandomNumber();
		String phno = eLib.getDataFromExcel("org", 7, 3);

		// step 2: navigate to organization module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getOrgLink().click();
		// step 3: click on create org btn
		OrganizationPage op = new OrganizationPage(UtilityClassOjbect.getDriver());
		op.getCreateNewOrgBtn().click();
		// step 4: click all the details & create new organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(UtilityClassOjbect.getDriver());
		cnop.createOrg(orgname, phno);

		// veridfy header phno info Expected result
		String actphno = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Phone")).getText();
		Assert.assertEquals(actphno, phno);
	}
}

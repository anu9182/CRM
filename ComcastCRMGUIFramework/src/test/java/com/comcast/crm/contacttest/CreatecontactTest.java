package com.comcast.crm.contacttest;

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
import org.testng.asserts.SoftAssert;

import com.comcast.crm.generic.webdriverutility.UtilityClassOjbect;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

import comcomcast.crm.baseclassutility.BaseClass;
import comcomcast.crm.objectrepositoryutility.ContactPage;
import comcomcast.crm.objectrepositoryutility.CreatingNewContactPage;
import comcomcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import comcomcast.crm.objectrepositoryutility.HomePage;
import comcomcast.crm.objectrepositoryutility.LoginPage;
import comcomcast.crm.objectrepositoryutility.OrganizationPage;
@Listeners(com.comcast.crm.listenerutility.ListenerImplemetation.class)  //package name with class name .class
public class CreatecontactTest extends BaseClass {
	@Test(groups = "soke",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class )
	public void createContactTest() throws EncryptedDocumentException, IOException {

		// read testScript data from excel file
		String lastName = eLib.getDataFromExcel("con", 1, 3) + jLib.getRandomNumber();
		// step 2: navigate to contact module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getContactink().click();
		// step 3: click on create contact btn
		ContactPage cp = new ContactPage(UtilityClassOjbect.getDriver());
		cp.getContactplusIcon().click();

		// step 4: click all the details & create new organization
		CreatingNewContactPage cncp = new CreatingNewContactPage(UtilityClassOjbect.getDriver());
		cncp.createContact(lastName);
		// verify header msg Expected result
		String headerInfo = UtilityClassOjbect.getDriver().findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean status = headerInfo.contains(lastName);
		Assert.assertEquals(status, true);
		// veridfy header org name info Expected result
		String actlastName = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Last Name")).getText();
		boolean status1 = actlastName.contains(lastName);
		Assert.assertEquals(status1, true);

	}

	@Test(groups = "reg",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class)
	public void CreateContactWithOrgTest() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility wutil = new WebDriverUtility();
		// read testScript data from excel file
		String orgname = eLib.getDataFromExcel("con", 7, 2) + jLib.getRandomNumber();
		String contactlastName = eLib.getDataFromExcel("con", 7, 3) + jLib.getRandomNumber();

		// step 2: navigate to contact module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getOrgLink().click();

		// step 3: click on create org btn
		OrganizationPage op = new OrganizationPage(UtilityClassOjbect.getDriver());
		op.getCreateNewOrgBtn().click();

		// step 4: enter the orgname and click on save btn
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(UtilityClassOjbect.getDriver());
		cnop.createOrg(orgname);

		// verify header msg Expected result
		String headerInfo = UtilityClassOjbect.getDriver().findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean status = headerInfo.contains(orgname);
		SoftAssert sf = new SoftAssert();
		sf.assertTrue(status);
		sf.assertAll();
		// step 5: navigate to contact module
		hp.getContactink().click();

		// step 6: click on create org btn
		ContactPage cp = new ContactPage(UtilityClassOjbect.getDriver());
		cp.getContactplusIcon().click();

		// step 7: click all the details & create new organization
		CreatingNewContactPage cncp = new CreatingNewContactPage(UtilityClassOjbect.getDriver());
		cncp.getLastnameTF().sendKeys(contactlastName);
		cncp.getOrgplusIcon().click();

		// switch to child window
		wutil.switchToTabOnURL(UtilityClassOjbect.getDriver(), "module=Accounts");

		UtilityClassOjbect.getDriver().findElement(By.name("search_text")).sendKeys(orgname);
		UtilityClassOjbect.getDriver().findElement(By.name("search")).click();
		UtilityClassOjbect.getDriver().findElement(By.xpath("//a[text()='" + orgname + "']")).click();
		Thread.sleep(3000);

		// switch to parent window
		wutil.switchToTanOnTitle(UtilityClassOjbect.getDriver(), "module=Contacts");

		cncp.getSaveBtn().click();
		// verify header msg Expected result
		headerInfo = UtilityClassOjbect.getDriver().findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean hstatus = headerInfo.contains(contactlastName);
		Assert.assertEquals(hstatus, true);
		// veridfy header org name info Expected result
		String actOrgName = UtilityClassOjbect.getDriver().findElement(By.id("mouseArea_Organization Name")).getText();
		boolean orgstatus = actOrgName.contains(orgname);
		Assert.assertEquals(orgstatus, true);
	}

	@Test(groups = "reg",retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalysierImplementation.class)

	public void CreateContactWithSupportDateTest() throws EncryptedDocumentException, IOException {
		// read test Script data from excel file
		String lastName = eLib.getDataFromExcel("con", 4, 2) + jLib.getRandomNumber();

		// step 2: navigate to contact module
		HomePage hp = new HomePage(UtilityClassOjbect.getDriver());
		hp.getContactink().click();

		// step 3: click on create contact btn
		ContactPage cp = new ContactPage(UtilityClassOjbect.getDriver());
		cp.getContactplusIcon().click();

		// step 4: click all the details & create new cantact
		String startDate = jLib.getsystemDateYYYYDDMM();
		String enddate = jLib.getRequiredDateYYYYDDMM(30);

		System.out.println(startDate);
		System.out.println(enddate);

		CreatingNewContactPage cncp = new CreatingNewContactPage(UtilityClassOjbect.getDriver());
		cncp.createContact(lastName, startDate, enddate);

		// verify supp start date
		String actstartdate = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Support Start Date")).getText();
		Assert.assertEquals(actstartdate, startDate);

		// verify supp end date
		String actenddate = UtilityClassOjbect.getDriver().findElement(By.id("dtlview_Support End Date")).getText();
		Assert.assertEquals(actenddate, enddate);

	}
}

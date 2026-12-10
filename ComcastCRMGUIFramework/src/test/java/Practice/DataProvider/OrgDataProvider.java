package Practice.DataProvider;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.genericfileutility.ExcelUtility;

import comcomcast.crm.baseclassutility.BaseClass;
import comcomcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import comcomcast.crm.objectrepositoryutility.HomePage;
import comcomcast.crm.objectrepositoryutility.OrganizationInfoPage;
import comcomcast.crm.objectrepositoryutility.OrganizationPage;

public class OrgDataProvider extends BaseClass {
	@Test(dataProvider="getData")
	public void CreateOrgtest(String orgname) throws EncryptedDocumentException, IOException {

//		// read test Script data from excel file
//		String orgname = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();

		// step 2: navigate to organization module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// step 3: click on create org btn
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();

		// step 4: click all the details & create new organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		
		cnop.createOrg(orgname);
		// verify header msg Expected result
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actorgnames = oip.getHeaderMsg().getText();
		if (actorgnames.contains(orgname)) {
			System.out.println(orgname + "name is verified ==pass==");
		} else {
			System.out.println(orgname + "name is not verified ==fail==");
		}
	}
	@DataProvider
	public Object[][]  getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eLib=new ExcelUtility();
		int rowCount = eLib.getRowcount("dataprovid");
		Object[][] objArr = new Object[rowCount][1];
		for(int i=0;i<rowCount;i++) {
			objArr[i][0] = eLib.getDataFromExcel("dataprovid", i+1, 0);
			
			
		}
		return objArr;
		
	}

}

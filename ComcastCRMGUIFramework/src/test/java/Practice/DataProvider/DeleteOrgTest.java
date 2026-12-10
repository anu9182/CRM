package Practice.DataProvider;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.generic.webdriverutility.javaUtility;
import com.comcast.crm.genericfileutility.ExcelUtility;
import com.comcast.crm.genericfileutility.FileUtility;

import comcomcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import comcomcast.crm.objectrepositoryutility.HomePage;
import comcomcast.crm.objectrepositoryutility.LoginPage;
import comcomcast.crm.objectrepositoryutility.OrganizationInfoPage;
import comcomcast.crm.objectrepositoryutility.OrganizationPage;

public class DeleteOrgTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		//create Object
		FileUtility flip = new FileUtility();
		ExcelUtility eLip=new ExcelUtility();
		javaUtility jLip=new javaUtility();
	   WebDriverUtility wLib=new WebDriverUtility();
	   
		//read common data from Json file
		String BROWSER=flip.getDatafromPropertiesFile("browser");
		String URL=flip.getDatafromPropertiesFile("url");
		String USERNAME=flip.getDatafromPropertiesFile("username");
		String PASSWORD=flip.getDatafromPropertiesFile("password");
		
		//read test Script data from excel file
		String orgname = eLip.getDataFromExcel("org", 10, 2)+jLip.getRandomNumber();
		
		//cross browser testing achiveing polymorphism
        WebDriver driver= null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		//implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(USERNAME, PASSWORD);
		
	    //step 2: navigate to organization module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//step 3: click on create org btn
		OrganizationPage cop=new OrganizationPage(driver);
		cop.getCreateNewOrgBtn().click();
		
       //step 4: click all the details & create new organization 
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
	    cnop.createOrg(orgname);
		//verify header msg Expected result
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String actorgnames = oip.getHeaderMsg().getText();
		if(actorgnames.contains(orgname)) {
			System.out.println(orgname+"name is verified ==pass==");
		} 
		else {
			System.out.println(orgname+"name is not verified ==fail==");
		}
		//click on home page
		hp.getOrgLink().click();
		//search for organization 
	    cop.getSearchEdt().sendKeys(orgname);
	    wLib.select(cop.getSearchDD(), "Organization Name");
	    cop.getSearchBtn().click();
	    //dynamic webTable select & delete org
	    driver.findElement(By.xpath("//a[text()='anusha']/../../td[8]/a[text()='del']")).click();
	   Thread.sleep(3000);
		//step 5:log out
	
		hp.logout();
		driver.quit();
 }
	}



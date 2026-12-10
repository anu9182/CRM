package comcomcast.crm.baseclassutility;


import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


import com.comcast.crm.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassOjbect;
import com.comcast.crm.generic.webdriverutility.javaUtility;
import com.comcast.crm.genericfileutility.ExcelUtility;
import com.comcast.crm.genericfileutility.FileUtility;

import comcomcast.crm.objectrepositoryutility.HomePage;
import comcomcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	public DataBaseUtility dblib = new DataBaseUtility();
	public FileUtility fLib=new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public javaUtility jLib=new javaUtility();
	public WebDriver driver=null;
	
	
	@BeforeSuite(groups = {"smoke","reg"})
	public void configBS() throws SQLException {
		System.out.println("======connect to data base======");
		dblib.getDbConnection();
	}
	//@Parameters("browser")
	@BeforeClass(groups = {"smoke","reg"})
	//public void configBC(String BROWSER) throws IOException {
		public void configBC() throws IOException {
		System.out.println("=====launch the browser=====");
		
		String BROWSER=fLib.getDatafromPropertiesFile("browser");
		String URL=fLib.getDatafromPropertiesFile("url");
	    //cross browser testing achiveing polymorphism
        
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		UtilityClassOjbect.setDriver(driver);
		UtilityClassOjbect.getDriver().get(URL);
		

	}

	@BeforeMethod(groups = {"smoke","reg"})
	public void configBM() throws Throwable {
		System.out.println("========login======");
	
		String USERNAME=fLib.getDatafromPropertiesFile("username");
		String PASSWORD=fLib.getDatafromPropertiesFile("password");
		LoginPage lp=new LoginPage(UtilityClassOjbect.getDriver());
		lp.loginToapp(USERNAME, PASSWORD);
		
	}

	@AfterMethod(groups = {"smoke","reg"})
	public void confireAM() {
		System.out.println("=====logout======");
		HomePage hp=new HomePage(UtilityClassOjbect.getDriver());
		hp.logout();
	}

	@AfterClass(groups = {"smoke","reg"})
	public void configAC() {
		System.out.println("=====close the browser");
		driver.quit();
	}

	@AfterSuite(groups = {"smoke","reg"})
	public void configAS() throws Throwable {
		System.out.println("====close the data base====");
		dblib.closeDbConnection();
	}
}

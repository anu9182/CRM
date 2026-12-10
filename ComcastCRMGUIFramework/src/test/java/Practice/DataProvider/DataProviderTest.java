package Practice.DataProvider;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.genericfileutility.ExcelUtility;

public class DataProviderTest {
	@Test(dataProvider="getData")
	public void mobiletest(String brandname,String productName) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandname,Keys.ENTER);
		
		//capture product info
		String x = "//span[text()='"+productName+"']/../../../../div[3]/div/div/div[1]/div/div/a/span/span[2]/span[2]";
		String price=driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.quit();
		
	}
	
	@DataProvider
	public Object[][]  getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eLib=new ExcelUtility();
		int rowCount = eLib.getRowcount("mobiles");
		Object[][] objArr = new Object[rowCount][2];
		for(int i=0;i<rowCount;i++) {
			objArr[i][0] = eLib.getDataFromExcel("mobiles", i+1, 0);
			objArr[i][1] = eLib.getDataFromExcel("mobiles", i+1, 0);
			
		}
		return objArr;
		
	}
}

package comcomcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationPage {
    
	WebDriver driver;
	public CreatingNewOrganizationPage(WebDriver driver) {
		//this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy (name="accountname")
	private WebElement orgNameEdit;
	@FindBy (xpath ="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	@FindBy (name="industry")
	private WebElement industryDD;
	@FindBy (name="accounttype")
	private WebElement typeDD;
	@FindBy (id="phone")
	private WebElement phnoEdit;
	
	public WebElement getPhnoEdit() {
		return phnoEdit;
	}
	
	public WebElement getOrgNameEdit() {
		return orgNameEdit;
	}
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	//business method
	public void createOrg(String orgName) {
		orgNameEdit.sendKeys(orgName);
		saveBtn.click();
	}
	public void createOrg(String orgName,String industry,String type)
	{    
		orgNameEdit.sendKeys(orgName);
		Select sel1=new Select(industryDD);
		sel1.selectByVisibleText(industry);
		Select sel2=new Select(typeDD);
		sel2.selectByVisibleText(type);
		saveBtn.click();
	}
	public void createOrg(String orgName,String phno) {
		orgNameEdit.sendKeys(orgName);
		phnoEdit.sendKeys(phno);
		saveBtn.click();
	}
	
}

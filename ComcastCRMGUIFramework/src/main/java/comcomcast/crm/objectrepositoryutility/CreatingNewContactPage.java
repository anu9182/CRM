package comcomcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {
	@FindBy(name = "lastname")
	private WebElement lastnameTF;
	@FindBy(name = "support_start_date")
	private WebElement startdateTF;
	@FindBy(name = "support_end_date")
	private WebElement enddateTF;
	@FindBy (xpath="//input[@name='account_id']/following-sibling::img")
	private WebElement orgplusIcon;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	
	public WebElement getOrgplusIcon() {
		return orgplusIcon;
	}

	public void setOrgplusIcon(WebElement orgplusIcon) {
		this.orgplusIcon = orgplusIcon;
	}
	
	WebDriver driver;
    public CreatingNewContactPage(WebDriver driver) {
		//this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getLastnameTF() {
		return lastnameTF;
	}

	public WebElement getStartdateTF() {
		return startdateTF;
	}

	public WebElement getEnddateTF() {
		return enddateTF;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	//business logic
	public void createContact(String lastname) {
		lastnameTF.sendKeys(lastname);
		saveBtn.click();
	}
	//business logic
		public void createContact(String lastname,String startdate,String enddate) {
			lastnameTF.sendKeys(lastname);
			startdateTF.clear();
			startdateTF.sendKeys(startdate);
			enddateTF.clear();
			enddateTF.sendKeys(enddate);
			saveBtn.click();
		}

}

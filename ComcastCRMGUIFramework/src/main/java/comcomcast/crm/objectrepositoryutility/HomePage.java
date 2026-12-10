package comcomcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.UtilityClassOjbect;

public class HomePage {
	
    WebDriver driver;
	public HomePage(WebDriver driver) {
		//this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy (linkText="Organizations")
	private WebElement orgLink;
	@FindBy (linkText="Contacts")
	private WebElement contactink;
	@FindBy (linkText="Campaigns")
	private WebElement campaignLink;
	@FindBy (linkText="More")
	private WebElement moreLink;
	@FindBy (xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminImg ;
	@FindBy (linkText="Sign Out")
	private WebElement signBtn;
	
	
	public WebElement getOrgLink() {
		return orgLink;
	}
	public WebElement getContactink() {
		return contactink;
	}
	public WebElement getCampaignLink() {
		return campaignLink;
	}
	public WebElement getMoreLink() {
		return moreLink;
	}
	
	public WebElement getAdminImg() {
		return adminImg;
	}
	
	public WebElement getSignBtn() {
		return signBtn;
	}
	
	public void navigateToCampaginPage() {
		Actions act=new Actions(UtilityClassOjbect.getDriver());
		act.moveToElement(moreLink);
		campaignLink.click();
	}
	public void logout() {
		Actions act=new Actions(UtilityClassOjbect.getDriver());
		act.moveToElement(adminImg).perform();;
		signBtn.click();
	}
}

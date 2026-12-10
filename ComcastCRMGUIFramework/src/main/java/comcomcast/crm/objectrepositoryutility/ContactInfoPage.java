package comcomcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {
	WebDriver driver = null;

	public ContactInfoPage(WebDriver driver) {
		//this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "dtlview_Last Name")
	private WebElement lastnameVerify;
	@FindBy(xpath = "//span[@class='dvHeaderText']")
	private WebElement headerVerify;

	public WebElement getLastnameVerify() {
		return lastnameVerify;
	}

	public WebElement getHeaderVerify() {
		return headerVerify;
	}

}

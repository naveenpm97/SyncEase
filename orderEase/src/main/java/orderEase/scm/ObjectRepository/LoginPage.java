package orderEase.scm.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.WebDriverUtility;

public class LoginPage {
	WebDriverUtility wutil = new WebDriverUtility();
	FileUtility fu = new FileUtility();
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id ="ion-input-0")
	private WebElement emailTx;

	@FindBy(id ="ion-input-1")
	private WebElement passTx;
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement submitBt;
	
	
	public void toLogin() throws Throwable {
		String URL = fu.toReadDataFromPropertyFile("url");
		String USERNAME = fu.toReadDataFromPropertyFile("username");
		String PASSWORD = fu.toReadDataFromPropertyFile("password");
		
		wutil.toMaximizeWindow(driver);
		wutil.toWaitForElements(driver);
		wutil.toGetUrl(driver, URL);
		
		emailTx.sendKeys(USERNAME);
		passTx.sendKeys(PASSWORD);
		wutil.elementClickableUsingJs(driver, submitBt);
	}
	
	
}

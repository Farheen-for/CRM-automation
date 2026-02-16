package java.crm.ObjectRepository12;

import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericutility.Webdriverutility;
//pom class creation
public class LoginPage extends Webdriverutility {
	//object initialization
    WebDriver driver;
    public LoginPage(WebDriver driver) {
    	this.driver= driver;
    	PageFactory.initElements(driver,this);
    }
    //object identification
    @FindBy(xpath="//input[@name='user_name']")
    private WebElement UNTF;
    @FindBy(xpath="//input[@name='user_password']")
    private WebElement PSWDTF;
    @FindBy(xpath="//input[@id='submitButton']")
    private WebElement Logbtn;
    //object encapsulation
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getUNTF() {
		return UNTF;
	}
	public WebElement getPSWDTF() {
		return PSWDTF;
	}
	public WebElement getLogbtn() {
		return Logbtn;
	}
	//object utilization
	public void loginToApplication(String UN, String PSWD, String URL) {
    driver.get(URL);
    waitforpagetoload(driver);
    driver.manage().window().maximize();
    UNTF.sendKeys(UN);
    PSWDTF.sendKeys(PSWD);
    Logbtn.click();
	}
	private void waitforpagetoload(WebDriver driver2) {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
}

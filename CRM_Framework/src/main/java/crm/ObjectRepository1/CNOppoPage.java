package crm.ObjectRepository1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CNOppoPage {
	//object initialization 
		WebDriver driver;
		public CNOppoPage(WebDriver driver) {
			this.driver= driver;
			PageFactory.initElements(driver, this );
		}
		//object identification 
		@FindBy(xpath="//td[@class='dvtCellInfo']/input[@name='potentialname']")
		private WebElement oppNameTF;
		
		@FindBy(xpath="//input[@id='jscal_field_closingdate']")
		private WebElement closedateTF;
		
		@FindBy(xpath="(//img[@title='Select'])[1]")
		private WebElement PluseopbtnTF;
		
		@FindBy(xpath="//input[@name='search']")
		private WebElement searchbtn;
		
		@FindBy(xpath="//input[@id='probability']")
		private WebElement probiTF;
		
		@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
		private WebElement savebtn;
		
		@FindBy(xpath="//select[@name='opportunity_type']")
		private WebElement typedd;
		@FindBy(xpath="//td[@class='dvtCellLabel']/input[@name='search_text']")
		private WebElement winOgranTf;
		
		
		
		@FindBy(xpath="//select[@name='leadsource']")
		private WebElement Lsdd;
		//encapsulated
		
		
		public void setWinOgranTf(String org) {
			winOgranTf.sendKeys(org);
		}

		public WebDriver getDriver() {
			return driver;
		}

		public WebElement getOppNameTF() {
			return oppNameTF;
		}

		public WebElement getPluseopbtnTF() {
			return PluseopbtnTF;
		}

		public WebElement getProbiTF() {
			return probiTF;
		}

		public WebElement getSavebtn() {
			return savebtn;
		}

		public WebElement getTypedd() {
			return typedd;
		}

		public WebElement getLsdd() {
			return Lsdd;
		}
		
		public void createoppo(String OppoName) {
			oppNameTF.sendKeys(OppoName);
			
		}
	
		public void createoppo1( String Ls) {
				Select sel = new Select(Lsdd);
				sel.selectByVisibleText(Ls);
				}
		public void createoppo2(String Type) {
			Select sel1= new Select(typedd);
			sel1.selectByVisibleText(Type);
			}
		
		public void creteprobability(String  Probability) {
			probiTF.sendKeys(Probability);
		}

		

		public WebElement getWinOgranTf() {
			
			return  winOgranTf;
		}

		public WebElement getSearchbtn() {
			
			return searchbtn;
		}

		public WebElement getClosedateTF() {
		
			return closedateTF;
		}

		
		
}

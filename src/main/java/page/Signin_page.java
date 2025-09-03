package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signin_page {
	
	public WebDriver driver;
	
	// Locating

	@FindBy(xpath="//div[@id='entry_217835']//preceding::span[3]") WebElement myaccount;
    
	@FindBy(xpath="//div[@class='list-group mb-3']//following-sibling::a[1]") WebElement login;

			
	// User Log-in
	
	@FindBy(xpath="//input[@name='email']") WebElement emailll;
	
	@FindBy(id="input-password") WebElement passsword;
	
	@FindBy(xpath="//input[@value='Login']") WebElement log;
	
	
	// Actions
	
	public Signin_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		
	public void clickmyac()
	{
		myaccount.click();
	}
	public void clickregr()
	{
		login.click();
	}
	
	public void entemail(String EMAIL)
	{
		emailll.sendKeys(EMAIL);
	}
	public void entpass(String PASS)
	{
		passsword.sendKeys(PASS);
	}
	public void clicklog()
	{
		log.click();
	}
}

	
			
			
			
			
			
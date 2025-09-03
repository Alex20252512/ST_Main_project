package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Register_Page {
	
	public WebDriver driver;
	

	//Register Your Account
	
    @FindBy(xpath="//div[@id='entry_217835']//preceding::span[3]") WebElement myaccount1;
		    
	@FindBy(xpath="  //div[@class='list-group mb-3']//following-sibling::a[2]") WebElement register;

	
	@FindBy(name="firstname") WebElement firstname;
	
	@FindBy(name="lastname") WebElement lastname;
	
	@FindBy(name="email") WebElement email;
	
	@FindBy(name="telephone") WebElement telephone;
	
	@FindBy(name="password") WebElement password;
	
	@FindBy(name="confirm") WebElement confirm;
	
	@FindBy(xpath="//div[@class='custom-control custom-checkbox custom-control-inline']" ) WebElement checkboxx;
	
	@FindBy(xpath="//input[@class='btn btn-primary']") WebElement continuebtn;
	
	@FindBy(xpath="//a[text()='Continue']") WebElement ctnact;
	

	public Register_Page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//Register details
	
	public void clickmyac()
	{
		myaccount1.click();
	}
	public void clickregr()
	{
		register.click();
	}
	public void clickregister()
	{
		register.click();
	}
	public void enterfirstnamE(String firstnamE)
	{
		firstname.sendKeys(firstnamE);
	}
	public void enterlastnamE(String lastnamE)
	{
		lastname.sendKeys(lastnamE);
	}
	public void enteremaiL(String emaiL)
	{
		email.sendKeys(emaiL);
	}
	public void entertelephonE(String telephonE)
	{
		telephone.sendKeys(telephonE);
	}
	public void enterpassworD(String passworD)
	{
		password.sendKeys(passworD);
	}
	public void enterconfirM(String confirM)
	{
		confirm.sendKeys(confirM);
	}
	public void clickcheckboxx()
	{
		checkboxx.click();
	}
	public void clickcontinuebtn()
	{
		continuebtn.click();
	}
	public void clickctnu()
	{
		ctnact.click();
	}
	
	
}

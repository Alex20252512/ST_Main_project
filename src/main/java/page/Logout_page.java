package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout_page {
	
	public WebDriver driver;
	
	// Log out
	
	// click my account
	@FindBy(xpath="//div[@id='entry_217835']//preceding::span[7]") WebElement myachover;
	
	// click log out
	@FindBy(xpath="//div[@id='svg-data']//preceding::a[1]") WebElement logout;
	
	// log out message
	@FindBy(xpath="//div[@class='buttons mb-4']//preceding::h1") WebElement logoutmsg;
	
	// click continue button
	@FindBy(xpath="//a[text()='Continue']") WebElement ctnbtn;
	
	
	// Actions
	
	public Logout_page(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	public void clickmyachover()
	{
		myachover.click();
	}
	public void clicklogout()
	{
		logout.click();
	}
	public boolean logmsg()
	{
		return logoutmsg.isDisplayed();
	}
	public void clickctnbtn()
	{
		ctnbtn.click();
	}

}

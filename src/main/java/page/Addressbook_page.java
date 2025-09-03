	package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Addressbook_page {
	
	public WebDriver driver;
	
	// Address book
	
	// click my account
	@FindBy(xpath="//div[@id='entry_217835']//preceding::span[7]") WebElement myachover;
	
	// click address book
	@FindBy(xpath="//div[@id='svg-data']//preceding::a[11]") WebElement addressbook;
	
	// click new address
	@FindBy(xpath="//a[text()='New Address']") WebElement newaddress;
	
	// enter details
	@FindBy(name="firstname") WebElement firstname;
	
	@FindBy(name="lastname") WebElement lastname;
	
	@FindBy(name="company") WebElement company;
	
	@FindBy(name="address_1") WebElement address1;
	
	@FindBy(name="address_2") WebElement address2;
	
	@FindBy(name="city") WebElement city;
	
	@FindBy(name="postcode") WebElement postcode;
	
	@FindBy(id="input-country") WebElement inputcountry;
	
	@FindBy(id="input-zone") WebElement inputzone;
	
	@FindBy(xpath="//input[@value='Continue']") WebElement contbtn;

	// Actions
	
	public Addressbook_page(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickmyachover()
	{
		myachover.click();
	}
	
	public void clickaddressbook()
	{
		addressbook.click();
	}
	public void clicknewaddress()
	{
		newaddress.click();
	}
	public void enterfirstnamE(String firstnamE)
	{
		firstname.sendKeys(firstnamE);
	}
	public void enterlastnamE(String lastnamE)
	{
		lastname.sendKeys(lastnamE);
	}
	public void entercompanY(String companY)
	{
		company.sendKeys(companY);
	}
	
	public void enteraddresS1(String addresS1)
	{
		address1.sendKeys(addresS1);
	}
	public void enteraddresS2(String addresS2)
	{
		address2.sendKeys(addresS2);
	}
	public void entercitY(String citY)
	{
		city.sendKeys(citY);
	}
	public void enterpostcodE(String postcodE)
	{
		postcode.sendKeys(postcodE);
	}
	public void enterinputcountry()
	{
		Select sl= new Select(inputcountry);
		sl.selectByIndex(2);
				
	}
	public void enterinputzone()
	{
		Select sl= new Select(inputzone);
		sl.selectByIndex(2);
				
	}
	public void clickcontbtn()
	{
		contbtn.click();
	}
	

}

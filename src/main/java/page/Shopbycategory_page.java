package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shopbycategory_page {
	
	public WebDriver driver;
	
	// Test Case - shop by category -> click phone & i-pad -> click compare button -> write review
	
	// click shop by category
	@FindBy(xpath="//div[@id='entry_217833']//preceding::a[1]") WebElement shopbycate;
	
	// click phone and tab section
	@FindBy(xpath="//div[@id='mz-component-162614767']//preceding::span[14]") WebElement phonetab;
	
	// click one product
	@FindBy(xpath="//div[@class='price']//preceding::a[1]") WebElement htctouch;
	
	// click compare button
	@FindBy(xpath="//div[@id='entry_216845']//preceding::button[1]") WebElement comparebtn;
	
	// Review 
	@FindBy(xpath="//input[@id='rating-3-216860']//preceding::label[1]") WebElement starsele;
		
	// write review
	@FindBy(id="input-review") WebElement review;
	
	// click write review button
	@FindBy(xpath="//button[text()='Write Review']") WebElement writereview;

	
	// Locating Products Actions
	
	public Shopbycategory_page(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	public void clickshopby()
	{
		shopbycate.click();
	}
	public void clickphone()
	{
		phonetab.click();
	}
	public void clickhtc()
	{
		htctouch.click();
	}
	public void clickcompare()
	{
		comparebtn.click();
	}
 
	// Review Actions 
	
	public void clickstarsele()
	{
		starsele.click();
	}
		
	 public void enterwritereview(String revieW)
	 {
		 review.sendKeys(revieW);
	 }
	 public void clickwritereview()
	 {
		 writereview.click();
	 }
}

package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Searchforproducts_page {
	
	public WebDriver driver;
	
	// Search product -> find product -> click buy now -> verify it go to check out page
	
	// click search bar
	@FindBy(name="search") WebElement name;
	
	// click product
	@FindBy(xpath="//div[@class='carousel-item']//preceding::img[1]") WebElement applecinema;
	
	// select size
	@FindBy(id="input-option231-216836") WebElement selectsize;
	
	// click buy now
	@FindBy(xpath="//button[text()='Buy now']") WebElement buynowbtn;
	
	
	// Actions
	
	public Searchforproducts_page(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickname(String namE)
	{
		name.sendKeys(namE);
		name.submit();
	}
	public void clickapple()
	{
		applecinema.click();
	}
	public void hoversize()
	{
		selectsize.click();
		Select sl= new Select(selectsize);
		sl.selectByIndex(1);
	}
	public void clickbuy()
	{
		buynowbtn.click();
	}
	

}

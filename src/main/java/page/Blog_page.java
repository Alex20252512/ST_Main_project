package page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blog_page {
	
	public WebDriver driver;
	
	//Go to blog -> click blog -> write comment -> return back and click next blog
	
	// click home/blog
	@FindBy(xpath="//div[@id='entry_217835']//preceding::span[14]") WebElement blogclick;
	
	// click first blog
	@FindBy(xpath="//div[@class='caption']//preceding::img[1]") WebElement firstblog;
	
	// click read more
	@FindBy(xpath="//div[@id='entry_210908']//preceding::a[1]") WebElement readmore;
	
	// write comment
	@FindBy(id="input-comment") WebElement writecmnt;
	
	// click post comment
	@FindBy(id="button-comment") WebElement postcmnt;
	
	// click second blog
	@FindBy(xpath="//a[text()='eget nunc lobortis mattis aliquam faucibus purus in massa tempor']") WebElement secondblog;
	
	// click read more
	@FindBy(xpath="//div[@id='entry_210908']//preceding::a[1]") WebElement readmore2;
	
	// write comment
    @FindBy(id="input-comment") WebElement writecmnt2;
	
    // click post comment
	@FindBy(id="button-comment") WebElement postcmnt2;

	
	//Actions
	
	public Blog_page(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickblog()
	{
		blogclick.click();
	}
	public void clickfirstblog()
	{
		firstblog.click();
	}
	public void clickreadmore()
	{
		readmore.click();
	}
	 public void entercmnT(String cmnT)
	 {
		 writecmnt.sendKeys(cmnT);
	 }
	 public void enterpostcmnT()
	 {
		 postcmnt.click();
	 }
	 public void clicksecondblog()
	 {
		 secondblog.click();
	 }
	 public void clickreadmore2()
	 {
		 readmore2.click();
	 }
	 
	 public void entercmnT2(String cmnT)
	 {
		 writecmnt2.sendKeys(cmnT);
	 }
	 public void enterpostcmnT2()
	 {
		 postcmnt2.click();
	 }
	 
		
	 
	   
}

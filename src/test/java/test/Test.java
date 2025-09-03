package test;



import org.testng.Assert;
import org.testng.annotations.AfterTest;

import base.Base;
import page.Addressbook_page;
import page.Blog_page;
import page.Logout_page;
import page.Register_Page;
import page.Searchforproducts_page;
import page.Shopbycategory_page;
import page.Signin_page;

public class Test extends Base {
	
	
	//Register page test
	
	@org.testng.annotations.Test(priority = 0)
	public void regpage() throws InterruptedException
	{
		test= extent.createTest("Register page verification");

		Register_Page rg= new Register_Page(driver);
		
		//rg.hovermyaccount1();
		
		rg.clickmyac();
		rg.clickregr();
		rg.clickregister();
		rg.enterfirstnamE("neethushibin");
		rg.enterlastnamE("p");
		rg.enteremaiL("neethushibin46@gmail.com");
		rg.entertelephonE("9234851333");
		rg.enterpassworD("Neethushibin@2025");
		rg.enterconfirM("Neethushibin@2025");
		rg.clickcheckboxx();
		rg.clickcontinuebtn();
		rg.clickctnu();
		Thread.sleep(4000);
		
	}
	// Log in page
	
	/*@org.testng.annotations.Test(priority = 1, dependsOnMethods = "regpage")
	public void signintest()
	{
		Signin_page sg= new Signin_page(driver);
		
		//sg.hovermyaccount();
		
		sg.clickmyac();
		sg.clickregr();
		
		sg.entemail("aloshychak@gmail.com");
		sg.entpass("Aloshyk@2025");
		sg.clicklog();
	}*/
	
	// Shop By category page
	
	@org.testng.annotations.Test(priority = 1)
	public void shopbycategory()
	{
		test= extent.createTest("Shop by category page verification & post reviewverification");
		
		Shopbycategory_page scg= new Shopbycategory_page(driver);
		
		scg.clickshopby();
		scg.clickphone();
		scg.clickhtc();
		scg.clickcompare();
		scg.clickstarsele();		
		scg.enterwritereview("HTC Touch - in High Definition. Watch music videos and streaming content in awe-inspiring high definition clarity");
		scg.clickwritereview();
		
		driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=common/home");
	}
	
	// Search products
	
	@org.testng.annotations.Test(priority = 2)
	public void searchpr()
	{
		test= extent.createTest("Search product and buy");

		Searchforproducts_page sfpg= new Searchforproducts_page(driver);
		
		sfpg.clickname("apple cinema 30");
		sfpg.clickapple();
		
		sfpg.hoversize();
		sfpg.clickbuy();
		
		driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=common/home");
	}
	
	// Blog page
	
	@org.testng.annotations.Test(priority = 3)
	public void blogtest()
	{
		test= extent.createTest("Blog page and comment verification");

		Blog_page bpg= new Blog_page(driver);
		bpg.clickblog();
		bpg.clickfirstblog();
		bpg.clickreadmore();
			
		bpg.entercmnT("Great quality, worth buying! Awesome phone, super fast ,Excellent camera and speed");
		bpg.enterpostcmnT();
		driver.navigate().back();
		
		bpg.clicksecondblog();
		bpg.clickreadmore2();
			
		bpg.entercmnT2("wonderful product and amazing one easy to use");
		bpg.enterpostcmnT2();
		driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=common/home");

	}
	
	// Address book page
	
	@org.testng.annotations.Test(priority = 4)
	public void addresstest()
	{
		test= extent.createTest("Address book page verification");

		Addressbook_page apg= new Addressbook_page(driver);
		
		apg.clickmyachover();
		apg.clickaddressbook();
		apg.clicknewaddress();
		
		apg.enterfirstnamE("Ann");
		apg.enterlastnamE("baby");
		apg.entercompanY("st");
		apg.enteraddresS1("kollam");
		apg.enteraddresS2("kollam");
		apg.entercitY("kottakkara");
		apg.enterpostcodE("682005");
		apg.enterinputcountry();
		apg.clickcontbtn();
		driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=common/home");

	}
	
	// Log out page
	
	@org.testng.annotations.Test(priority = 5)
	public void logouttest()
	{
		test= extent.createTest("Log out verification");

		Logout_page lpg= new Logout_page(driver);
		lpg.clickmyachover();
		lpg.clicklogout();
		
		Assert.assertTrue(lpg.logmsg(), "Logout message not visible");
		lpg.clickctnbtn();
	}
	
	@AfterTest
	public void end()
	{
		extent.flush();
		driver.quit();
	}

}

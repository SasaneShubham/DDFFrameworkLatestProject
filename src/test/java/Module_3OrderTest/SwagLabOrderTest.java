package Module_3OrderTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Libraries.BaseClass;
import Libraries.UtilityClass;
import Module_1Login.Module_2SwagLabHomePage;
import Module_1Login.SwagLabLoginPage;
import Module_1Login.SwagLabOpenMenu;
import Module_2Order.SwagLabCheckoutCompletePage;
import Module_2Order.SwagLabCheckoutOverview;
import Module_2Order.SwagLagLabCheckoutInfoPage;
import Module_2Order.SwagLagLabYourCartPage;

public class SwagLabOrderTest extends BaseClass{

	
	int TCID;
	public SwagLabLoginPage login;
	public Module_2SwagLabHomePage home;
	public SwagLabOpenMenu menu;
	SwagLagLabYourCartPage cart;
	SwagLabCheckoutOverview checkout;
	SwagLagLabCheckoutInfoPage info;
	SwagLabCheckoutCompletePage complete;
	
	@BeforeClass
	public void initializeBrowser1() throws IOException {
		
		initializeBrowser();
		login=new SwagLabLoginPage(driver);
	    home=new Module_2SwagLabHomePage(driver);
	    menu=new SwagLabOpenMenu(driver);
	    cart=new SwagLagLabYourCartPage(driver);
	    checkout=new SwagLabCheckoutOverview(driver);
	    info=new SwagLagLabCheckoutInfoPage(driver);
	    complete=new SwagLabCheckoutCompletePage(driver);
		
	}
	
	@BeforeMethod
	public void loginToApp() throws IOException, InterruptedException {
		
		login.inpSwagLabLoginUN(UtilityClass.getPFData("UN"));
		login.inpSwagLabLoginPass(UtilityClass.getPFData("PWD"));
		login.clickSwagLabLoginBtn();
		
		Thread.sleep(2000);
	}
	
	@Test
	public void purchaseAnyProduct() throws EncryptedDocumentException, IOException, InterruptedException {
		
		home.clickAddToCartBtn();
		Thread.sleep(1000);
		home.clickOnCartLink();
		Thread.sleep(1000);
		cart.clickCheckoutBtn();
		Thread.sleep(1000);
		info.inpfirstName(UtilityClass.getTDStringdata(5, 0));
		Thread.sleep(1000);
		info.inpLastName(UtilityClass.getTDStringdata(5, 1));
		Thread.sleep(1000);
		info.inpPostalCode(UtilityClass.getTDStringdata(5, 2));
		Thread.sleep(1000);
		info.clickContBtn();
		Thread.sleep(1000);
		checkout.clickfinishBtn();
		String actText = complete.getTextFromLastPage();
		String expText = UtilityClass.getTDStringdata(5, 3);
		
		System.out.println("actText="+ actText);
		System.out.println("expText="+ expText);
		Assert.assertEquals(actText, expText, "fail TC if actual text and expected text ismatches.");
		
		
	}
	@AfterMethod
	public void logoutFromApp( ITestResult s) throws IOException, InterruptedException {
		Thread.sleep(1000);
		if(s.getStatus()==ITestResult.FAILURE) {
			UtilityClass.captureSS(driver, TCID);
		}
		menu.clickOnMenuBtn();
		
		
		menu.clickOnLogoutBtn();
	}
	
	@AfterClass
	public void logoutFromApp() throws InterruptedException {
		
		driver.quit();
	}
	
	
	
}

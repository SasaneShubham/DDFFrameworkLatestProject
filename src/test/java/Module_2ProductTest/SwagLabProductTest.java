package Module_2ProductTest;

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

public class SwagLabProductTest extends BaseClass{

	
	int TCID;
	public SwagLabLoginPage login;
	public Module_2SwagLabHomePage home;
	public SwagLabOpenMenu menu;
	
	
	@BeforeClass
	public void initializeBrowser1() throws IOException {
		
		initializeBrowser();
		login=new SwagLabLoginPage(driver);
	    home=new Module_2SwagLabHomePage(driver);
	    menu=new SwagLabOpenMenu(driver);
	}
	
	@BeforeMethod
	public void loginToApp() throws IOException, InterruptedException {
		
		login.inpSwagLabLoginUN(UtilityClass.getPFData("UN"));
		login.inpSwagLabLoginPass(UtilityClass.getPFData("PWD"));
		login.clickSwagLabLoginBtn();
		
		Thread.sleep(2000);
	}
	
	@Test(priority=1)
	public void getOnesieProdName1() throws EncryptedDocumentException, IOException {
		TCID=002;
		String actProdName = home.getOnesieProdName();
		String expProdName = UtilityClass.getTDStringdata(1, 0);
		
		System.out.println("actProdName= " +actProdName);
		System.out.println("expProdName= " +expProdName);
		
		Assert.assertEquals(actProdName, expProdName, "Failed if prod name mismatch");
	}
	
	@Test(priority=2)
	public void getOnesieProdPrice1() throws EncryptedDocumentException, IOException {
		TCID=003;
		double actProdPrice = home.getOnesieProdPrice();
		double expProdPrice = UtilityClass.getIntData(2, 0);
		
		System.out.println("actProdPrice= " +actProdPrice);
		System.out.println("expProdPrice= " +expProdPrice);
		
		Assert.assertEquals(actProdPrice, expProdPrice, "Failed if prod price mismatch");
	}
	
	@Test(priority=3)
	public void getallProductNameSize1() throws EncryptedDocumentException, IOException {
		TCID=004;
		int actallProductNameSize = home.getallProductNameSize();
		double expAllProductNameSiz = UtilityClass.getIntData(3, 0);
		
		System.out.println("actallProductNameSize= " +actallProductNameSize);
		System.out.println("expAllProductNameSiz= " +expAllProductNameSiz);
		
		Assert.assertEquals(actallProductNameSize, expAllProductNameSiz, "Failed if all name size mismatch");
	}
	
	@Test(priority=4)
	public void getallProductPriceSize() throws EncryptedDocumentException, IOException {
		TCID=005;
		double actProdPriceSize = home.getallProductPriceSize();
		double exptProdPriceSize = UtilityClass.getIntData(4, 0);	
		
		System.out.println("actProdPriceSize= " +actProdPriceSize);
		System.out.println("exptProdPriceSize= " +exptProdPriceSize);
		
		Assert.assertEquals(actProdPriceSize, exptProdPriceSize, "Failed if prod price size mismatch");
	
	}
	
	@Test(priority=5)
	public void clickAddToCartBtn1() {
		TCID=006;
		home.clickAddToCartBtn();
	}
	
	@Test(priority=6)
	public void clickOnCartLink1() {
		TCID=007;
		home.clickOnCartLink();
	}
	
	@AfterMethod
	public void logoutFromApp( ITestResult s) throws IOException, InterruptedException {
		
		if(s.getStatus()==ITestResult.FAILURE) {
			UtilityClass.captureSS(driver, TCID);
		}
		menu.clickOnMenuBtn();
		
		Thread.sleep(2000);
		menu.clickOnLogoutBtn();
	}
	
	@AfterClass
	public void logoutFromApp() throws InterruptedException {
		
		driver.quit();
	}
	
	
}

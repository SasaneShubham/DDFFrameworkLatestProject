package Maven_1LoginTest;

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

public class SwagLabLoginTest extends BaseClass {
     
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
	
	@Test
	public void checkLogoOnHomePage() throws EncryptedDocumentException, IOException {
		
	 TCID=001;
	 String acttext = home.getSwagLabHomePageLogo();
	 String exptext = UtilityClass.getTDStringdata(0, 2);
	 
	 System.out.println(acttext);
	 Assert.assertEquals(acttext, exptext, "Fail: Both results are different");
	 
	}
	
	@AfterMethod
	public void logoutFromApp( ITestResult s) throws IOException, InterruptedException {
		Thread.sleep(2000);
		if(s.getStatus()==ITestResult.FAILURE) {
			UtilityClass.captureSS(driver, TCID);
		}
		menu.clickOnMenuBtn();
		
		Thread.sleep(2000);
		menu.clickOnLogoutBtn();
	}
	
	@AfterClass
	public void logoutFromApp() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}
	
	
	
	
}
